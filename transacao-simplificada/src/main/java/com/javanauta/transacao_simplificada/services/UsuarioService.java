package com.javanauta.transacao_simplificada.services;
import com.javanauta.transacao_simplificada.infrastructure.exceptions.UserNotFound;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {
    private final UsuarioRepository repository;

    public Usuario buscarUsuario(Long id){
        return repository.findById(id).orElseThrow(() -> new UserNotFound("Usuário não encontrado"));
    }

}
