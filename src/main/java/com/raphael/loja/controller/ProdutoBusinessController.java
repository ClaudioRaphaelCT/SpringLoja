package com.raphael.loja.controller;

import com.raphael.loja.dto.produto.ProdutoBusinessDTO;
import com.raphael.loja.dto.produto.ProdutoRequest;
import com.raphael.loja.service.business.ProdutoBusinessService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/loja/produto")
@AllArgsConstructor
public class ProdutoBusinessController {
    private final ProdutoBusinessService service;

    @PostMapping
    public ResponseEntity<ProdutoBusinessDTO> inserir(@Valid @RequestBody ProdutoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.inserir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoBusinessDTO> atualizar(
            @PathVariable("id") Long id, @Valid @RequestBody ProdutoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.atualizarId(id, request));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ProdutoBusinessDTO> apagarId(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(service.apagarId(id));
    }
}
