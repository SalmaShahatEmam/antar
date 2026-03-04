package com.anter.anter.service.invoiceService;

import com.anter.anter.model.order.Invoice;
import com.anter.anter.model.order.SaleOrderItem;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.users.Account;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
public interface InvoiceService {
    public Invoice createInvoice(List<SaleOrderItem> saleOrderItemList, SalesOrder salesOrder, Account admin) throws IOException;

    public String generateInvoicePdf(List<SaleOrderItem> saleOrderItemList,SalesOrder salesOrder, String invoiceNumber, Account userAccount,Account admin) throws IOException;
}
