package com.anter.anter.service.roleService.strategyProduct;

import com.anter.anter.model.products.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductRoleService {

    Map<String, CustomProductFilterStrategy> strategyMap;
    Map<String, CustomFilterOnlyProductStrategy> strategyMapOnlyProduct;

    @Autowired
    public ProductRoleService(Map<String, CustomProductFilterStrategy> strategyMap,Map<String, CustomFilterOnlyProductStrategy> strategyMapOnlyProduct) {
        this.strategyMap = strategyMap;
        this.strategyMapOnlyProduct = strategyMapOnlyProduct;
    }

    public List<Products> filter(String role, List<Products> products) {
        return strategyMap.getOrDefault(role, products1 -> products1)
                .filter(products);
    }

    public Products filterProduct(String role, Products p) {
        return strategyMapOnlyProduct.getOrDefault(role, products -> products).filterProduct(p);
    }

}
