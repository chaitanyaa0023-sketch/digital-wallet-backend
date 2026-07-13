package digital_wallet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import digital_wallet.entity.Wallet;
import digital_wallet.service.WalletService;

@RestController
@RequestMapping("/api/wallet")
@CrossOrigin(origins="*")
public class WalletController {

    @Autowired
    private WalletService walletService;

    @PostMapping("/create/{userId}")
    public Wallet createWallet(@PathVariable Long userId) {

        return walletService.createWallet(userId);
    }

    @GetMapping("/{userId}")
    public Wallet getWallet(@PathVariable Long userId) {

        return walletService.getWallet(userId);
    }

}