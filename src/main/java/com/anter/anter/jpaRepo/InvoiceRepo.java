package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepo extends JpaRepository<Invoice,Long> {
}
