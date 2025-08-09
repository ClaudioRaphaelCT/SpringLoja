package com.raphael.loja.dto.produto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record ProdutoViewDTO<T>(
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
        @JsonProperty("data")
        LocalDateTime dateTime,
        String mensagem,
        T produtos
) {
}
