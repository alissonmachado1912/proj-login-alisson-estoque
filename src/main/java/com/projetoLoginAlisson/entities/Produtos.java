package com.projetoLoginAlisson.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "produtos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Produtos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private String nome;
    private Double preco;
    private String url;
    
    @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL)
    private Estoque estoque;
}