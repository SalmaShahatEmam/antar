package com.anter.anter.dto.products;

import com.anter.anter.dto.admin.AccountDto;
import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.model.products.Batch;
import com.anter.anter.model.products.Warehouse;
import com.anter.anter.model.users.Account;
import com.fasterxml.jackson.annotation.JsonInclude;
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
public class PrefferredSupplierDto {
    private Long id;
    private String email;
    private String dunsNumber;
    private List<BatchDto> batches;
    private AccountSupplierDto account;
}

