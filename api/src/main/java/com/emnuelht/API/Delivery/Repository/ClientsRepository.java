package com.emnuelht.API.Delivery.Repository;

import com.emnuelht.API.Delivery.Entity.ClientsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientsRepository extends JpaRepository<ClientsEntity, String> {

}
