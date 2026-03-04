package com.anter.anter.dto.images;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductPhotoDto {
    private Long id;
    private Long productId;
    private  String photoPath;
}
