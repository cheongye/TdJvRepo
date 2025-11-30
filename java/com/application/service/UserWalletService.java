package com.application.service;

import java.util.List;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.application.dto.UserWalletDTO;
import com.application.model.UserWallet;
import com.application.repository.UserWalletRepository;

@Service
@Transactional
public class UserWalletService {

	private final UserWalletRepository userWalletRepository;

	public UserWalletService(UserWalletRepository userWalletRepository) {
		this.userWalletRepository = userWalletRepository;
	}

	public List<UserWalletDTO> getWalletBalance(String id) {
		List<UserWallet> walletList = userWalletRepository.findByUserId(id);
		
		 // Check if any wallets were found
        if (walletList.isEmpty()) {
            throw new RuntimeException("Wallet not found for user ID: " + id);
        }
		
		
        // Convert UserWallet entities to UserWalletDTOs
        return walletList.stream()
                .map(wallet -> new UserWalletDTO(wallet.getUserId(), wallet.getCryptocurrency(), wallet.getBalance()))
                .collect(Collectors.toList());
        
	}

}

