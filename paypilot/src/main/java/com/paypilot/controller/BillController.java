package com.paypilot.controller;
 
import java.io.ByteArrayOutputStream;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
 
import com.paypilot.entity.Bill;
import com.paypilot.service.BillService;
import com.paypilot.service.PdfGeneratorService;
import com.paypilot.service.ScheduledPaymentService;
 
@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "http://localhost:3000")
public class BillController {
 
    @Autowired
    private BillService billService;
 
    @Autowired
    private PdfGeneratorService pdfService;
 
    @Autowired
    private ScheduledPaymentService scheduledService;
 
    @PostMapping
    public ResponseEntity<String> addBill(@RequestBody Bill bill) {
 
        billService.addBill(bill);
 
        scheduledService.createScheduledPaymentFromBill(bill);
 
        return ResponseEntity.ok("Bill Added");
    }
 
    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }
 
    @GetMapping("/{userId}")
    public List<Bill> getBillsByUser(@PathVariable Long userId) {
        return billService.getBillsByUserId(userId);
    }
 
    @GetMapping("/{userId}/{category}")
    public List<Bill> getBillsByCategory(@PathVariable Long userId,
                                         @PathVariable String category) {
 
        return billService.getBillsByUserIdAndCategory(userId, category);
    }
 
    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id) {
 
        try {
            Bill bill = billService.getBillById(id);
 
            ByteArrayOutputStream stream = pdfService.generatePdf(bill);
 
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
 
            return new ResponseEntity<>(stream.toByteArray(), headers, HttpStatus.OK);
 
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
 
    @PutMapping
    public ResponseEntity<String> updateBill(@RequestBody Bill bill) {
 
        billService.updateBill(bill);
 
        return ResponseEntity.ok("Bill Updated");
    }
}
 