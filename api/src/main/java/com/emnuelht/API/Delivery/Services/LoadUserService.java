package com.emnuelht.API.Delivery.Services;

import com.emnuelht.API.Delivery.Custom.CustomUserDetails;
import com.emnuelht.API.Delivery.Entity.UsersEntity;
import com.emnuelht.API.Delivery.Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class LoadUserService implements UserDetailsService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        try {
            UsersEntity user = usersRepository.findByEmail(email)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o email: " + email));
            return new CustomUserDetails(user);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
