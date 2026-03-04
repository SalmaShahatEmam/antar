package com.anter.anter.config.elastic;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.ElasticsearchTransport;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder;
import org.elasticsearch.client.RestClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
//public class ElasticsearchConfig {
//
//    @Bean
//    public ElasticsearchClient elasticsearchClient() {
//        final CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
//        credentialsProvider.setCredentials(AuthScope.ANY,
//                new UsernamePasswordCredentials("elastic", "+iuiUi1h0I8zPJ0DV0Qk"));
//// in docker elasticsearch and in local localhost
//        RestClient restClient = RestClient.builder(
//                        new HttpHost("localhost", 9200))
//                .setHttpClientConfigCallback(httpClientBuilder ->
//                        httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider))
//                .build();
//
//
//        ElasticsearchTransport transport = new RestClientTransport(
//                restClient, new JacksonJsonpMapper());
//
//        return new ElasticsearchClient(transport);
//    }
//}
@Configuration
public class ElasticsearchConfig {
    @Value("${spring.data.elasticsearch.client.api-key}")
    private String apiKey;

    @Value("${spring.data.elasticsearch.client.endpoints}")
    private String elasticsearchHostAndPort;
    @Bean
    public ElasticsearchClient elasticsearchClient() {
        Header apiKeyHeader = new BasicHeader("Authorization", "ApiKey " + apiKey);
        HttpHost host = HttpHost.create("https://" + elasticsearchHostAndPort);
        RestClient restClient = RestClient.builder(host)
                .setDefaultHeaders(new Header[]{apiKeyHeader})
                .build();
        ElasticsearchTransport transport = new RestClientTransport(
                restClient, new JacksonJsonpMapper());
        return new ElasticsearchClient(transport);
    }
}