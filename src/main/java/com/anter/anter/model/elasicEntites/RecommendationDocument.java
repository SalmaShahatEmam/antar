package com.anter.anter.model.elasicEntites;

import org.springframework.data.annotation.Id;
import lombok.*;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

import java.time.LocalDateTime;
import java.util.*;
@Setter
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "recommendations")
@Setting(settingPath = "/elasticsearch/recommendations-settings.json")
public class RecommendationDocument {
    @Id
    private String id;

    @Field(type = FieldType.Long, name = "userId")
    private Long userId;

    @Field(type = FieldType.Long, name = "productId")
    private Long productId;

    @Field(type = FieldType.Keyword, name = "subcategory")
    private String subcategory;
    @Field(type = FieldType.Keyword, name = "tags")
    private List<String> tags;
}