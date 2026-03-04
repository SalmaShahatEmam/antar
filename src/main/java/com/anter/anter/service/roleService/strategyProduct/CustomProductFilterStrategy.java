package com.anter.anter.service.roleService.strategyProduct;

import com.anter.anter.model.categories.Category;
import com.anter.anter.model.products.Products;

import java.util.List;
public interface CustomProductFilterStrategy {
List<Products> filter(List<Products> products);
}

