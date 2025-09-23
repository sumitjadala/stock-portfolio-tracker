package com.stock.portfolio.tracker.repo;

import com.stock.portfolio.tracker.dto.Transaction;
import com.stock.portfolio.tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUser(User user);
}
