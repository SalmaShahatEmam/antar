package com.anter.anter.model.products;

public enum ProductLifecycleEventType {
    // Inventory Management Events
    RECEIVED_IN_WAREHOUSE,  // تم استقباله في المخزن (بداية الدورة)
    MOVED_WITHIN_WAREHOUSE, // تم نقله داخل المخزن
    PICKED_FOR_ORDER,       // تم اختياره لأمر شراء (محجوز مؤقتاً)
    PACKED_FOR_SHIPMENT,    // تم تعبئته للشحن
    SHIPPED_OUT,            // تم شحنه
    SOLD_TO_CUSTOMER,       // تم بيعه للعميل نهائياً (بعد الدفع)
    RETURNED_TO_WAREHOUSE,  // تم إرجاعه للمخزن
    DAMAGED,                // تالف
    LOST,                   // مفقود
    EXPIRED,                // منتهي الصلاحية (يمكن تسجيله كحدث لما نكتشف كده)
    DECOMMISSIONED,         // خرج من الخدمة لأي سبب

    // Cart-specific Events (for temporary reservation)
    ADDED_TO_CART,          // تم إضافته لعربة التسوق (حجز مؤقت)
    REMOVED_FROM_CART,      // تم إزالته من عربة التسوق (التحرير من الحجز)
    AVAILABLE
}
