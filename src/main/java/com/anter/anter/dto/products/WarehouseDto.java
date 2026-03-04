package com.anter.anter.dto.products;

import com.anter.anter.model.products.Batch;
import com.anter.anter.model.products.PrefferedSupplier;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class WarehouseDto {

    private Long id;
    private String name;
    private String location;
    private List<BatchDto> batches;
    private String dunsNumber;

}
