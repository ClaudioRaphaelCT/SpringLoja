package com.raphael.loja.dto.produto;

import jakarta.validation.constraints.*;

public record ProdutoRequest(
        @NotBlank(message = "produto.nome.em.branco")
        @Size(min = 3, max = 20, message = "produto.nome.tamanho")
        String nome,
        @NotNull(message = "produto.quantidade.nula")
        @Min(value = 1, message = "produto.quantidade.minima")
        @Max(value = 99, message = "produto.quantidade.maxima")
        Integer quantidade,
        @NotNull(message = "produto.valor.nulo")
        @Min(value = 1, message = "produto.valor.minimo")
        @Max(value = 99999, message = "produto.valor.maximo")
        Double valor
) {

}
