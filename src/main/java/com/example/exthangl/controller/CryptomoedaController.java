package com.example.exthangl.controller;

import com.example.exthangl.entity.Cryptomoeda;
import com.example.exthangl.service.CryptomoedaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/cryptomoedas")
public class CryptomoedaController {
    @Autowired
    private CryptomoedaService cryptomoedaService;

    @PostMapping
    public Cryptomoeda criarCryptomoeda(@RequestBody Cryptomoeda cryptomoeda) {
        return cryptomoedaService.salvarCryptomoeda(cryptomoeda);

    }

    @GetMapping("/{id}")
    public Cryptomoeda findById(@PathVariable Long id) {
        return cryptomoedaService.findById(id);
    }

    @GetMapping
    public List<Cryptomoeda> findAll() {
        return cryptomoedaService.findall();
    }

    @DeleteMapping("/{abreviado}")
    public String deletarCrypto(@PathVariable String abreviado) {
        return cryptomoedaService.deletarCrypto(abreviado);

    }
    @PutMapping("/{abreviado}")
    public Cryptomoeda atualizarCryptomoeda(@PathVariable String abreviado,
                                 @RequestBody Cryptomoeda dados) {
        return cryptomoedaService.atualizarCryptomoeda(abreviado, dados);
    }

}
