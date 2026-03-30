package com.logitrack.repository;

import com.logitrack.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    // Spring Data JPA génère automatiquement les requêtes CRUD de base
}
