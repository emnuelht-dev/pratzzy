package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartEntity, String> {
    List<Optional<CartEntity>> findByClientId(String clientId);
}
