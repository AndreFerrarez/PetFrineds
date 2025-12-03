package com.infnet.petShop.almoxarifado.repository;

import com.infnet.petShop.almoxarifado.domain.ItemEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemEstoqueRepository extends JpaRepository<ItemEstoque, Long> {
    Optional<ItemEstoque> findByProductId(int productId);
}