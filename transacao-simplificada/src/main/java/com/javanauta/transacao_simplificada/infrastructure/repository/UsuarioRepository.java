package com.javanauta.transacao_simplificada.infrastructure.repository
import org.springframework.data.jpa.repository.JpaRepository;

interface UsuarioRepository extends JpaRepository<Usuario, Long>  {
}
