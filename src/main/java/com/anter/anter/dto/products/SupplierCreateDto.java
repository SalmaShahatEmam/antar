package com.anter.anter.dto.products;

import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.model.users.Account;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.util.*;
@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class SupplierCreateDto {
    private Long id;
    private AccountSupplierDto account;

}
