package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.BackorderItem;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.order.ReserveProduct;
import com.anter.anter.model.order.SaleOrderItem;
import com.anter.anter.model.order.enums.BatchStatus;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductBatch  extends AuditableEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products product;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id")
    private Batch batch;
    private  String serialNumber;
    private Integer quantity;
    private String lastInventoryType;

    private String packageBarcode;
    private   String lotNumber;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate expiryDate;
    @Column(name = "batch_size")
    private Integer batchSize;

    @Column(name = "is_verified", nullable = false)
    private Boolean verify = false; // لو المنتج ده تم التحقق منه VRS

    // --- بيانات إضافية لـ EPCIS Event ---
    @Column(name = "verifier_gln")
    private String verifierGln; // <-- زيادة: الـ GLN الخاص بالجهة اللي قامت بالتحقق (VRS)



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pallet_id")
    private Pallets pallet; // <-- زيادة: ربط الـ ProductBatch بالـ Pallet اللي موجود فيها



    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL)
    private List<InventoryTransaction> inventoryTransactions;
    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductLifecycleEvent> lifecycleEvents;

    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TransactionStatement> transactionStatements;
    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<SaleOrderItem> orderItems;
    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<CartItem> cartItems;
    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ProductTraceability> traceabilities;
    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ReserveProduct> reserveProducts;
    @OneToMany(mappedBy = "productBatch", cascade = CascadeType.PERSIST)
    private List<BackorderItem> backorderItems;
}
