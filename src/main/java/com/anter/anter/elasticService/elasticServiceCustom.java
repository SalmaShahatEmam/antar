package com.anter.anter.elasticService;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch._types.aggregations.Aggregate;
import co.elastic.clients.elasticsearch._types.aggregations.MultiTermsBucket;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch._types.query_dsl.TextQueryType;
import co.elastic.clients.elasticsearch.core.IndexResponse;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.anter.anter.dto.products.BestSellerDto;
import com.anter.anter.model.elasicEntites.BestSellerDocument;
import com.anter.anter.model.elasicEntites.ProductDocument;
import com.anter.anter.model.elasicEntites.ProductFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Repository
public class elasticServiceCustom {

    private final ElasticsearchClient elasticsearchClient;

@Autowired
    public elasticServiceCustom(ElasticsearchClient elasticsearchClient) {
        this.elasticsearchClient = elasticsearchClient;
    }
    public void saveProduct(ProductDocument product,ProductFilter filter) {
        try {

            IndexResponse productResponse = elasticsearchClient.index(i -> i
                    .index("products")
                    .id(String.valueOf(product.getId()))
                    .document(product)
            );


            IndexResponse filterResponse = elasticsearchClient.index(i -> i
                    .index("filter")
                    .id(String.valueOf(product.getId()))
                    .document(filter)
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to index product", e);
        }
    }
    public List<ProductFilter> productFilters(List<String> subCategories,
                                              List<String> dosages,
                                              Boolean inStockOnly) throws IOException {

        SearchResponse<ProductFilter> filterSearchResponse = elasticsearchClient.search(
                builder -> {
                    SearchRequest.Builder b = builder.index("filter");

                    // Start bool query
                    b.query(q -> q.bool(bool -> {

                        if (subCategories != null && !subCategories.isEmpty()) {
                            bool.must(m -> m.terms(t -> t.field("categoryName.keyword").terms(
                                    terms -> terms.value(subCategories.stream().map(FieldValue::of).toList())
                            )));
                        }

                        if (dosages != null && !dosages.isEmpty()) {
                            bool.must(m -> m.terms(t -> t.field("dosageName.keyword").terms(
                                    terms -> terms.value(dosages.stream().map(FieldValue::of).toList())
                            )));
                        }

                        if (inStockOnly != null) {
                            bool.must(m -> m.term(t -> t
                                    .field("inStockOnly")
                                    .value(inStockOnly)
                            ));
                        }

                        return bool;
                    }));
                    return b;
                },
                ProductFilter.class);

        return filterSearchResponse.hits().hits().stream()
                .map(Hit::source)
                .filter(Objects::nonNull)
                .toList();
    }

    public List<ProductDocument> autocompleteSearch(String keyword) {
        try {
            SearchResponse<ProductDocument> response = elasticsearchClient.search(s -> s
                            .index("products")
                            .query(q -> q
                                    .multiMatch(m -> m
                                            .query(keyword)
                                            .fields("itemName", "barcode", "ndcCode", "category", "description")
                                            .type(TextQueryType.PhrasePrefix)
                                    )
                            ),
                    ProductDocument.class
            );

            return response.hits().hits().stream()
                    .map(Hit::source)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException("Failed to search from ElasticSearch", e);
        }
    }
    public List<BestSellerDto> findBestSellers(int num) {
        try {
            Query query = Query.of(q -> q
                    .bool(b -> b
                            .filter(f -> f.term(t -> t.field("is_show").value(true)))
                    )
            );
            SearchRequest request = SearchRequest.of(s -> s
                    .index("best-seller")
                    .size(0)
                    .query(query)
                    .aggregations("top_products", a -> a
                            .terms(t -> t.field("product_id").size(num))
                            .aggregations("total_sold", agg -> agg.sum(su -> su.field("quantity")))
                    )
            );

            // تنفيذ الاستعلام
            SearchResponse<BestSellerDocument> response = elasticsearchClient.search(request, BestSellerDocument.class);

            if (response.aggregations() != null) {
                Aggregate topProductsAggregate = response.aggregations().get("top_products");

                // تحليل النتائج
            if (topProductsAggregate != null && topProductsAggregate.isMultiTerms()) {
                List<MultiTermsBucket> buckets = topProductsAggregate.multiTerms().buckets().array();

                return buckets.stream()
                        .map(bucket -> {

                            List<FieldValue> keyValues = bucket.key();
                            Long productId = keyValues.get(0).longValue();

                            return BestSellerDto.builder()
                                    .productId(productId)
                                    .totalSold(
                                            (long) bucket.aggregations().get("total_sold").sum().value()
                                    )
                                    .build();
                        })
                        .collect(Collectors.toList());
            }

        }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return Collections.emptyList();
    }
}