package digital_wallet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import digital_wallet.entity.Transaction;
import digital_wallet.service.TransactionService;

@RestController
@RequestMapping("/api/transaction")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Add Money
    @PostMapping("/addMoney/{userId}/{amount}")
    public Transaction addMoney(@PathVariable Long userId,
                                @PathVariable Double amount) {

        return transactionService.addMoney(userId, amount);
    }

    // View Transaction History
    @GetMapping("/{walletId}")
    public List<Transaction> getTransactions(@PathVariable Long walletId) {

        return transactionService.getTransactions(walletId);
    }

    // Transfer Money
    @PostMapping("/transfer/{senderId}/{receiverId}/{amount}")
    public String transferMoney(@PathVariable Long senderId,
                                @PathVariable Long receiverId,
                                @PathVariable Double amount) {

        return transactionService.transferMoney(senderId, receiverId, amount);
    }
}