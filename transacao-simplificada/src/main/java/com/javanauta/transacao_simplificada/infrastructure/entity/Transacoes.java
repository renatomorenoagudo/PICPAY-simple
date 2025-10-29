package com.javanauta.transacao_simplificada.infrastructure.entity;
import sun.util.resources.LocaleData;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Setter;
import lombok.Getter;




@getter
@setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name="Transacao")
@Table

public class Transacoes {
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal valorTransacao;

    @joinColumn(name = "recebedor_id")
    @ManyToOne
    private Usuario recebedor;

    joinColumn(name = "pagador_id")
    @ManyToOne
    private Usuario pagador;
    private LocalDateTime dataHoraTransacao;



}
