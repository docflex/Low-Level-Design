package com.scaler.Splitwise.repository;

import com.scaler.Splitwise.model.UserExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserExpenseRepository
        extends JpaRepository<UserExpense, Integer> {
    List<UserExpense> findAllByUserId(int userId);
}
