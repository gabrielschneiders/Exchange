package com.example.exthangl.repository;

import com.example.exthangl.entity.Cryptomoeda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface CryptomoedaRepository extends JpaRepository<Cryptomoeda, Long> {

    Optional<Cryptomoeda> findByAbreviado(String abreviado);

    Optional<Cryptomoeda> findByNome(String nome);
}
