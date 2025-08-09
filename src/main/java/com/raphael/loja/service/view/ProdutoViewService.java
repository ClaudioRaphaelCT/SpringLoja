package com.raphael.loja.service.view;

import com.raphael.loja.dto.produto.ProdutoResponse;
import com.raphael.loja.dto.produto.ProdutoViewDTO;
import com.raphael.loja.exception.NotFoundException;
import com.raphael.loja.mapper.ProdutoMapper;
import com.raphael.loja.model.Produto;
import com.raphael.loja.repository.ProdutoRepository;
import com.raphael.loja.util.MessageViewService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProdutoViewService {
    private final ProdutoMapper mapper;
    private final ProdutoRepository repository;
    private final MessageViewService messageViewService;

    public ProdutoViewDTO<List<ProdutoResponse>> visualizarTodos() {
        List<Produto> produtos = repository.findAll();
        var response = mapper.toDTOList(produtos);
        return messageViewService.getMessageObject("produto.visualizar.todos.sucesso", response);
    }

    public ProdutoViewDTO<ProdutoResponse> visualizarId(Long id) {
        var produto = repository.findById(id).orElseThrow(() -> {
            var msg = messageViewService.getMessageObject("produto.id.inexistente", id);
            return new NotFoundException(msg.mensagem());
        });
        var response = mapper.toDTO(produto);
        return messageViewService.getMessageObject("produto.atualizado.sucesso", response, id);
    }
}
