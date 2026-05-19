package com.example.restaurantSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.restaurantSystem.entity.Receipt;
import com.example.restaurantSystem.repository.ReceiptRepository;

@Service
public class ReceiptService {

    private final ReceiptRepository receiptRepository;

    public ReceiptService(ReceiptRepository receiptRepository) {
        this.receiptRepository = receiptRepository;
    }

    public List<Receipt> getAll() {
        return receiptRepository.findAll();
    }

    public Receipt create(Receipt receipt) {
        return receiptRepository.save(receipt);
    }
}