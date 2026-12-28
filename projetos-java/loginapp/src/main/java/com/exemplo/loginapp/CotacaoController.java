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

    // Rota final: GET /api/cotacao/{moeda}
    @GetMapping("/{moeda}")
    public ResponseEntity<String> getCotacaoAtual(@PathVariable String moeda) {
        String url = "https://awesomeapi.com.br" + moeda + "-BRL";
        return ResponseEntity.ok(restTemplate.getForObject(url, String.class));
    }

    // Rota final: GET /api/cotacao/historico/{moeda}
    @GetMapping("/historico/{moeda}")
    public ResponseEntity<String> getHistorico5Anos(@PathVariable String moeda) {
        String url = "https://awesomeapi.com.br" + moeda + "-BRL/1825";
        return ResponseEntity.ok(restTemplate.getForObject(url, String.class));
    }
}
