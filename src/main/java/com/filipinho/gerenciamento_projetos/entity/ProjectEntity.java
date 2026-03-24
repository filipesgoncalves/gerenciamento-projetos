package com.filipinho.gerenciamento_projetos.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "TBL_PROJECT")
public class ProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column (name = "dataInicio")
    private LocalDate startDate;
    @Column (name = "dataFim")
    private LocalDate endDate;

    public ProjectEntity(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}