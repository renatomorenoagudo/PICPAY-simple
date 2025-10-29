package com.javanauta.transacao_simplificada.services;
import com.javanauta.transacao_simplificada.infrastructure.clients.autorizacaoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
@RequiresArgsConstructor

public class AutorizacaoService {
    private final AutorizacaoClient;

    public boolean validarTransferencia(){
        if(Objects.equals(client.validarAutorizacao().data().authorization(), "true")){
            return true;
        }
        return false;

       }

}
