package com.javanauta.transacao_simplificada.infrastructure.clients;
import org.springframework.cloud.openFeign.FeignClient;

@feignClient(url = "https://util.devi.tools/api/v2/authorize", name ="autorizacao")

public interface autorizacaoClient {
    @GetMapping
    AutorizacaoDTO validarAutorizacao();


}
