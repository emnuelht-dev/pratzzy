package com.emnuelht.API.Delivery.Component;

import com.emnuelht.API.Delivery.Annotation.UniqueNameStore;
import com.emnuelht.API.Delivery.Custom.CustomUserDetails;
import com.emnuelht.API.Delivery.Entity.StoresEntity;
import com.emnuelht.API.Delivery.Models.Request.DataManageShopRequest;
import com.emnuelht.API.Delivery.Repository.StoresRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class UniqueNameStoreValidator implements ConstraintValidator<UniqueNameStore, DataManageShopRequest> {

    @Autowired
    private StoresRepository storesRepository;

    @Override
    public boolean isValid(DataManageShopRequest request, ConstraintValidatorContext context) {
        if (request.getName() == null || request.getName().isEmpty()) {
            return true;
        }

        // Recupera o ID do usuário logado
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        String userId = userDetails.getUsersEntity().getId();
        System.out.println(userId);

        Optional<StoresEntity> storeOpt = storesRepository.findByNameAndUserId(request.getName(), userId);

        if (storeOpt.isPresent()) {
            StoresEntity store = storeOpt.get();
            return store.getName().equalsIgnoreCase(request.getName());
        }

        return true;
    }
}
