package com.izvoc.bjectreelationalmapping.Models;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_bloco")
public class Bloco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false)
    private Integer id;
    private Instant inicio;
    private Instant fim;


    public Bloco(Integer id, Instant inicio, Instant fim) {
        this.id = id;
        this.inicio = inicio;
        this.fim = fim;
    }

    public Bloco() {}




    //Atividade ↔ Bloco: um para muitos (1:N)
    @ManyToOne
    @JoinColumn(name ="atividade_id")
    private Atividade atividade;

    //Atividade ↔ Bloco: um para muitos (1:N)




    public Integer getId() {
        return id;
    }

    public Instant getInicio() {
        return inicio;
    }

    public void setInicio(Instant inicio) {
        this.inicio = inicio;
    }

    public Instant getFim() {
        return fim;
    }

    public void setFim(Instant fim) {
        this.fim = fim;
    }

    @Override
    public String toString() {
        return "Bloco{" +
                "inicio=" + inicio +
                ", fim=" + fim +
                '}';
    }
}
