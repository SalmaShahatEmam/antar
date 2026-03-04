package com.anter.anter.service.recommendService;
import java.io.IOException;
import  java.util.*;
public interface RecommendService {
    public List<Long> getRecommendedProducts(Long targetProductId,  String targetSubcategory,int size);
    public List<Long> getRecommendedProductsForUser(Long targetUserId, int size);
    public void indexUserAction(Long userId, Long productId,String subCategory) throws IOException;
}
