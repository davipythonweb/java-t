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

    @GetMapping("/{moeda}")
    public ResponseEntity<String> getCotacaoAtual(@PathVariable String moeda) {
        try {
            String url = "https://awesomeapi.com.br" + moeda.toUpperCase() + "-BRL";
            String resposta = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(resposta);
        } catch (Exception e) {
            e.printStackTrace(); // Imprime o erro exato no terminal do Codespaces
            return ResponseEntity.status(500).body("{\"erro\": \"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/historico/{moeda}")
    public ResponseEntity<String> getHistorico5Anos(@PathVariable String moeda) {
        try {
            String url = "https://awesomeapi.com.br" + moeda.toUpperCase() + "-BRL/1825";
            String resposta = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(resposta);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("{\"erro\": \"" + e.getMessage() + "\"}");
        }
    }
}
