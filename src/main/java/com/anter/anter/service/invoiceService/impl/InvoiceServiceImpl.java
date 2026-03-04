package com.anter.anter.service.invoiceService.impl;

import com.anter.anter.model.order.BackorderItem;
import com.anter.anter.model.order.Invoice;
import com.anter.anter.model.order.SaleOrderItem;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.ApprovalStatus;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.Terms;
import com.anter.anter.jpaRepo.InvoiceRepo;
import com.anter.anter.service.fileService.strategy.FileServiceFactory;
import com.anter.anter.service.fileService.strategy.FileServiceStrategy;
import com.anter.anter.service.invoiceService.InvoiceService;
import com.anter.anter.service.userService.info.InfoService;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
@Slf4j
public class InvoiceServiceImpl implements InvoiceService {
    @Autowired
    private InvoiceRepo invoiceRepo;
    @Autowired
    private InfoService infoService;
    @Autowired
    private FileServiceFactory fileServiceFactory;
    private static final String INVOICE_DIR = "invoices/";
    @Override
    @Transactional
    public Invoice createInvoice(List<SaleOrderItem> saleOrderItemList,SalesOrder salesOrder,Account admin) throws IOException {
        if (salesOrder.getApprovalStatus() != ApprovalStatus.APPROVED) {
            throw new RuntimeException("Order must be approved before generating invoice");
        }
        Account account = salesOrder.getAccount();
        String invoiceNumber = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        log.info("invoice"+invoiceNumber);
        // 3. Generate the PDF invoice
        String pdfFilePath;
        try {
            pdfFilePath = generateInvoicePdf(saleOrderItemList,salesOrder, invoiceNumber, account,admin);
        } catch (IOException e) {
            System.err.println("Error generating invoice PDF: " + e.getMessage());
            throw new RuntimeException("Failed to generate invoice PDF for order " + salesOrder.getId(), e);
        }
        log.info("invoice created" );

        // 4. Create and persist the Invoice entity
        Invoice invoice = new Invoice();
        invoice.setOrder(salesOrder);
        invoice.setCreatedAt(LocalDateTime.now());
        invoice.setInvoiceNumber(invoiceNumber); // Set the generated invoice number
        invoice.setRemainingAmount(salesOrder.getRemainingAmount());
        invoice.setTotalAmount(salesOrder.getFinalAmount());
        invoice.setPaidAmount(salesOrder.getIsPaid() ? salesOrder.getFinalAmount() : BigDecimal.ZERO);
        invoice.setInvoiceStatus(salesOrder.getIsPaid() ? ApprovalStatus.APPROVED :ApprovalStatus.PENDING); // Consider a dedicated InvoiceStatus enum
        invoice.setPdfFilePath(pdfFilePath); // Save the path to the database
        log.info("invoice saved" );
        Invoice invoice1 =new Invoice();
         invoice1 =  invoiceRepo.save(invoice);
        if(invoice1!=null){
            return invoice1;
        }else{
            log.warn("Error invoice {} ",salesOrder.getId());
            throw new RuntimeException("Error invoice");
        }
    }

    private static String PAYMENT_TERMS = "";
    private String getPaymentTerms(Terms terms){
        if(terms.isTerm30()){
            return PAYMENT_TERMS="Net 30 Days";
        }else if(terms.isTerm60()){
            return PAYMENT_TERMS="Net 60 Days";
        }
        return PAYMENT_TERMS="No terms applied";
    }
    private static final String PREFIX_INVOICED_PLACEHOLDER = "INV-";
    // Remains placeholder unless specific field in SalesOrder.


