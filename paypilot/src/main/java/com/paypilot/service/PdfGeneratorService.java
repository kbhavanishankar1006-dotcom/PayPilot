package com.paypilot.service;
 
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.paypilot.entity.Bill;
import com.paypilot.service.UserService;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.io.ByteArrayOutputStream;
import java.util.Date;
 
@Service
public class PdfGeneratorService {
 
    @Autowired
    private UserService userService;
 
    public ByteArrayOutputStream generatePdf(Bill bill) {
 
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
 
        try {
 
            Document document = new Document();
 
            PdfWriter.getInstance(document, outputStream);
 
            document.open();
 
            document.add(new Paragraph("BILL RECEIPT"));
            document.add(new Paragraph("Bill ID: " + bill.getId()));
            document.add(new Paragraph("User: " + userService.getUserById(bill.getUserId()).getName()));
            document.add(new Paragraph("Title: " + bill.getTitle()));
            document.add(new Paragraph("Amount: ₹" + bill.getAmount()));
            document.add(new Paragraph("Due Date: " + bill.getDueDate()));
            document.add(new Paragraph("Generated Date: " + new Date()));
 
            document.close();
 
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        return outputStream;
    }
}
 