package com.klef.fsad.exam.skillabexam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.skillabexam.model.Invoice;
import com.klef.fsad.exam.skillabexam.service.InvoiceService;

@RestController
@RequestMapping("/invoice")
public class InvoiceController 
{
    @Autowired
    private InvoiceService service;

    // POST - Add Invoice
    @PostMapping("/add")
    public String addInvoice(@RequestBody Invoice invoice)
    {
        return service.addInvoice(invoice);
    }

    // GET - View All Invoices
    @GetMapping("/viewall")
    public List<Invoice> viewAllInvoices()
    {
        return service.viewAllInvoices();
    }
}