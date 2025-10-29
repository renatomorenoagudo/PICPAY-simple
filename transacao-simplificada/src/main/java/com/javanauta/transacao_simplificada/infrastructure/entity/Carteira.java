package com.javanauta.transacao_simplificada.infrastructure.entity;

import java.math.BigDecimal;
import lombok.Setter;
import lombok.Getter;


@getter
@setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name="Carteira")
@Table

public class Carteira {
        @id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private BigDecimal saldo;
        @joinColumn(name = "usuario_id")
        @OneToOne
        private Usuario usuario;

}
