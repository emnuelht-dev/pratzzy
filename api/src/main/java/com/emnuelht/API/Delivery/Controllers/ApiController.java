package com.emnuelht.API.Delivery.Controllers;

import com.emnuelht.API.Delivery.Component.JwtUtil;
import com.emnuelht.API.Delivery.Entity.StoreCategoriesEntity;
import com.emnuelht.API.Delivery.Entity.StoreMenuEntity;
import com.emnuelht.API.Delivery.Entity.StoresEntity;
import com.emnuelht.API.Delivery.Entity.UsersEntity;
import com.emnuelht.API.Delivery.Models.DTOs.StoreCategoriesDTO;
import com.emnuelht.API.Delivery.Models.DTOs.StoreMenuDTO;
import com.emnuelht.API.Delivery.Models.DTOs.StoresDTO;
import com.emnuelht.API.Delivery.Models.Request.*;
import com.emnuelht.API.Delivery.Models.Response.NormalListDataResponse;
import com.emnuelht.API.Delivery.Models.Response.NormalResponse;
import com.emnuelht.API.Delivery.Models.Response.StoreMenuResponse;
import com.emnuelht.API.Delivery.Repository.*;
import com.emnuelht.API.Delivery.Services.ErrorsRequestService;
import com.emnuelht.API.Delivery.Services.OAuthService;
import com.emnuelht.API.Delivery.Services.ModelsConstructService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiController {
    @Autowired
    private ModelsConstructService modelsConstructService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private MercadoPagoUserTokenRepository mercadoPagoUserTokenRepository;
    @Autowired
    private StoresRepository storesRepository;
    @Autowired
    private StoreCategoriesRepository storeCategoriesRepository;
    @Autowired
    private StoreMenuRepository storeMenuRepository;
    @Value("${aes.secret}")
    private String secretKey;
    @Autowired
    private OAuthService oAuthService;
    @Autowired
    private ErrorsRequestService errorsRequestService;

    @PutMapping("/store/manage/action")
    public ResponseEntity<?> manageShopAction(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody DataManageShopRequest request,
            BindingResult result) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);
            UsersEntity user = usersRepository.findById(idUser).orElseThrow(() -> new UsernameNotFoundException("Usuário Inválido"));

            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            StoresEntity storesEntity = storesRepository.findByUserId(idUser).orElse(new StoresEntity());
            storesEntity.setName(request.getName());
            storesEntity.setDescription(request.getDescription());
            storesEntity.setMessage(request.getMessage());
            storesEntity.setUrlLogo(request.getUrlLogo());
            storesEntity.setPhone(request.getPhone());
            storesEntity.setAddress(request.getAddress());
            storesEntity.setHoursOperation(request.getHoursOperation());
            storesEntity.setDeliveryFee(request.getDeliveryFee());
            storesEntity.setLayout(request.getLayout());
            storesEntity.setUser(user);
            storesRepository.save(storesEntity);

            return ResponseEntity.ok(new NormalResponse(true, "Ação realizada com sucesso!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new NormalResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/store/manage")
    public ResponseEntity<?> manageShop(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);

            StoresEntity storesEntity = storesRepository.findByUserId(idUser).orElseThrow(() -> new UsernameNotFoundException("Loja não encontrada"));
            return ResponseEntity.ok(new NormalDataResponse(true, null, new StoresDTO(
                    storesEntity.getName(),
                    storesEntity.getDescription(),
                    storesEntity.getMessage(),
                    storesEntity.getUrlLogo(),
                    storesEntity.getPhone(),
                    storesEntity.getAddress(),
                    storesEntity.getHoursOperation(),
                    storesEntity.getDeliveryFee(),
                    storesEntity.getLayout(),
                    storesEntity.getCreatedAt(),
                    storesEntity.getUpdatedAt()
            )));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new NormalResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/store/categories/action")
    public ResponseEntity<?> shopCategoriesAction(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody DataCategoriesRequest request,
            BindingResult result) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);
            UsersEntity user = usersRepository.findById(idUser).orElseThrow(() -> new UsernameNotFoundException("Usuário Inválido"));

            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            StoreCategoriesEntity categories = storeCategoriesRepository.findByUserId(idUser).orElse(new StoreCategoriesEntity());
            categories.setCategories(request.getCategories());
            categories.setUser(user);
            storeCategoriesRepository.save(categories);
            return ResponseEntity.ok(new NormalResponse(true, "Ação realizada com sucesso!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new NormalResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/store/categories")
    public ResponseEntity<?> shopCategories(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);

            StoreCategoriesEntity categories = storeCategoriesRepository.findByUserId(idUser).orElseThrow(() -> new UsernameNotFoundException("Categoria não encontrada"));

            storeCategoriesRepository.save(categories);
            return ResponseEntity.ok(new NormalDataResponse(true, null, new StoreCategoriesDTO(
                    categories.getCategories(),
                    categories.getCreatedAt(),
                    categories.getUpdatedAt()
            )));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new NormalResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/store/menu/action")
    public ResponseEntity<?> storeMenuAction(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody ShopMenuRequest request,
            BindingResult result) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);
            UsersEntity user = usersRepository.findById(idUser).orElseThrow(() -> new UsernameNotFoundException("Usuário Inválido"));

            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            StoreMenuEntity storeMenu = storeMenuRepository.findByIdAndUserId(request.getId(), idUser).orElse(new StoreMenuEntity());
            storeMenu.setUser(user);
            storeMenu.setName(request.getName());
            storeMenu.setDescription(request.getDescription());
            storeMenu.setAmount(request.getAmount());
            storeMenu.setCategory(request.getCategory());
            storeMenu.setUrlOrder(request.getUrlOrder());
            storeMenuRepository.save(storeMenu);

            String method = storeMenu.getId() == null ? "insert" : "update";

            return ResponseEntity.ok(new StoreMenuResponse(true, "Ação realizada com sucesso!", method));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new StoreMenuResponse(false, e.getMessage(), null));
        }
    }

    @DeleteMapping("/store/menu/delete")
    public ResponseEntity<?> storeMenuDelete(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody ShopMenuDetailsRequest request,
            BindingResult result) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            storeMenuRepository.deleteById(request.getId());
            return ResponseEntity.ok(new NormalResponse(true, "Deletedo com sucesso!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new StoreMenuResponse(false, e.getMessage(), null));
        }
    }

    @GetMapping("/store/menu/all")
    public ResponseEntity<?> storeMenuAll(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);

            List<Optional<StoreMenuEntity>> storeMenus = storeMenuRepository.findByUserId(idUser);
            List<Object> list = new ArrayList<>();

            for (Optional<StoreMenuEntity> optional : storeMenus) {
                StoreMenuEntity storeMenu = optional.get();
                list.add(new StoreMenuDTO(
                        storeMenu.getId(),
                        storeMenu.getName(),
                        storeMenu.getDescription(),
                        storeMenu.getAmount(),
                        storeMenu.getCategory(),
                        storeMenu.getUrlOrder(),
                        storeMenu.getCreatedAt().toString(),
                        storeMenu.getUpdatedAt().toString()
                ));
            }

            return ResponseEntity.ok(new NormalListDataResponse(true, "Ação realizada com sucesso!", list));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new StoreMenuResponse(false, e.getMessage(), null));
        }
    }

    @GetMapping("/store/menu")
    public ResponseEntity<?> storeMenu(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody ShopMenuDetailsRequest request) {
        String token = authHeader.substring(7);
        try {
            if (jwtUtil.isTokenExpired(token))
                throw new RuntimeException("Token Inválido!");

            String idUser = jwtUtil.extractId(token);

            StoreMenuEntity storeMenu = storeMenuRepository.findByIdAndUserId(request.getId(), idUser).orElseThrow(() -> new UsernameNotFoundException("Cardápio não encontrado!"));

            return ResponseEntity.ok(new NormalDataResponse(true, "Ação realizada com sucesso!", new StoreMenuDTO(
                    storeMenu.getName(),
                    storeMenu.getDescription(),
                    storeMenu.getAmount(),
                    storeMenu.getCategory(),
                    storeMenu.getUrlOrder(),
                    storeMenu.getCreatedAt().toString(),
                    storeMenu.getUpdatedAt().toString()
            )));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new StoreMenuResponse(false, e.getMessage(), null));
        }
    }
}