     @Override
    public String generateInvoicePdf(List<SaleOrderItem>saleOrderItemList,SalesOrder salesOrder, String invoiceNumber, Account userAccount,Account admin) throws IOException { // Changed throws FileNotFoundException to IOException
        // Ensure the directory exists

        FileServiceStrategy fileServiceStrategy= fileServiceFactory.getFileServiceStrategy();
         String imagePath = "assets/logo.jpg";
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             PdfWriter pdfWriter = new PdfWriter(baos);
             PdfDocument pdfDocument = new PdfDocument(pdfWriter);
             Document document = new Document(pdfDocument)){
             log.info("created document");

            PdfFont boldFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
            PdfFont regularFont = PdfFontFactory.createFont(StandardFonts.HELVETICA);
            DecimalFormat df = new DecimalFormat("#,##0.00");
            ImageData data = ImageDataFactory.create(Objects.requireNonNull
                    (getClass().getClassLoader().getResource(imagePath)));
            Image image = new Image(data).scale(100,100);
            document.add(image);
            // --- 1. Company Information (Admin) - Now Dynamic ---
            document.add(new Paragraph(admin.getBusinessName() != null ?
                    admin.getBusinessName() : "COMPANY NAME")
                    .setFont(boldFont).setFontSize(14).setTextAlignment(TextAlignment.LEFT));
            // Assuming address details are directly on the Account for Admin type
            String companyAddress = (admin.getShippingAddress() != null) ?
                    admin.getShippingAddress().getAddressLine1() + ", " +
                            admin.getShippingAddress().getCity() + ", " +
                            admin.getShippingAddress().getState() + " " +
                            admin.getShippingAddress().getZipCode() : "N/A";
            document.add(new Paragraph(companyAddress).setFont(regularFont).setFontSize(10).setTextAlignment(TextAlignment.LEFT));
            document.add(new Paragraph(admin.getPhoneNumber() != null ? admin.getPhoneNumber() : "N/A").setFont(regularFont).setFontSize(10).setTextAlignment(TextAlignment.LEFT));
            document.add(new Paragraph("\n")); // Add some space


            // --- 2. Invoice Details Header (Right Aligned) ---
            Table invoiceHeaderTable = new Table(UnitValue.createPercentArray(new float[]{3, 1, 2}));
            invoiceHeaderTable.setWidth(UnitValue.createPercentValue(100));
            invoiceHeaderTable.setBorder(Border.NO_BORDER);

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("")
                    .setBorder(Border.NO_BORDER)));
            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("INVOICE DATE:")
                    .setFont(boldFont).setFontSize(9)).setBorder(Border.NO_BORDER));
            invoiceHeaderTable.addCell(new Cell().add(
                    new Paragraph(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy")))
                            .setFont(regularFont).setFontSize(9)).
                    setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("")
                    .setBorder(Border.NO_BORDER))); // Spacer cell

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("INVOICE NO:").setFont(boldFont).setFontSize(9)).setBorder(Border.NO_BORDER));
            invoiceHeaderTable.addCell(new Cell().add(
                    new Paragraph(invoiceNumber)
                            .setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(Border.NO_BORDER)));
            // Additional fields from screenshot
            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("FED EIN:").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(
                    new Paragraph(userAccount.getFederalTaxID() != null ?
                            userAccount.getFederalTaxID() : "N/A")
                    .setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f))); // Assuming TIN is EIN

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("ACCOUNT NO:").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(salesOrder.getAccount().getAccountId().toString()).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("State :").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(salesOrder.getShippingState()).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("zip code :").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(salesOrder.getShippingZipCode()).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("ORDER DATE:").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(salesOrder.getOrderDate().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"))).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("PO NO:")
                    .setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(salesOrder.getId()+""+salesOrder.getAccount().getAccountId()).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f))); // Assuming PO No. is in customer notes or similar

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("ORDER CONF:").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(String.valueOf(salesOrder.getApprovalStatus())).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            invoiceHeaderTable.addCell(new Cell(1,2).add(new Paragraph("").setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)))); // Spacer cell
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph("STORE ID:").setFont(boldFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));
            invoiceHeaderTable.addCell(new Cell().add(new Paragraph(salesOrder.getShippingId().toString()).setFont(regularFont).setFontSize(9)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)));

            document.add(invoiceHeaderTable);
            document.add(new Paragraph("\n")); // Add space after header details

            // --- 3. Ship To / Bill To Section ---
            Table addressTable = new Table(UnitValue.createPercentArray(new float[]{1, 1}));
            addressTable.setWidth(UnitValue.createPercentValue(100));

            // Ship To Cell
            Cell shipToCell = new Cell().add(new Paragraph("Ship To:").setFont(boldFont).setFontSize(10))

                    .add(new Paragraph(salesOrder.getShippingId().toString()).setFont(regularFont).setFontSize(9))
                    .add(new Paragraph(salesOrder.getShippingRecipientName()).setFont(regularFont).setFontSize(9))
                    .add(new Paragraph(salesOrder.getShippingAddressLine1()).setFont(regularFont).setFontSize(9));
            if (salesOrder.getShippingAddressLine2() != null && !salesOrder.getShippingAddressLine2().isEmpty()) {
                shipToCell.add(new Paragraph(salesOrder.getShippingAddressLine2()).setFont(regularFont).setFontSize(9));
            }
            shipToCell.add(new Paragraph(salesOrder.getShippingCity() + ", " + salesOrder.getShippingState() + " " + salesOrder.getShippingZipCode()).setFont(regularFont).setFontSize(9))
                    .setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f));

            shipToCell.add(new Paragraph(salesOrder.getShippingCountry() + ", " + salesOrder.getShippingState() + " " + salesOrder.getShippingZipCode()).setFont(regularFont).setFontSize(9))
                    .setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f));
            shipToCell.add(new Paragraph(salesOrder.getShippingPhoneNumber() + ", " + salesOrder.getShippingState() + " " + salesOrder.getShippingZipCode()).setFont(regularFont).setFontSize(9))
                    .setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f));


            // Bill To Cell (Assuming billing address for the customer account is implied by the SalesOrder's Account)
            Cell billToCell = new Cell().add(new Paragraph("Bill To:").setFont(boldFont).setFontSize(10))
                    .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getId().toString()).setFont(regularFont).setFontSize(9))
                    .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getName()).setFont(regularFont).setFontSize(9))
                    .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getAddressLine1()).setFont(regularFont).setFontSize(9))
                    .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getAddressLine2()).setFont(regularFont).setFontSize(9))
            .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getState()).setFont(regularFont).setFontSize(9))
            .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getZipCode()).setFont(regularFont).setFontSize(9))
            .add(new Paragraph(salesOrder.getAccount().getBillingAddress().getCity()).setFont(regularFont).setFontSize(9));


            billToCell.setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f));

            addressTable.addCell(shipToCell);
            addressTable.addCell(billToCell);
            document.add(addressTable);
            document.add(new Paragraph("\n"));

            float[] itemColumnWidths = {0.5f, 1.5f, 0.7f, 0.7f, 1f, 1f, 0.7f, 1.5f, 1f, 1.2f, 0.7f};
            Table itemTable = new Table(UnitValue.createPercentArray(itemColumnWidths));
            itemTable.setWidth(UnitValue.createPercentValue(100));

            itemTable.addHeaderCell(new Cell().add(new Paragraph("LINE").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("ITEM").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("NDC").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("OTC/RX").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("INVOICED QTY").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("ORIG ORDER QTY").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("UOM").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("DOSAGE").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("UNIT PRICE").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("EXTENDED PRICE").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            itemTable.addHeaderCell(new Cell().add(new Paragraph("NOTE CODE").setFont(boldFont).setFontSize(8)).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(ColorConstants.LIGHT_GRAY));

            // Add Product Data Rows
            int lineNumber = 1;
            for (SaleOrderItem item : saleOrderItemList) {
                itemTable.addCell(new Paragraph(String.valueOf(lineNumber++)).setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER));
                itemTable.addCell(new Paragraph(item.getProduct().getItemName() != null ?
                        item.getProduct().getItemName() : "N/A").setFont(regularFont).setFontSize(8));
                itemTable.addCell(new Paragraph(item.getProduct().getNdcCode() != null ?
                        item.getProduct().getNdcCode() : "N/A").setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER));
                itemTable.addCell(new Paragraph(item.getProduct().getCategory().getCategoryName() != null ?
                        item.getProduct().getCategory().getCategoryName() : "N/A").setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER)); // Placeholder
                itemTable.addCell(new Paragraph(String.valueOf(item.getQuantity())).setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER));
               if(item.isApproved()){itemTable.addCell(new Paragraph(String.valueOf(
                        item.getQuantity() + salesOrder.getBackorderItems().stream()
                                .filter(backorderItem -> backorderItem.getProduct().getId().equals(item.getProduct().getId()))
                                .mapToInt(BackorderItem::getQuantity).sum()))
                        .setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER));
               }
               else {
                   itemTable.addCell(new Paragraph(String.valueOf(
                           salesOrder.getItems().stream().mapToInt(SaleOrderItem::getQuantity).sum()))
                           .setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER));
               }

               itemTable.addCell(new Paragraph(item.getProduct().getPackagingUom() != null ?
                        item.getProduct().getPackagingUom() : "N/A").setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.CENTER)); // UOM placeholder
                itemTable.addCell(new Paragraph(item.getProduct().getDosage() != null ? item.getProduct().getAdditionalInfo() : "").setFont(regularFont).setFontSize(8)); // Assuming description exists
                itemTable.addCell(new Paragraph(df.format(item.getUnitPrice() != null ? item.getUnitPrice() : BigDecimal.ZERO)).setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.RIGHT));
                itemTable.addCell(new Paragraph(df.format(item.getTotalPrice() != null ? item.getTotalPrice() : BigDecimal.ZERO)).setFont(regularFont).setFontSize(8).setTextAlignment(TextAlignment.RIGHT));
                itemTable.addCell(new Paragraph("").setFont(regularFont).setFontSize(8)); // Note Code placeholder
            }
            document.add(itemTable);
            document.add(new Paragraph("\n")); // Add space

            // --- 5. Summary and Net Amount (Right Aligned) ---
            Table summaryTable = new Table(UnitValue.createPercentArray(new float[]{1, 1, 1}));
            summaryTable.setWidth(UnitValue.createPercentValue(50));
            summaryTable.setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.RIGHT);
            summaryTable.setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f));

            // Placeholder for MSGs 1-5 and Comments
            Table notesTable = new Table(UnitValue.createPercentArray(new float[]{1}));
            notesTable.setWidth(UnitValue.createPercentValue(45));
            notesTable.setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.LEFT);
            notesTable.setBorder(Border.NO_BORDER);
            notesTable.addCell(new Cell().add(new Paragraph("Comments:").setFont(boldFont).setFontSize(8)).setBorder(Border.NO_BORDER));
            notesTable.addCell(new Cell().add(new Paragraph(salesOrder.getCustomerNotes() != null ? salesOrder.getCustomerNotes() : "").setFont(regularFont).setFontSize(8)).setBorder(Border.NO_BORDER));


