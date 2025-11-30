package com.application.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.application.model.UserWallet;
import com.application.model.UserWalletId;

@Repository
public interface UserWalletRepository extends JpaRepository<UserWallet, UserWalletId> {

    List<UserWallet> findByUserId(String userId);
    
    // Find by composite key
    Optional<UserWallet> findByUserIdAndCryptocurrency(String userId, String cryptocurrency);


}
