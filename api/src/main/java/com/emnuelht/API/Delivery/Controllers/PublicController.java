package com.emnuelht.API.Delivery.Controllers;

import com.emnuelht.API.Delivery.Configuration.AESUtil;
import com.emnuelht.API.Delivery.Entity.*;
import com.emnuelht.API.Delivery.Models.DTOs.CartDTO;
import com.emnuelht.API.Delivery.Models.DTOs.StoreCategoriesDTO;
import com.emnuelht.API.Delivery.Models.DTOs.StoreMenuDTO;
import com.emnuelht.API.Delivery.Models.DTOs.StoresDTO;
import com.emnuelht.API.Delivery.Models.Request.*;
import com.emnuelht.API.Delivery.Models.Response.NormalListDataResponse;
import com.emnuelht.API.Delivery.Models.Response.NormalResponse;
import com.emnuelht.API.Delivery.Models.Response.ProductsResponse;
import com.emnuelht.API.Delivery.Repository.*;
import com.emnuelht.API.Delivery.Services.ErrorsRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pl")
public class PublicController {
    @Autowired
    private StoresRepository storesRepository;
    @Value("${aes.secret}")
    private String secretKey;
    @Autowired
    private ErrorsRequestService errorsRequestService;
    @Autowired
    private StoreMenuRepository storeMenuRepository;
    @Autowired
    private StoreCategoriesRepository storeCategoriesRepository;
    @Autowired
    private ClientsRepository clientsRepository;
    @Autowired
    private CartRepository cartRepository;

    @PostMapping("/store")
    public ResponseEntity<?> store(@Valid @RequestBody StoreRequest request, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            StoresEntity store = storesRepository.findByName(request.getName()).get();
            String idEncrypted = AESUtil.encrypt(store.getUser().getId(), secretKey);
            return ResponseEntity.ok(new NormalDataResponse(true, "[neco]", new StoresDTO(
                    idEncrypted,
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
            return ResponseEntity.ok(new NormalResponse(false, e.getMessage()));
        }
    }

    @PostMapping("/store/products")
    public ResponseEntity<?> storeProducts(@Valid @RequestBody StoreProductsRequest request, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            String idDecrypted = AESUtil.decrypt(request.getId(), secretKey);
            List<Optional<StoreMenuEntity>> menus = storeMenuRepository.findByUserId(idDecrypted);
            StoreCategoriesEntity categories = storeCategoriesRepository.findByUserId(idDecrypted).get();

            List<StoreMenuDTO> menuDTOS = new ArrayList<>();
            for (Optional<StoreMenuEntity> optional : menus) {
                StoreMenuEntity menu = optional.get();
                menuDTOS.add(new StoreMenuDTO(
                        AESUtil.encrypt(menu.getId(), secretKey),
                        menu.getName(),
                        menu.getDescription(),
                        menu.getAmount(),
                        menu.getCategory(),
                        menu.getUrlOrder(),
                        menu.getCreatedAt().toString(),
                        menu.getUpdatedAt().toString()
                ));
            }

            StoreCategoriesDTO categoriesDTO = new StoreCategoriesDTO(
                    categories.getCategories(),
                    categories.getCreatedAt(),
                    categories.getUpdatedAt()
            );

            return ResponseEntity.ok(new ProductsResponse(true, menuDTOS, categoriesDTO));
        } catch (Exception e) {
            return ResponseEntity.ok(new NormalResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/cart/add")
    public ResponseEntity<?> cartAdd(@Valid @RequestBody CartRequest request, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            ClientsEntity client = clientsRepository.findById(request.getClientId()).get();
            String idDecrypted = AESUtil.decrypt(request.getMenuId(), secretKey);
            StoreMenuEntity menu = storeMenuRepository.findById(idDecrypted).get();

            CartEntity cart = new CartEntity();
            cart.setClient(client);
            cart.setMenu(menu);
            cart.setQuantity(request.getQuantity());
            cart.setPriceAtTime(request.getPriceAtTime());
            cartRepository.save(cart);

            return ResponseEntity.ok(new NormalResponse(true, "Adicionado ao carrinho com sucesso!"));
        } catch (Exception e) {
            return ResponseEntity.ok(new NormalResponse(false, e.getMessage()));
        }
    }

    @PostMapping("/cart/all")
    public ResponseEntity<?> cartAll(@Valid @RequestBody ClientIdRequest request, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            String idDecrypted = AESUtil.decrypt(request.getId(), secretKey);
            List<Optional<CartEntity>> carts = cartRepository.findByClientId(idDecrypted);
            List<Object> cartList = new ArrayList<>();
            for (Optional<CartEntity> optional : carts) {
                CartEntity cart = optional.get();
                cartList.add(new CartDTO(
                        cart.getId(),
                        cart.getClient().getId(),
                        cart.getMenu().getId(),
                        cart.getQuantity(),
                        cart.getPriceAtTime(),
                        cart.getPaid(),
                        cart.getDeleted(),
                        cart.getCreatedAt().toString(),
                        cart.getUpdatedAt().toString()
                ));
            }

            return ResponseEntity.ok(new NormalListDataResponse(true, "", cartList));
        } catch (Exception e) {
            return ResponseEntity.ok(new NormalResponse(false, e.getMessage()));
        }
    }

    @DeleteMapping("/cart/delete")
    public ResponseEntity<?> cartDelete(@Valid @RequestBody CartIdRequest request, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(errorsRequestService.messageErrors(result.getAllErrors()));
            }

            String idDecrypted = AESUtil.decrypt(request.getId(), secretKey);
            CartEntity cart = cartRepository.findById(idDecrypted).orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

            if (cart.getPaid()) {
                cart.setDeleted(true);
                cartRepository.save(cart);
            } else {
                cartRepository.deleteById(idDecrypted);
            }
            return ResponseEntity.ok(new NormalResponse(true, "Ação realizada com sucesso!"));
        } catch (Exception e) {
            return ResponseEntity.ok(new NormalResponse(false, e.getMessage()));
        }
    }

}
