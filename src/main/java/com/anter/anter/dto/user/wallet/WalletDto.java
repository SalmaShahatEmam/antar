package com.anter.anter.dto.user.wallet;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WalletDto {
    @NotNull
    private BigDecimal balance;
    @NotNull
    private Long accountId;
}
