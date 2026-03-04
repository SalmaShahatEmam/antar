package com.anter.anter.model.elasicEntites;

import org.springframework.data.annotation.Id;
import lombok.*;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

@Setter
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "best-seller")
@Setting(settingPath = "/elasticsearch/best-seller-settings.json")
public class BestSellerDocument {
    @Id
    private String id;

    @Field(name = "product_id", type = FieldType.Long)
    private Long productId;
    @Field(name = "product_name", type = FieldType.Keyword)
    private String productName;
    @Field(name = "quantity", type = FieldType.Integer)
    private Integer quantity;
    @Field( name = "is_show",type = FieldType.Boolean)
    private Boolean isShow;
}
