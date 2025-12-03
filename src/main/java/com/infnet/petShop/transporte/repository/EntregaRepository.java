package com.infnet.petShop.transporte.repository;

import com.infnet.petShop.transporte.domain.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntregaRepository extends JpaRepository<Entrega, String> {
}