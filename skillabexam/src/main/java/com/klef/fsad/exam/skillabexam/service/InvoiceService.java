package com.klef.fsad.exam.skillabexam.service;

import java.util.List;

import com.klef.fsad.exam.skillabexam.model.Invoice;

public interface InvoiceService 
{
    public String addInvoice(Invoice invoice);
    public List<Invoice> viewAllInvoices();
}