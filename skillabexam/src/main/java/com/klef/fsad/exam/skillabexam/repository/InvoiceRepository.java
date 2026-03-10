package com.klef.fsad.exam.skillabexam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.exam.skillabexam.model.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer>
{

}