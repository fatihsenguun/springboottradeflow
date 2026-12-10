package com.fatihsengun.mapper;

import com.fatihsengun.dto.*;
import com.fatihsengun.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IGlobalMapper {


    default <T> DtoPage<T> toDtoPage(Page<T> page) {
        if (page == null) {
            return null;
        }
        return new DtoPage<>(page);
    }

    @Mapping(target = "role", ignore = true)
    @Mapping(target = "wallet", ignore = true)
    @Mapping(target = "favorite", ignore = true)
    User toUserEntity(DtoRegisterUI dtoRegisterUI);

    DtoRegister toDtoRegister(User user);

    @Mapping(target = "totalSalesCount", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "favorites", ignore = true)
    @Mapping(target = "categories", ignore = true)
    Product toProductEntity(DtoProductUI dtoProductUI);

    @Mapping(target = "totalEarning", ignore = true)
    DtoProduct toDtoProduct(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "product", ignore = true)
    ProductImage toProductImageEntity(DtoProductImageUI image);

    List<Product> toListProductEntity(List<DtoProductUI> dtoProductUI);

    List<DtoProduct> toListDtoProduct(List<Product> products);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category toCategoryEntity(DtoCategoryUI dtoCategoryUI);

    DtoCategory toDtoCategory(Category category);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "orderItemList", ignore = true)
    @Mapping(target = "orderNumber", ignore = true)
    Order toOrderEntity(DtoOrderUI dtoOrderUI);

    DtoOrder toDtoOrder(Order order);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "balance", ignore = true)
    @Mapping(target = "currency", ignore = true)
    @Mapping(target = "version", ignore = true)
    Wallet toWalletEntity(DtoWalletUI dtoWalletUI);

    DtoWallet toDtoWallet(Wallet wallet);

    DtoOrderItem toDtoOrderItem(OrderItem orderItem);

    DtoFavorite toDtoFavorite(Favorite favorite);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    Cart toCartEntity(DtoCartUI dtoCartUI);

    DtoCart toDtoCart(Cart cart);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "cart", ignore = true)
    @Mapping(target = "product", ignore = true)
    CartItem toCartItemEntity(DtoCartItemUI dtoCartItemUI);

    DtoCartItem toDtoCartItem(CartItem cartItem);

    DtoUser toDtoUser(User user);


}
