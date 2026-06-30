package com.chougule.agroexport.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chougule.agroexport.entity.Invoice;
import com.chougule.agroexport.service.InvoiceService;

@RestController
@RequestMapping("/invoices")
@CrossOrigin("*")
public class InvoiceController {

    @Autowired
    private InvoiceService service;

    @GetMapping
    public List<Invoice> getAllInvoices() {
        return service.getAllInvoices();
    }

    @GetMapping("/{id}")
    public Invoice getInvoiceById(
            @PathVariable Long id) {

        return service.getInvoiceById(id);
    }

    @PostMapping
    public Invoice saveInvoice(
            @RequestBody Invoice invoice) {

        return service.saveInvoice(invoice);
    }

    @PutMapping("/{id}")
    public Invoice updateInvoice(
            @PathVariable Long id,
            @RequestBody Invoice invoice) {

        return service.updateInvoice(id, invoice);
    }

    @DeleteMapping("/{id}")
    public String deleteInvoice(
            @PathVariable Long id) {

        service.deleteInvoice(id);

        return "Invoice Deleted Successfully";
    }
}