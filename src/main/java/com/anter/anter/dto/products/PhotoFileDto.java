package com.anter.anter.dto.products;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class PhotoFileDto implements Serializable {
    private Long id;
    private String fileName;
    private String fileType;
    private Long fileSize;
    private  String photoPath;
}
