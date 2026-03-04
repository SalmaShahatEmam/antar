package com.anter.anter.elasticService;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.anter.anter.model.elasicEntites.RecommendationDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.data.elasticsearch.repository.ReactiveElasticsearchRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.stream.Collectors;

@Service
public class RecommendServiceAsRepo  {

    private final ElasticsearchClient elasticsearchClient;
@Autowired
    public RecommendServiceAsRepo(ElasticsearchClient elasticsearchClient) {
        this.elasticsearchClient = elasticsearchClient;
    }


    public void save(RecommendationDocument product) throws IOException {
        elasticsearchClient.index(i -> i
                .index("recommendations")
                .id(product.getId())
                .document(product)
        );
    }
}
