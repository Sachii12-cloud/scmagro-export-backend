package com.chougule.agroexport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chougule.agroexport.entity.Invoice;

public interface InvoiceRepository
        extends JpaRepository<Invoice, Long> {

}