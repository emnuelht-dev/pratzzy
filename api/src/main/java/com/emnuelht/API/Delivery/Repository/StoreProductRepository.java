package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.StoreMenuEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoreMenuRepository extends JpaRepository<StoreMenuEntity, String> {
    Optional<StoreMenuEntity> findByIdAndUserId(String id, String userId);
    List<Optional<StoreMenuEntity>> findByUserId(String userId);
}
