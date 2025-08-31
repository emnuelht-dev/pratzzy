package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.PaymentsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreOrdersRepository extends JpaRepository<PaymentsEntity, String> {
}