//            // Subtotal
//            summaryTable.addCell(new Cell().add(new Paragraph("SUB TOTAL").setFont(boldFont).setFontSize(9)).setBorder(Border.NO_BORDER));
//            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(regularFont).setFontSize(9).setTextAlignment(TextAlignment.RIGHT)).setBorder(Border.NO_BORDER));
//            summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getTotalAmount() != null ? salesOrder.getTotalAmount() : BigDecimal.ZERO)).setFont(regularFont).setFontSize(9).setTextAlignment(TextAlignment.RIGHT)).setBorder(Border.NO_BORDER));
//
//            // Total RX (Assuming this is final amount after discount for RX items)
//            summaryTable.addCell(new Cell().add(new Paragraph("TOTAL RX:").setFont(boldFont).setFontSize(9)).setBorder(Border.NO_BORDER));
//            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(regularFont).setFontSize(9).setTextAlignment(TextAlignment.RIGHT)).setBorder(Border.NO_BORDER));
//            summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getFinalAmount() != null ? salesOrder.getFinalAmount() : BigDecimal.ZERO)).setFont(regularFont).setFontSize(9).setTextAlignment(TextAlignment.RIGHT)).setBorder(Border.NO_BORDER));
//
//            // Total OTC (Placeholder, assuming this is always 0 or handled separately)
//            summaryTable.addCell(new Cell().add(new Paragraph("TOTAL OTC:").setFont(boldFont).setFontSize(9)).setBorder(Border.NO_BORDER));
//            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(regularFont).setFontSize(9).setTextAlignment(TextAlignment.RIGHT)).setBorder(Border.NO_BORDER));
//            summaryTable.addCell(new Cell().add(new Paragraph(df.format(BigDecimal.ZERO)).setFont(regularFont).setFontSize(9).setTextAlignment(TextAlignment.RIGHT)).setBorder(Border.NO_BORDER));

            // Net Amount
            summaryTable.addCell(new Cell().add(new Paragraph("TOTAL AMOUNT:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getTotalAmount() != null ?
                    salesOrder.getTotalAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));

          summaryTable.addCell(new Cell().add(new Paragraph("DISCOUNTED AMOUNT:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getDiscountAmount() != null ?
                    salesOrder.getDiscountAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));


            summaryTable.addCell(new Cell().add(new Paragraph("FINAL AMOUNT:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getFinalAmount() != null ?
                    salesOrder.getFinalAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
           if(salesOrder.getPaymentMethod().toString().equals("TERMS")){
               summaryTable.addCell(new Cell().add(new Paragraph("GRAND TOTAL DUE:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
               summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
               summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getFinalAmount() != null ? salesOrder.getFinalAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));

           }
            // Grand Total Due
            summaryTable.addCell(new Cell().add(new Paragraph("REMAINING AMOUNT:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
            summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getRemainingAmount() != null ?
                    salesOrder.getRemainingAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));

              if(salesOrder.getIsPaid()) {
                  summaryTable.addCell(new Cell().add(new Paragraph("PAID AMOUNT:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
                  summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
                  summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getPaidAmount() != null ?
                          salesOrder.getPaidAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
              }else{
                  summaryTable.addCell(new Cell().add(new Paragraph("PAID AMOUNT:").setFont(boldFont).setFontSize(10)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
                  summaryTable.addCell(new Cell().add(new Paragraph("$").setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
                  summaryTable.addCell(new Cell().add(new Paragraph(df.format(salesOrder.getFinalAmount() != null ?
                          salesOrder.getPaidAmount() : BigDecimal.ZERO)).setFont(boldFont).setFontSize(10).setTextAlignment(TextAlignment.RIGHT)).setBorder(new SolidBorder(ColorConstants.BLACK, 0.5f)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
              }


            // Combine notes and summary tables into one main layout table
            Table mainLayoutTable = new Table(UnitValue.createPercentArray(new float[]{1, 1}));
            mainLayoutTable.setWidth(UnitValue.createPercentValue(100));
            mainLayoutTable.setBorder(Border.NO_BORDER);

            mainLayoutTable.addCell(new Cell().add(notesTable).setBorder(Border.NO_BORDER));
            mainLayoutTable.addCell(new Cell().add(summaryTable).setBorder(Border.NO_BORDER));
            document.add(mainLayoutTable);

            document.add(new Paragraph("\n"));
            if(salesOrder.getPaymentMethod().toString().equals("TERMS")) {
                // Payment Terms
                document.add(new Paragraph("PAYMENT TERMS: " + getPaymentTerms(userAccount.getTerms()))
                        .setFont(boldFont).setFontSize(9).setTextAlignment(TextAlignment.LEFT));
            }
            // Legal Disclaimer (from screenshot)
            document.add(new Paragraph("\n"));
            document.add(new Paragraph("NON-WHOLESALE CUSTOMERS ARE FINAL DISPENSERS THAT ARE PURCHASING FOR THEIR OWN USE AND WILL NOT REDISTRIBUTE PRESCRIPTION PHARMACEUTICALS TO ANY OTHER ENTITY. DSCSA TRANSACTION DATA FOR QUALIFIED PRESCRIPTION DRUGS CAN BE ACCESSED VIA YOUR USUAL ORDERING PLATFORM, SUCH AS ORDER HISTORY OR AT ANTARSDSCIA.COM/TRACE*")
                    .setFont(regularFont).setFontSize(7).setTextAlignment(TextAlignment.LEFT));
            document.close();
            byte[] pdfBytes = baos.toByteArray();
            InputStream inputStream = new ByteArrayInputStream(pdfBytes);

            // Generate unique filename
            String fileName = "invoice"+UUID.randomUUID()+".pdf";
            String storedPath = fileServiceStrategy.storePdf(inputStream, fileName);
            log.info("invoice PDF stored at: {}", storedPath);
            return storedPath; // Return the path
        } catch (IOException e) {
            throw new IOException("Error generating invoice PDF: " + e.getMessage(), e);
        }
        }
    }