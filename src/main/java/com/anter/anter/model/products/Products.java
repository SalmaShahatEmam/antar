package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.categories.Category;
import com.anter.anter.model.categories.SubCategories;
import com.anter.anter.model.licences.PhotoFile;
import com.anter.anter.model.order.BackorderItem;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.order.SaleOrderItem;
import com.anter.anter.model.products.offer.Offers;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Products extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private String ndcCode;
    private String gtin;
    private String companyPrefix; // الجزء الأول من GTIN (مثل 0123456)
    private String itemReference; // الجزء الثاني من GTIN (مثل 7890123)
    private String barcode;
    private String brandGeneric;
    private String brandName;
    private Boolean otcPrescription;
    private String strength;
    private String packSize;
    private BigDecimal unitPrice;
    private String packagingUom;
    private String wholesaleUom;
    private String storageCondition;
    private Integer reorderLevel;
    private String locationInWarehouse;
    private BigDecimal priceOffer;
    private BigDecimal actualPrice;
    private String additionalInfo;
    private Boolean inStockOnly;
    private Integer initialQuantity;

    // ================= many to one =================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_categories_id")
    private SubCategories subCategories;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dosage_id")
    private Dosage dosage;
    ///////////////////////many to many/////////////
    @ManyToMany
    @JoinTable(name = "product_manufacturer",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "manufacturer_id"))
    private List<Manufacturer> manufacturers;
    //    @ManyToMany
//    @JoinTable(name = "product_prefferedSupplier",
//            joinColumns = @JoinColumn(name = "product_id"),
//            inverseJoinColumns = @JoinColumn(name = "preferredSupplier_id"))
//    private List<PrefferedSupplier> prefferedSuppliers;
//
//    @ManyToMany
//    @JoinTable(name = "product_warehouse",
//            joinColumns = @JoinColumn(name = "product_id"),
//            inverseJoinColumns = @JoinColumn(name = "warehouse_id"))
//    private List<Warehouse> warehouses;
//===================one to one =======================
    @OneToOne(mappedBy = "product", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonBackReference("product-productPhoto")
    private ProductPhoto productPhoto;
    //===================one to many =======================
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<ProductBatch> productBatches;
    @OneToMany(mappedBy = "product", cascade = CascadeType.PERSIST)
    private List<BackorderItem> backorderItems;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartItem> cartItems;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Offers> offers;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SaleOrderItem> saleOrderItems;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<InventoryTransaction> inventoryTransactions;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ProductLifecycleEvent> productLifecycleEvents;

}
