package com.raphael.loja.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

@Configuration
public class MessageSourceConfig {

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasenames("classpath:messages/produto/business/mensagens_produto_business_sucesso",
                "classpath:messages/produto/erro/mensagens_produto_erros",
                "classpath:messages/produto/view/mensagens_produto_view_sucesso");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

}
