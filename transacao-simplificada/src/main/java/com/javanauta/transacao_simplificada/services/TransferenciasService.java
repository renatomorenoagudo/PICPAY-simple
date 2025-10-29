package com.javanauta.transacao_simplificada.services;

import com.javanauta.transacao_simplificada.controller.TransacaoDTO;
import com.javanauta.transacao_simplificada.infrastructure.entity.TipoUsuario;
import com.javanauta.transacao_simplificada.infrastructure.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor

public class TransferenciasService {

    private final UsuarioService usuarioService;

    public TransferenciasService(UsuarioService usuarioService) {
        Usuario pagador = usuarioService.buscarUsuario(TransacaoDTO.payer()) ;
        Usuario recebedor = usuarioService.buscarUsuario(TransacaoDTO.payee()) ;
        validaPagadorLojista(pagador);
        validarSaldoUsuario(pagador, transacaoDTO.value());
        validarTransferencia();
    }
    private void validaPagadorLojista(Usuario usuario){
        try {
            if (usuario.getTipoUsuario().equals(TipoUsuario.LOJISTA))
                throw new IllegalArgumentException("Transacao não autorizada para esse usuario");
        }catch(Exception e){
                throw  new IllegalArgumentException(e.getMessage());        }
        }
    public void transferirValores(TransacaoDTO transacaoDTO)

    private void validarSaldoUsuario(Usuario usuario, BigDecimal valor){
        try {
            if (usuario.getCarteira().getSaldo().compareTo(valor) < 0){
                throw new IllegalArgumentException("Transação não autorizada:saldo insuficiente");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private void validarTransferencia(){
        try {
            if (!autorizacaoService.validarTransferencia()) {
                throw new IllegalArgumentException("transação não autorizada pela api");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}

