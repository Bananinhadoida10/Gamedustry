package com.GustavoM.Gamedustry.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Modelo {
    @Id
    @GeneratedValue
    private Integer id;
    private String titulo;
    private String desenvolvedora;
    private Integer lancamento;
    private Double preco;

    public Modelo(Integer id, String titulo, Integer lancamento, String desenvolvedora, Double preco) {
        this.id = id;
        this.titulo = titulo;
        this.lancamento = lancamento;
        this.desenvolvedora = desenvolvedora;
        this.preco = preco;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getLancamento() {
        return lancamento;
    }

    public void setLancamento(int lancamento) {
        this.lancamento = lancamento;
    }

    public String getDesenvolvedora() {
        return desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora) {
        this.desenvolvedora = desenvolvedora;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public Modelo() {
    }
}
