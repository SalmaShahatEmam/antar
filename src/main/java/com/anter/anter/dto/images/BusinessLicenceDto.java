package com.anter.anter.dto.images;

import com.anter.anter.dto.admin.AccountDto;
import lombok.Data;

@Data
public class BusinessLicenceDto {
    private Long id;
    private Long accountId;
    private  String photoPath;
}
