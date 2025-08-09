package com.raphael.loja.dto.produto;

public record ProdutoResponse(
        Long id,
        String nome,
        Integer quantidade,
        Double valor
) {
}
