package com.chougule.agroexport.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chougule.agroexport.entity.Invoice;
import com.chougule.agroexport.repository.InvoiceRepository;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository repository;

    @Override
    public List<Invoice> getAllInvoices() {
        return repository.findAll();
    }

    @Override
    public Invoice getInvoiceById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Invoice saveInvoice(Invoice invoice) {
        return repository.save(invoice);
    }

    @Override
    public Invoice updateInvoice(Long id, Invoice invoice) {

        Invoice existing =
                repository.findById(id).orElse(null);

        if(existing != null) {

            existing.setInvoiceNumber(
                    invoice.getInvoiceNumber());

            existing.setCustomerName(
                    invoice.getCustomerName());

            existing.setProductName(
                    invoice.getProductName());

            existing.setQuantity(
                    invoice.getQuantity());

            existing.setAmount(
                    invoice.getAmount());

            existing.setInvoiceDate(
                    invoice.getInvoiceDate());

            return repository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteInvoice(Long id) {
        repository.deleteById(id);
    }
}