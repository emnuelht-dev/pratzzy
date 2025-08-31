package com.emnuelht.API.Delivery.Services;

import com.emnuelht.API.Delivery.Entity.UsersEntity;
import com.emnuelht.API.Delivery.Models.DTOs.UserDTO;
import com.emnuelht.API.Delivery.Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ModelsConstructService {
    @Autowired
    private UsersRepository usersRepository;

    public UserDTO getUser(String id) {
        UsersEntity entity = usersRepository.findById(id).get();
        UserDTO user = new UserDTO();
        user.setId(entity.getId());
        user.setFirstName(entity.getFirstName());
        user.setLastName(entity.getLastName());
        user.setEmail(entity.getEmail());
        user.setCpf(entity.getCpf());
        user.setPhone(entity.getPhone());
        user.setEmailVerified(entity.isEmailVerified());
        user.setCreatedAt(entity.getCreatedAt());
        user.setUpdatedAt(entity.getUpdatedAt());
        return user;
    }
}
