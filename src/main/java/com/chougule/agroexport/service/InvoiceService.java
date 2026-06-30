package com.chougule.agroexport.service;

import java.util.List;
import com.chougule.agroexport.entity.Invoice;

public interface InvoiceService {

    List<Invoice> getAllInvoices();

    Invoice getInvoiceById(Long id);

    Invoice saveInvoice(Invoice invoice);

    Invoice updateInvoice(Long id, Invoice invoice);

    void deleteInvoice(Long id);
}