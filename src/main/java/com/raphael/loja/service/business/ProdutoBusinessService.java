package com.raphael.loja.service.business;

import com.raphael.loja.dto.produto.ProdutoBusinessDTO;
import com.raphael.loja.dto.produto.ProdutoRequest;
import com.raphael.loja.exception.NotFoundException;
import com.raphael.loja.mapper.ProdutoMapper;
import com.raphael.loja.repository.ProdutoRepository;
import com.raphael.loja.util.MessageBusinessService;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
@AllArgsConstructor
public class ProdutoBusinessService {
    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;
    private final MessageBusinessService message;


    public ProdutoBusinessDTO inserir(ProdutoRequest request) {
        var produtoExistente = repository.findByNome(request.nome());
        if (produtoExistente.isPresent()) {
            var produto = produtoExistente.get();
            var novaQuantidade = produto.getQuantidade() + request.quantidade();
            produto.setQuantidade(novaQuantidade);
            produto = repository.save(produto);
            return message.getMessage("produto.atualizado.sucesso", request.nome().toUpperCase());
        }
        var novoProduto = mapper.toEntity(request);
        novoProduto = repository.save(novoProduto);
        return message.getMessage("produto.inserido.sucesso", request.nome().toUpperCase());
    }

    public ProdutoBusinessDTO atualizarId(Long id, ProdutoRequest request) {
        log.info("INICIO service atualizarId");
        log.debug("Valida se o id {} existe na base de dados", id);
        var produto = repository.findById(id).orElseThrow(() -> {
            var msg = message.getMessage("produto.id.inexistente", id);
            return new NotFoundException(msg.mensagem());
        });
        log.debug("Transforma request: {} em produto: {} para atualizar", request, produto);
        mapper.updateFromRequest(request, produto);
        produto = repository.save(produto);
        log.debug("Salva produto {}", produto);
        log.info("FIM service atualizarID");
        return message.getMessage("produto.atualizado.sucesso", request.nome());
    }

    public ProdutoBusinessDTO apagarId(Long id) {
        var produto = repository.findById(id).orElseThrow(() -> {
            var msg = message.getMessage("produto.id.inexistente", id);
            return new NotFoundException(msg.mensagem());
        });
        repository.deleteById(id);
        return message.getMessage("produto.apagar.sucesso", id);
    }

}
