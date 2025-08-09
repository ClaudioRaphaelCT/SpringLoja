package com.raphael.loja.mapper;

import com.raphael.loja.dto.produto.ProdutoRequest;
import com.raphael.loja.dto.produto.ProdutoResponse;
import com.raphael.loja.model.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {
    Produto toEntity(ProdutoRequest produtoRequest);

    ProdutoResponse toDTO(Produto produto);

    List<ProdutoResponse> toDTOList(List<Produto> produtos);

    void updateFromRequest(ProdutoRequest request, @MappingTarget Produto produto);

}
