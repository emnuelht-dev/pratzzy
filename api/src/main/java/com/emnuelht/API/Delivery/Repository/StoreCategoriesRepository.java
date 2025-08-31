package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.StoreCategoriesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StoreCategoriesRepository extends JpaRepository<StoreCategoriesEntity, String> {
    Optional<StoreCategoriesEntity> findByUserId(String userId);
}
