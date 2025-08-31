package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.MercadoPagoUserTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MercadoPagoUserTokenRepository extends JpaRepository<MercadoPagoUserTokenEntity, String> {}
