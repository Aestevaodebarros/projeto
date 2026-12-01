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
@ToString(exclude = "senhaHash")
@EqualsAndHashCode(exclude = "senhaHash")
public class Usuario {
    @Getter
    private Long id;
    @Getter @Setter
    private String nome;
    @Getter @Setter
    private String email;
    @Getter @Setter
    private String telefone;
    @Getter @Setter
    private String senhaHash;
    @Getter @Setter
    private PerfilUsuario perfil;
    @Getter @Setter
    private FonteAgua abastecimento;
    @Getter @Setter
    private Integer localidadeId;
    @Getter @Setter
    private PerfilProdutivo perfilProdutivo;
    @Getter @Setter
    private boolean emailVerificado;
    @Getter @Setter
    private boolean consentimentoLocalizacao;
    @Getter @Setter
    private Instant createdAt = Instant.now();
    @Getter @Setter
    private Instant updatedAt = Instant.now();
    public void setId(Long id) { this.id = id; }
    public FonteAgua getTipoAbastecimento() { return abastecimento; }
    public void setTipoAbastecimento(FonteAgua tipoAbastecimento) { this.abastecimento = tipoAbastecimento; }
}
