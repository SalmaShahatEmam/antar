package com.anter.anter.model.elasicEntites;

import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(indexName = "filter")
@Setting(settingPath = "/elasticsearch/filter-settings.json")
public class ProductFilter {
    @Id
    private Long id;
   @Field(type = FieldType.Text)
    private String categoryName;
    @Field(type = FieldType.Text)
    private String dosageName;
    @Field(type = FieldType.Boolean)
    private Boolean inStockOnly;
}
