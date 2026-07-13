package digital_wallet.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import digital_wallet.entity.Transaction;
import digital_wallet.entity.Wallet;
import digital_wallet.repository.TransactionRepository;
import digital_wallet.repository.WalletRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private WalletRepository walletRepository;

    // Add Money
    public Transaction addMoney(Long userId, Double amount) {

        Wallet wallet = walletRepository.findByUserId(userId).orElse(null);

        if (wallet == null) {
            return null;
        }

        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);

        Transaction transaction = new Transaction();
        transaction.setWallet(wallet);
        transaction.setAmount(amount);
        transaction.setTransactionType("CREDIT");
        transaction.setTransactionDate(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    // View Transactions
    public List<Transaction> getTransactions(Long walletId) {

        return transactionRepository.findByWalletWalletId(walletId);
    }

    // Transfer Money
    public String transferMoney(Long senderUserId, Long receiverUserId, Double amount) {

        Wallet senderWallet = walletRepository.findByUserId(senderUserId).orElse(null);
        Wallet receiverWallet = walletRepository.findByUserId(receiverUserId).orElse(null);

        if (senderWallet == null || receiverWallet == null) {
            return "Wallet not found";
        }

        if (senderWallet.getBalance() < amount) {
            return "Insufficient Balance";
        }

        // Deduct from sender
        senderWallet.setBalance(senderWallet.getBalance() - amount);

        // Add to receiver
        receiverWallet.setBalance(receiverWallet.getBalance() + amount);

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        // Sender Transaction
        Transaction debit = new Transaction();
        debit.setWallet(senderWallet);
        debit.setAmount(amount);
        debit.setTransactionType("DEBIT");
        debit.setTransactionDate(LocalDateTime.now());

        // Receiver Transaction
        Transaction credit = new Transaction();
        credit.setWallet(receiverWallet);
        credit.setAmount(amount);
        credit.setTransactionType("CREDIT");
        credit.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(debit);
        transactionRepository.save(credit);

        return "Money Transferred Successfully";
    }
}

