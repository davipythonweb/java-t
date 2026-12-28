package com.exemplo.loginapp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/cotacao")
public class CotacaoController {

    private final RestTemplate restTemplate = new RestTemplate();

    // Retorna a cotação atual (USD-BRL ou EUR-BRL)
    @GetMapping("/{moeda}")
    public ResponseEntity<String> getCotacaoAtual(@PathVariable String moeda) {
        String url = "https://awesomeapi.com.br" + moeda + "-BRL";
        return ResponseEntity.ok(restTemplate.getForObject(url, String.class));
    }

    // Retorna o fechamento diário dos últimos 5 anos (~1825 dias)
    @GetMapping("/historico/{moeda}")
    public ResponseEntity<String> getHistorico5Anos(@PathVariable String moeda) {
        String url = "https://awesomeapi.com.br" + moeda + "-BRL/1825";
        return ResponseEntity.ok(restTemplate.getForObject(url, String.class));
    }
}
