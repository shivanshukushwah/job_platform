package com.example.job_platform.Security;
import com.example.job_platform.Entity.PaidSubscription;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import org.springframework.stereotype.Component;






public class InvoiceGenerator {

    public static ByteArrayInputStream generateInvoice(PaidSubscription subscription) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Add invoice title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Paragraph title = new Paragraph("Invoice", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph(" ")); // Add space


            PdfPTable table = new PdfPTable(2);

            table.setWidthPercentage(80);
            table.setSpacingBefore(20f);

            table.addCell("Subscription ID");   
            table.addCell(String.valueOf(subscription.getId()));
            table.addCell("Employee ID");
            table.addCell(String.valueOf(subscription.getEmployeeId()));
            table.addCell("Recruiter ID");
            table.addCell(String.valueOf(subscription.getRecruiterId()));
            table.addCell("User Email");
            table.addCell(subscription.getUserEmail());
            table.addCell("Payment Status");
            table.addCell(subscription.getPaymentStatus().toString());
            table.addCell("Start Date");
            table.addCell(subscription.getStartDate().toString());
            table.addCell("End Date");
            table.addCell(subscription.getEndDate().toString());
            table.addCell("Invoice URL");
            table.addCell(subscription.getInvoiceUrl());
            table.addCell("Subscription Type");
            table.addCell(subscription.getSubscriptionType().toString());
            table.addCell("Plan Id");
            table.addCell(String.valueOf(subscription.getPlanId()));
            table.addCell("currency");
            table.addCell(subscription.getCurrency());
            
            // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            table.addCell("Amount");
            table.addCell(String.valueOf(subscription.getAmount()));

            document.add(table);
            document.close();
            
        } catch (DocumentException e) {
            e.printStackTrace();
    

    }
    
        return new ByteArrayInputStream(out.toByteArray());
    }
}


