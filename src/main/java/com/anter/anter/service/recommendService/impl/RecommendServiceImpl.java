package com.anter.anter.service.recommendService.impl;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.aggregations.Aggregate;
import co.elastic.clients.elasticsearch._types.aggregations.LongTermsBucket;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.anter.anter.elasticService.RecommendServiceAsRepo;
import com.anter.anter.model.elasicEntites.RecommendationDocument;
import com.anter.anter.service.recommendService.RecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class RecommendServiceImpl implements RecommendService {
    @Autowired
    private ElasticsearchClient elasticsearchClient;
    @Autowired
    private RecommendServiceAsRepo recommendServiceAsRepo;

    @Override
    public List<Long> getRecommendedProducts(Long targetProductId, String subCategory, int size) {
        try {
            Query query = Query.of(q -> q
                    .bool(t -> t.
                            must(
                                    r -> r.term(z -> z
                                            .field("productId")
                                            .value(targetProductId)
                                    ))
                            .must(builder -> builder.term(
                                    builder1 -> builder1.
                                            field("subcategory").
                                            value(subCategory)))
                    )

            );

            SearchRequest request = SearchRequest.of(s -> s
                    .index("recommendations")
                    .size(0)
                    .query(query)
                    .aggregations("users_who_viewed", a -> a
                            .terms(t -> t
                                    .field("userId")
                                    .size(100)
                            )
                            .aggregations("products_they_also_viewed", agg -> agg
                                    .terms(t -> t
                                            .field("productId")
                                            .size(size + 10)
                                    )
                            )
                    )
            );

            // Execute search
            SearchResponse<RecommendationDocument> response =
                    elasticsearchClient.search(request, RecommendationDocument.class);

            if (response.aggregations() == null) {
                return Collections.emptyList();
            }

            Aggregate usersAggregate = response.aggregations().get("users_who_viewed");
            if (usersAggregate == null || !usersAggregate.isLterms()) {
                return Collections.emptyList();
            }

            List<LongTermsBucket> userBuckets = usersAggregate.lterms().buckets().array();

            List<Long> recommendedProducts = userBuckets.stream()
                    .flatMap(userBucket -> {
                        if (userBucket.aggregations() == null) return Stream.empty();
                        Aggregate productsAgg = userBucket.aggregations().get("products_they_also_viewed");
                        if (productsAgg != null && productsAgg.isLterms()) {
                            return productsAgg.lterms().buckets().array().stream();
                        }
                        return Stream.empty();
                    })
                    .map(LongTermsBucket::key)
                    .filter(productId -> !productId.equals(targetProductId)) // remove target product itself
                    .distinct() // remove duplicates
                    .limit(size)
                    .collect(Collectors.toList());

            return recommendedProducts;

        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public List<Long> getRecommendedProductsForUser(Long targetUserId, int size) {
        try {
            // Step 1: Find all products that the target user has viewed.
            Query query = Query.of(q -> q
                    .term(t -> t
                            .field("userId")
                            .value(targetUserId)
                    )
            );

            // Step 2 & 3: Find other users who have viewed those same products,
            // then find other products they also viewed.
            SearchRequest request = SearchRequest.of(s -> s
                    .index("recommendations")
                    .size(0)
                    .query(query)
                    .aggregations("products_viewed_by_user", a -> a
                            .terms(t -> t
                                    .field("productId")
                                    .size(100)
                            )
                            .aggregations("other_users_who_viewed", agg -> agg
                                    .terms(t -> t
                                            .field("userId")
                                            .size(100)
                                    )
                                    .aggregations("recommended_products", agg2 -> agg2
                                            .terms(t -> t
                                                    .field("productId")
                                                    .size(size + 10)
                                            )
                                    )
                            )
                    )
            );

            SearchResponse<RecommendationDocument> response = elasticsearchClient.search(request, RecommendationDocument.class);

            if (response.aggregations() != null) {
                Aggregate productsAggregate = response.aggregations().get("products_viewed_by_user");

                if (productsAggregate != null && productsAggregate.isLterms()) {
                    List<LongTermsBucket> productBuckets = productsAggregate.lterms().buckets().array();

                    List<Long> recommendedProducts = productBuckets.stream()
                            .flatMap(productBucket -> productBucket.aggregations().get("other_users_who_viewed").lterms().buckets().array().stream())
                            .flatMap(userBucket -> userBucket.aggregations().get("recommended_products").lterms().buckets().array().stream())
                            .map(productBucket -> productBucket.key())
                            .filter(productId -> !productId.equals(targetUserId)) // Filter out the user's own ID
                            .limit(size)
                            .collect(Collectors.toList());

                    return recommendedProducts;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return Collections.emptyList();
    }

    @Override
    public void indexUserAction(Long userId, Long productId, String subCategory) throws IOException {
        RecommendationDocument document = RecommendationDocument.builder()
                .userId(userId)
                .productId(productId)
                .subcategory(subCategory)
                .build();
        recommendServiceAsRepo.save(document);
    }

}
