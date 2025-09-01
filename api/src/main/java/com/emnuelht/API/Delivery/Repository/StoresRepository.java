package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.StoresEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StoresRepository extends JpaRepository<StoresEntity, String> {
    Optional<StoresEntity> findByUserId(String userId);
    Optional<StoresEntity> findByNameAndUserId(String name, String userId);
    Optional<StoresEntity> findByName(String name);
}
