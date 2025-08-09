package com.raphael.loja.controller;

import com.raphael.loja.dto.produto.ProdutoResponse;
import com.raphael.loja.dto.produto.ProdutoViewDTO;
import com.raphael.loja.service.view.ProdutoViewService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/loja/produto")
@AllArgsConstructor
public class ProdutoViewController {
    private final ProdutoViewService service;

    @GetMapping
    public ResponseEntity<ProdutoViewDTO<List<ProdutoResponse>>> visualizarTodos() {
        return ResponseEntity.ok().body(service.visualizarTodos());
    }

    @GetMapping("{id}")
    public ResponseEntity<ProdutoViewDTO<ProdutoResponse>> visualizarId(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(service.visualizarId(id));
    }
}
