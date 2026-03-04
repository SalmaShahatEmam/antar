package com.anter.anter.elasticService;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.GetResponse;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.anter.anter.model.elasicEntites.BestSellerDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.data.elasticsearch.repository.ReactiveElasticsearchRepository;
import org.springframework.data.elasticsearch.repository.config.EnableReactiveElasticsearchRepositories;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.*;
@Service
public class BestSellerService {

    private final ElasticsearchClient client;
@Autowired
    public BestSellerService(ElasticsearchClient client) {
        this.client = client;
    }
    public Optional<BestSellerDocument> findByProductName(String productName) throws IOException {
        SearchResponse<BestSellerDocument> response = client.search(s -> s
                .index("best-seller")
                .query(q -> q
                        .match(m -> m
                                .field("product_name")
                                .query(productName)
                        )
                ), BestSellerDocument.class);

        if (!response.hits().hits().isEmpty()) {
            return Optional.ofNullable(response.hits().hits().get(0).source());
        } else {
            return Optional.empty();
        }
    }

    public void save(BestSellerDocument doc) throws IOException {
        client.index(i -> i
                .index("best-seller")
                .id(doc.getId())
                .document(doc)
        );
    }

    public Optional<BestSellerDocument> findById(String id) throws IOException {
        GetResponse<BestSellerDocument> response = client.get(g -> g
                .index("best-seller")
                .id(id), BestSellerDocument.class);

        if (response.found()) {
            return Optional.of(response.source());
        } else {
            return Optional.empty();
        }
    }

    public List<BestSellerDocument> findAll() throws IOException {
        SearchResponse<BestSellerDocument> response = client.search(s -> s
                .index("best-seller")
                .query(q -> q.matchAll(m -> m)), BestSellerDocument.class);

        return response.hits().hits().stream()
                .map(hit -> hit.source())
                .filter(Objects::nonNull)
                .toList();
    }
}
