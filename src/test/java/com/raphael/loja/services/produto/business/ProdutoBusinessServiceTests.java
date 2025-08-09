package com.raphael.loja.services.produto.business;

import com.raphael.loja.dto.produto.ProdutoBusinessDTO;
import com.raphael.loja.dto.produto.ProdutoRequest;
import com.raphael.loja.dto.produto.ProdutoResponse;
import com.raphael.loja.mapper.ProdutoMapper;
import com.raphael.loja.model.Produto;
import com.raphael.loja.repository.ProdutoRepository;
import com.raphael.loja.service.business.ProdutoBusinessService;
import com.raphael.loja.util.MessageBusinessService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProdutoBusinessServiceTests {
    private final LocalDateTime dateTime = LocalDateTime
            .of(2025, 10, 10, 1, 0, 0);
    @Mock
    private ProdutoMapper mapper;
    @Mock
    private MessageBusinessService messageBusinessService;
    @Mock
    private ProdutoRepository repository;

    @InjectMocks
    private ProdutoBusinessService service;


    private Produto produto;
    private Produto produtoSemId;
    private ProdutoRequest produtoRequest;
    private ProdutoResponse produtoResponse;
    private ProdutoBusinessDTO produtoBusinessDTO;

    @BeforeEach
    void setUp() {
        produto = Produto.builder()
                .id(1L)
                .dataCriacao(dateTime)
                .nome("Cadeira")
                .valor(100.00)
                .quantidade(1)
                .build();

        produtoSemId = Produto.builder()
                .nome("Cadeira")
                .valor(100.00)
                .quantidade(1)
                .build();

        produtoRequest = new ProdutoRequest("Cadeira", 1, 100.00);
        produtoResponse = new ProdutoResponse(1L, "Cadeira", 1, 100.00);
        produtoBusinessDTO = new ProdutoBusinessDTO(dateTime,
                "O produto Cadeira foi adicionado com sucesso");

    }

    @Test
    @DisplayName("Deve inserir um novo produto quando não existe.")
    void deveInserirNovoProduto() {
        // Cenário: o repositório não encontra o produto
        when(repository.findByNome(produtoRequest.nome())).thenReturn(Optional.empty());
        when(mapper.toEntity(produtoRequest)).thenReturn(produtoSemId);
        when(repository.save(produtoSemId)).thenReturn(produto);
        when(messageBusinessService
                .getMessage("produto.inserido.sucesso", produtoRequest.nome().toUpperCase()))
                .thenReturn(produtoBusinessDTO);

        // Ação
        ProdutoBusinessDTO resultado = service.inserir(produtoRequest);

        // Verificações
        verify(repository, times(1)).findByNome(produtoRequest.nome());
        verify(repository, times(1)).save(produtoSemId);
        verify(mapper, times(1)).toEntity(produtoRequest);
        verify(messageBusinessService, times(1))
                .getMessage("produto.inserido.sucesso", produtoRequest.nome().toUpperCase());
    }
}
