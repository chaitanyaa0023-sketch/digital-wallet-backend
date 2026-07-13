package digital_wallet.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import digital_wallet.entity.User;
import digital_wallet.entity.Wallet;
import digital_wallet.repository.UserRepository;
import digital_wallet.repository.WalletRepository;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private UserRepository userRepository;

    public Wallet createWallet(Long userId) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return null;
        }

        Optional<Wallet> existing = walletRepository.findByUserId(userId);

        if (existing.isPresent()) {
            return existing.get();
        }

        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setBalance(0.0);

        return walletRepository.save(wallet);
    }

    public Wallet getWallet(Long userId) {

        return walletRepository.findByUserId(userId).orElse(null);
    }

}


