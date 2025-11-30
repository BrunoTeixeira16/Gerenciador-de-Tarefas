package com.example.demo.tarefas.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "tarefas")
@Schema(description = "Entidade que representa uma tarefa no sistema")
public class Tarefa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único da tarefa", example = "1")
    private Long id;
    
    @NotBlank(message = "O nome da tarefa é obrigatório")
    @Column(nullable = false, length = 255)
    @Schema(description = "Nome da tarefa", example = "Implementar funcionalidade de login", required = true)
    private String nome;
    
    @NotNull(message = "A data de entrega é obrigatória")
    @Column(nullable = false, name = "data_entrega")
    @Schema(description = "Data de entrega da tarefa", example = "2024-12-31", required = true)
    private LocalDate dataEntrega;
    
    @NotBlank(message = "O responsável é obrigatório")
    @Column(nullable = false, length = 100)
    @Schema(description = "Nome do responsável pela tarefa", example = "João Silva", required = true)
    private String responsavel;

    public Tarefa() {
    }

    public Tarefa(Long id, String nome, LocalDate dataEntrega, String responsavel) {
        this.id = id;
        this.nome = nome;
        this.dataEntrega = dataEntrega;
        this.responsavel = responsavel;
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

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
}

