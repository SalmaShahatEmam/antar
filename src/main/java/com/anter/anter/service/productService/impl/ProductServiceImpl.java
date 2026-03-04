package com.anter.anter.service.productService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.dto.images.ProductPhotoDto;
import com.anter.anter.dto.products.BestSellerDto;
import com.anter.anter.dto.products.ProductDtoForm;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.elasticService.BestSellerService;
import com.anter.anter.jpaRepo.ProductPhotoRepo;
import com.anter.anter.mapper.ProductMapper;
import com.anter.anter.model.categories.SubCategories;
import com.anter.anter.model.elasicEntites.BestSellerDocument;
import com.anter.anter.model.licences.PhotoFile;
import com.anter.anter.model.products.Dosage;
import com.anter.anter.model.products.ProductPhoto;
import com.anter.anter.model.products.Products;
import com.anter.anter.model.elasicEntites.ProductDocument;
import com.anter.anter.model.elasicEntites.ProductFilter;
import com.anter.anter.model.users.User;
import com.anter.anter.jpaRepo.DosageRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.jpaRepo.SubCategoriesRepo;
import com.anter.anter.elasticService.elasticServiceCustom;
import com.anter.anter.service.fileService.FileService;
import com.anter.anter.service.productService.ProductService;
import com.anter.anter.service.recommendService.RecommendService;
import com.anter.anter.service.roleService.strategyProduct.ProductRoleService;
import com.anter.anter.service.searchService.SearchService;
import com.anter.anter.service.userService.info.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductsRepo productsRepo;
    @Autowired
    private ProductRoleService productRoleService;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private FileService fileService;
    @Autowired
    private AuditableListener auditableListener;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private elasticServiceCustom productElasticRepo;
    @Autowired
    private SearchService searchService;
    @Autowired
    private DosageRepo dosageRepo;
    @Autowired
    private SubCategoriesRepo subCategoriesRepo;
    @Autowired
    private BestSellerService bestSellerDocumentRepository;
    @Autowired
    private RecommendService recommendService;
    @Autowired
    private InfoService infoService;
    @Autowired
    private ProductPhotoRepo productPhotoRepo;


    @Cacheable(value = "products", key = "#role + #inStockOnly + #productSize + #page + #subCategory + #dosage")
    @Override
    public CustomPageResponse<ProductsDto> getProducts(String role,
                                                       int productSize, int page,
                                                       List<String> subCategory, List<String> dosage, Boolean inStockOnly) {


        Page<Products> productsPage = productsRepo.findAll(PageRequest.of(page, productSize));
        List<Products> filteredProducts = productRoleService.filter(role, productsPage.getContent());
        List<ProductsDto> baseList = productMapper.toDtoOnlyList(filteredProducts);

        for(ProductsDto products:baseList){
            ProductPhoto productPhoto = productPhotoRepo.findByProduct_Id(products.getId());
            ProductPhotoDto productPhotoDto = new ProductPhotoDto();
            productPhotoDto.setProductId(productPhoto.getProduct().getId());
            productPhotoDto.setPhotoPath(productPhoto.getPhotoFile().getPhotoPath());
            products.setProductPhoto(productPhotoDto);
        }

        List<ProductsDto> finalList;
        if (subCategory==null && dosage==null && inStockOnly == null) {
            finalList = baseList;
        } else {
            finalList = searchService.filterProducts(subCategory, dosage, inStockOnly);
        }
        Page<ProductsDto> productsDtoPage = new PageImpl<>(finalList, PageRequest.of(page, productSize), finalList.size());
        CustomPageResponse<ProductsDto> response = new CustomPageResponse<>(productsDtoPage);
//        redisTemplate.opsForValue().set(key, response, Duration.ofMinutes(10));
        return response;
    }


   // @Cacheable(key = "#id",value = "products")
    @Override
    public ProductsDto getProductById(String email,String role, Long id) {
        try {
            User user = infoService.getUser(email);
            Products products = productsRepo.findById(id).orElseThrow(() ->
                    new RuntimeException("don\'t find product"));
            Products filterProduct = productRoleService.filterProduct(role, products);
            ProductsDto productsDto = productMapper.toDtoOnly(filterProduct);
            ProductPhoto productPhoto = productPhotoRepo.findByProduct_Id(filterProduct.getId());
            ProductPhotoDto productPhotoDto = new ProductPhotoDto();
            productPhotoDto.setProductId(productPhoto.getProduct().getId());
            productPhotoDto.setPhotoPath(productPhoto.getPhotoFile().getPhotoPath());
            productsDto.setProductPhoto(productPhotoDto);

            recommendService.indexUserAction(user.getId(),id,products.getSubCategories().getCategoryName());
            return productsDto;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Transactional
    @Override
    @Audited(successActionType = "CREATE",
            failedActionType = "FAILED_CREATE",
            successGetReason = "'Created Product with name: ' + #productsDto.itemName",
            failureGetReason = "'Tried to create duplicated Product: ' + #productsDto.itemName"
    )
    public MessageToAll<Products> createProduct(ProductDtoForm productsDto) {
        try {
            Products products = productMapper.toCoreForm(productsDto);
            convertToProductPhoto(productsDto.getPhotoFile(), products);
            Products products1 = productsRepo.save(products);
         SubCategories subCategories =    subCategoriesRepo.findById(products1.getSubCategories().getId())
                 .orElseThrow(() -> new RuntimeException("Error server"));
         Dosage dosage =    dosageRepo.findById(products1.getDosage().getId())
                 .orElseThrow(() -> new RuntimeException("Error server"));
        String categoryName = subCategories.getCategoryName();
       String dosageName =  dosage.getDosageName();

            ProductDocument productDocument = mapToDocument(products1, categoryName);
            ProductFilter filter = mapToFilter(products1, categoryName, dosageName);
            productElasticRepo.saveProduct(productDocument,filter);
            return new MessageToAll("Success Saved product", products1);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    private  void convertToProductPhoto(MultipartFile multipartFile,Products products) throws IOException {
        ProductPhoto productPhoto = new ProductPhoto();
        PhotoFile photoFile = fileService.saveFile(multipartFile);
        productPhoto.setPhotoFile(photoFile);
        productPhoto.setProduct(products);
        productPhotoRepo.save(productPhoto);
    }
    public ProductDocument mapToDocument(Products product, String categoryName) {
        return ProductDocument.builder()
                .id(product.getId())
                .itemName(product.getItemName())
                .barcode(product.getBarcode())
                .ndcCode(product.getNdcCode())
                .category(categoryName)
                .description(product.getAdditionalInfo())
                .build();
    }

    public ProductFilter mapToFilter(Products product, String categoryName, String dosageName) {
        return ProductFilter.builder()
                .id(product.getId())
                .categoryName(categoryName)
                .dosageName(dosageName)
                .inStockOnly(product.getInStockOnly())
                .build();
    }
    @CacheEvict(value = "products",key = "#productDtoForm.id")
    @Override
    @Audited(successActionType = "UPDATE",
            failedActionType = "FAILED_UPDATE",
            successGetReason = "'Updated Product with name: ' + #productDtoForm.itemName",
            failureGetReason = "'Tried to update non-existed Product: ' + #productDtoForm.itemName")
    public MessageToAll updateProduct(ProductDtoForm productDtoForm) {
        try {
            Products products = productsRepo.
                    findById(productDtoForm.getId()).orElseThrow(() -> new RuntimeException("Don\'t find product"));

            Products newProduct = productMapper.updateProductFromDto(productDtoForm, products);
            Products saved = productsRepo.save(newProduct);
            String categoryName = saved.getSubCategories().getCategoryName();
            String dosageName =  saved.getDosage().getDosageName();
            ProductDocument productDocument = new ProductDocument();
            productDocument.setCategory(categoryName);
            productDocument =   productMapper.toDocument(saved);

            ProductFilter filter = new ProductFilter();
            filter.setCategoryName(categoryName);
            filter.setDosageName(dosageName);
            filter = productMapper.toFilter(saved);
            productElasticRepo.saveProduct(productDocument,filter);
            ProductsDto productsDto = productMapper.toDtoOnly(saved);
            return new MessageToAll("Success Updated product", productsDto);
        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    @Audited(successActionType = "DELETE",
            failedActionType = "FAILED_DELETE",
            successGetReason = "'Deleted Product'",
            failureGetReason = "'Tried to delete non-existed Product'"
    )
    public MessageToAll deleteById(Long id) {
        try {
            Products products = productsRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find product"));

            productsRepo.deleteById(id);
            return new MessageToAll("Deleted product");
        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public CustomPageResponse<ProductsDto> bestSeller(String role, int page, int productSize,int sizeBestSeller) {
    List<BestSellerDto> bestSellerDtos=  productElasticRepo.findBestSellers(sizeBestSeller);
    Page<Products> productsPage = productsRepo.findAllByIdIn(bestSellerDtos.stream().map(BestSellerDto::getProductId).toList(),PageRequest.of(page, productSize));
        List<Products> filteredProducts = productRoleService.filter(role, productsPage.getContent());
        List<ProductsDto> baseList = productMapper.toDtoOnlyList(filteredProducts);
        for(ProductsDto products:baseList){
            ProductPhoto productPhoto = productPhotoRepo.findByProduct_Id(products.getId());
            ProductPhotoDto productPhotoDto = new ProductPhotoDto();
            productPhotoDto.setProductId(productPhoto.getProduct().getId());
            productPhotoDto.setPhotoPath(productPhoto.getPhotoFile().getPhotoPath());
            products.setProductPhoto(productPhotoDto);
        }
        Page<ProductsDto> productsDtoPage = new PageImpl<>(baseList, PageRequest.of(page, productSize), baseList.size());
        CustomPageResponse<ProductsDto> response = new CustomPageResponse<>(productsDtoPage);
        return response;
    }

    @Override
    public MessageToAll updateBestSeller(String  name, Boolean isShow) throws IOException {
    BestSellerDocument bestSellerDocument =  bestSellerDocumentRepository.findByProductName(name).orElseThrow(() ->
            new RuntimeException("Don't have product"));
    bestSellerDocument.setIsShow(isShow);
    bestSellerDocumentRepository.save(bestSellerDocument);
    return new MessageToAll<>("Success update "+name+" "+"to"+" "+isShow);
    }

    @Override
    public CustomPageResponse<ProductsDto> getRecommendedProductsForUserS(String email,String role, int productSize, int pageNumber) {
        User user = infoService.getUser(email);
      List<Long> productIds =  recommendService.getRecommendedProductsForUser(user.getId(),productSize);
        Page<Products> productsPage = productsRepo.findAllByIdIn(productIds,PageRequest.of(pageNumber, productSize));
        List<Products> filteredProducts = productRoleService.filter(role, productsPage.getContent());
        List<ProductsDto> baseList = productMapper.toDtoOnlyList(filteredProducts);
        for(ProductsDto products:baseList){
            ProductPhoto productPhoto = productPhotoRepo.findByProduct_Id(products.getId());
            ProductPhotoDto productPhotoDto = new ProductPhotoDto();
            productPhotoDto.setProductId(productPhoto.getProduct().getId());
            productPhotoDto.setPhotoPath(productPhoto.getPhotoFile().getPhotoPath());
            products.setProductPhoto(productPhotoDto);
        }
        Page<ProductsDto> productsDtoPage = new PageImpl<>(baseList, PageRequest.of(pageNumber, productSize),
                baseList.size());
        CustomPageResponse<ProductsDto> response = new CustomPageResponse<>(productsDtoPage);
        return response;
    }

    @Override
    public CustomPageResponse<ProductsDto> getRecommendedProductsS(String subCategory,Long productId,String role, int productSize, int pageNumber) {
        List<Long> productIds =  recommendService.getRecommendedProducts(productId, subCategory,productSize);
        Page<Products> productsPage = productsRepo.findAllByIdIn(productIds,PageRequest.of(pageNumber, productSize));
        List<Products> filteredProducts = productRoleService.filter(role, productsPage.getContent());
        List<ProductsDto> baseList = productMapper.toDtoOnlyList(filteredProducts);
        for(ProductsDto products:baseList){
            ProductPhoto productPhoto = productPhotoRepo.findByProduct_Id(products.getId());
            ProductPhotoDto productPhotoDto = new ProductPhotoDto();
            productPhotoDto.setProductId(productPhoto.getProduct().getId());
            productPhotoDto.setPhotoPath(productPhoto.getPhotoFile().getPhotoPath());
            products.setProductPhoto(productPhotoDto);
        }
        Page<ProductsDto> productsDtoPage = new PageImpl<>(baseList, PageRequest.of(pageNumber, productSize),
                baseList.size());
        CustomPageResponse<ProductsDto> response = new CustomPageResponse<>(productsDtoPage);
        return response;
    }
}
