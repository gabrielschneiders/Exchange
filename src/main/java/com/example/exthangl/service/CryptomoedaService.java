package com.example.exthangl.service;

import com.example.exthangl.entity.Cryptomoeda;
import com.example.exthangl.hanvlers.MinhaException;
import com.example.exthangl.repository.CryptomoedaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CryptomoedaService {

    @Autowired
    private CryptomoedaRepository cryptomoedaRepository;


    public Cryptomoeda salvarCryptomoeda(Cryptomoeda cryptomoeda) {
        Optional<Cryptomoeda> cryptomoedaSalva = cryptomoedaRepository.findByNome(cryptomoeda.getNome());

        if (cryptomoedaSalva.isEmpty()) {
            throw new MinhaException("Já existe uma cryptomoeda com esse nome: " + cryptomoeda.getNome());
        }

        if (cryptomoeda.getPreco() <= 0) {
            throw new MinhaException(" O preço da criptomoeda deve ser maior que 0 :" + cryptomoeda.getNome());
        }
        if (cryptomoeda.getVolumeNegociado() <= 0) {
            throw new MinhaException(" O volume negociado da criptomoeda não pode ser negativo :" + cryptomoeda.getNome());
        }
        return cryptomoedaRepository.save(cryptomoeda);
    }

    public List<Cryptomoeda> findall() {
        return cryptomoedaRepository.findAll();

    }

    public Cryptomoeda findById(Long id) {
        return cryptomoedaRepository.findById(id).orElse(null);
    }

    public String deletarCrypto(String abreviado) {
        Optional<Cryptomoeda> cryptomoeda = cryptomoedaRepository.findByAbreviado(abreviado);
        if (cryptomoeda.isPresent()) {
            cryptomoedaRepository.deleteById(cryptomoeda.get().getId());
            return "Cryptomoeda deletada com sucesso!";
        } else {
            return "Cryptomoeda não encontrada com essa abreviaçõaq: " + abreviado;
        }
    }


    public Cryptomoeda atualizarCryptomoeda(String abreviado, Cryptomoeda dados) {

        Cryptomoeda existente = cryptomoedaRepository.findByAbreviado(abreviado)
                .orElseThrow(() -> new RuntimeException("Criptomoeda não encontrada"));
        if (dados.getVolumeNegociado() != null && dados.getVolumeNegociado() <= 0) {
            throw new MinhaException(" O volume negociado da criptomoeda não pode ser negativo :" + dados.getVolumeNegociado());
        }

        if (dados.getNome() != null) {
            existente.setNome(dados.getNome());
        }

        if (dados.getPreco() != null) {
            existente.setPreco(dados.getPreco());
        }

        if (dados.getVolumeNegociado() != null) {
            existente.setVolumeNegociado(dados.getVolumeNegociado());
        }

        if (dados.getNivelDeRisco() != null) {
            existente.setNivelDeRisco(dados.getNivelDeRisco());
        }


        if (dados.getAbreviado() != null) {
            existente.setAbreviado(dados.getAbreviado());
        }

        return cryptomoedaRepository.save(existente);
    }
}

