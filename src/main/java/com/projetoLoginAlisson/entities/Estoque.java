package com.projetoLoginAlisson.entities;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_estoque;

    private String localizacao;

    private Integer quantidade;

    @OneToOne
    @JoinColumn(name = "id_produto", nullable = false) // Mapeia a coluna da chave estrangeira
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Produtos produto;
}