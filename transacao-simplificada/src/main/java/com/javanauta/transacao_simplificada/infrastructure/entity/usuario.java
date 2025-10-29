package com.javanauta.transacao_simplificada.infrastructure.entity;

import jdk.internal.vm.annotation.Stable;
import lombok.Setter;
import lombok.Getter;
import javax.annotation.processing.Generated;

@getter
@setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name="usuario")
@Table

public class usuario {
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeCompleto;
    @column(unique = true, nullable = false)
    private String email;
    @column(unique = true, nullable = false)
    private String CpfCnpj;
    private String senha;
    @oneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Carteira carteira;
    private TipoUsuario tipoUsuario;

}
