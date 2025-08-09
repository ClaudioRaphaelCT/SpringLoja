package com.raphael.loja.util;

import com.raphael.loja.dto.produto.ProdutoViewDTO;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class MessageViewService {
    private final MessageSource messageSource;

    public <T> ProdutoViewDTO<T> getMessageObject(String key, T produto, Object... args) {
        String message = messageSource.getMessage(key, args, LocaleContextHolder.getLocale());
        return new ProdutoViewDTO<>(
                LocalDateTime.now(),
                message,
                produto
        );

    }
}
