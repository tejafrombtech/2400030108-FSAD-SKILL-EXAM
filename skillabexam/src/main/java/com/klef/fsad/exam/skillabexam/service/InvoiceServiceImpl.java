package com.klef.fsad.exam.skillabexam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.skillabexam.model.Invoice;
import com.klef.fsad.exam.skillabexam.repository.InvoiceRepository;

@Service
public class InvoiceServiceImpl implements InvoiceService
{
    @Autowired
    private InvoiceRepository repo;

    public String addInvoice(Invoice invoice)
    {
        repo.save(invoice);
        return "Invoice Added Successfully";
    }

    public List<Invoice> viewAllInvoices()
    {
        return repo.findAll();
    }
}