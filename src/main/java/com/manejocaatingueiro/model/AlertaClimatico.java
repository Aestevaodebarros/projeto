package com.manejocaatingueiro.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class AlertaClimatico {
    @Getter
    private Long id;
    @Getter @Setter
    private Integer localidadeId;
    @Getter @Setter
    private String tipo;
    @Getter @Setter
    private String severidade;
    @Getter @Setter
    private String mensagem;
    @Getter @Setter
    private String fonte;
    @Getter @Setter
    private Instant criadoEm = Instant.now();
    @Getter @Setter
    private Instant validoAte;
    @Getter @Setter
    private boolean ativo = true;
}
