package com.emnuelht.API.Delivery.Controllers;

import com.emnuelht.API.Delivery.Entity.StoresEntity;
import com.emnuelht.API.Delivery.Models.DTOs.StoresDTO;
import com.emnuelht.API.Delivery.Models.Request.NormalDataResponse;
import com.emnuelht.API.Delivery.Models.Request.StoreRequest;
import com.emnuelht.API.Delivery.Models.Response.StoreMenuResponse;
import com.emnuelht.API.Delivery.Repository.StoresRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pl")
public class PublicController {
    @Autowired
    private StoresRepository storesRepository;

    @PostMapping("/store")
    public ResponseEntity<?> store(@Valid @RequestBody StoreRequest request) {
        try {
            StoresEntity store = storesRepository.findByName(request.getName()).get();
            return ResponseEntity.ok(new NormalDataResponse(true, "[neco]", new StoresDTO(
                    store.getName(),
                    store.getDescription(),
                    store.getMessage(),
                    store.getUrlLogo(),
                    store.getPhone(),
                    store.getAddress(),
                    store.getHoursOperation(),
                    store.getDeliveryFee(),
                    store.getLayout(),
                    store.getCreatedAt(),
                    store.getUpdatedAt()
            )));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new StoreMenuResponse(false, e.getMessage(), null));
        }
    }
}
