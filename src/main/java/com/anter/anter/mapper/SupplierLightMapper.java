package com.anter.anter.mapper;

import com.anter.anter.dto.products.PrefferredSupplierDto;
import com.anter.anter.model.products.PrefferedSupplier;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.*;

@Mapper(componentModel = "spring",uses = AccountMapper.class)

public interface SupplierLightMapper {
    @Named("toSupplierDto")
    @Mapping(target = "account",source = "account",qualifiedByName = "mapToAccountDtoToSupplier")
    PrefferredSupplierDto toSupplierDto(PrefferedSupplier prefferedSupplier);

    @Named("toListSupplierDto")
    @IterableMapping(qualifiedByName = "toSupplierDto")
    List<PrefferredSupplierDto> toListSupplierDto(List<PrefferedSupplier> suppliers);
}
