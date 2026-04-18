package com.izvoc.bjectreelationalmapping.Models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tb_categoria")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false)
    private  Integer id;

    private String descricao;
    //    //Atividade ↔ Categoria: muitos para um (N:1) - ok

    @OneToMany(mappedBy ="categoria")
    private Set<Atividade> atividades = new HashSet<>();


    //    //Atividade ↔ Categoria: muitos para um (N:1) - ok



    public Categoria(String descricao, Integer id) {
        this.descricao = descricao;
        this.id = id;
    }

    public Categoria() {}

    public Integer getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                '}';
    }


}
