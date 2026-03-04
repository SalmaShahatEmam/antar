package com.anter.anter.mapper;

import com.anter.anter.dto.user.wallet.WalletDto;
import com.anter.anter.model.users.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface WalletMapper {
    WalletMapper INSTANCE = Mappers.getMapper(WalletMapper.class);
@Mapping(source = "accountId",target = "account.accountId")
    Wallet mapToWallet(WalletDto walletDto);

}
