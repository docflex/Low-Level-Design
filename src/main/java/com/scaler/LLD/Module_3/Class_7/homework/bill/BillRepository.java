package com.scaler.LLD.Module_3.Class_7.homework.bill;

import com.scaler.LLD.Module_3.Class_7.model.Bill;
import com.scaler.LLD.Module_3.Class_7.model.Token;
import com.scaler.LLD.Module_3.Class_7.repository.InMemoryRepository;

import java.util.Optional;

public class BillRepository extends InMemoryRepository<Bill> {

    public Optional<Bill> findByToken(Token token) {
        return findAll().stream()
                .filter(bill -> bill.getToken().getId().equals(token.getId()))
                .findFirst();
    }
}
