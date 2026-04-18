package com.izvoc.bjectreelationalmapping.Models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table (name= "tb_atividade")
public class Atividade {
//Participante ↔ Atividade: muitos para muitos (N:N)


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false)
    private Integer id;
    private String nome;
    private String descricao;
    private double preco;

//Participante ↔ Atividade: muitos para muitos (N:N) ok

    @ManyToMany
    @JoinTable(name = "tb_atividade_participante",
            joinColumns = @JoinColumn(name ="atividade_id"),
            inverseJoinColumns = @JoinColumn(name = "participante_id"))
    private Set<Participante>participantes = new HashSet<>();

    public Set<Participante> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Set<Participante> participantes) {
        this.participantes = participantes;
    }

    //Participante ↔ Atividade: muitos para muitos (N:N) ok


//----------------------------------------------------------------------//

    //Atividade ↔ Bloco: um para muitos (1:N)
    @OneToMany(mappedBy ="atividade")
    private Set<Bloco> blocos = new HashSet<>();

    //Atividade ↔ Bloco: um para muitos (1:N)



//----------------------------------------------------------------------//


    //    //Atividade ↔ Categoria: muitos para um (N:1) - ok

        @ManyToOne
        @JoinColumn(name="categoria_id")
        private Categoria categoria;




//     //Atividade ↔ Categoria: muitos para um (N:1) - ok








    public Atividade(Integer id, String nome, String descricao, double preco) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Atividade{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", preco=" + preco +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}

