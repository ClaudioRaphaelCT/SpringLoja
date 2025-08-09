package com.raphael.loja.util;

import com.raphael.loja.dto.produto.ProdutoBusinessDTO;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class MessageBusinessService {
    private final MessageSource messageSource;

    public ProdutoBusinessDTO getMessage(String key, Object... args) {
        String message = messageSource.getMessage(key, args, LocaleContextHolder.getLocale());
        return new ProdutoBusinessDTO(
                LocalDateTime.now(),
                message
        );
    }
    
}
