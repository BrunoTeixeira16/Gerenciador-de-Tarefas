package com.example.demo.tarefas.controller;

import com.example.demo.tarefas.model.Tarefa;
import com.example.demo.tarefas.service.TarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
@Tag(name = "Tarefas", description = "API REST para gerenciamento de tarefas")
public class TarefaRestController {

    @Autowired
    private TarefaService tarefaService;

    @Operation(
            summary = "Listar todas as tarefas",
            description = "Retorna uma lista com todas as tarefas cadastradas no sistema"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = Tarefa.class))
    )
    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTodas() {
        List<Tarefa> tarefas = tarefaService.listarTodas();
        return ResponseEntity.ok(tarefas);
    }

    @Operation(
            summary = "Buscar tarefa por ID",
            description = "Retorna uma tarefa específica baseada no ID fornecido"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Tarefa encontrada com sucesso",
                    content = @Content(schema = @Schema(implementation = Tarefa.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tarefa não encontrada"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(
            @Parameter(description = "ID da tarefa a ser buscada", required = true)
            @PathVariable Long id) {
        Optional<Tarefa> tarefa = tarefaService.buscarPorId(id);
        return tarefa.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Criar nova tarefa",
            description = "Cria uma nova tarefa no sistema. Todos os campos são obrigatórios."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Tarefa criada com sucesso",
                    content = @Content(schema = @Schema(implementation = Tarefa.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos fornecidos"
            )
    })
    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(
            @Parameter(description = "Dados da tarefa a ser criada", required = true)
            @Valid @RequestBody Tarefa tarefa) {
        Tarefa tarefaCriada = tarefaService.criarTarefa(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaCriada);
    }

    @Operation(
            summary = "Atualizar tarefa existente",
            description = "Atualiza os dados de uma tarefa existente baseada no ID fornecido"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Tarefa atualizada com sucesso",
                    content = @Content(schema = @Schema(implementation = Tarefa.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tarefa não encontrada"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos fornecidos"
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(
            @Parameter(description = "ID da tarefa a ser atualizada", required = true)
            @PathVariable Long id,
            @Parameter(description = "Dados atualizados da tarefa", required = true)
            @Valid @RequestBody Tarefa tarefa) {
        Optional<Tarefa> tarefaAtualizada = tarefaService.atualizarTarefa(id, tarefa);
        return tarefaAtualizada.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Remover tarefa",
            description = "Remove uma tarefa do sistema baseada no ID fornecido"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Tarefa removida com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tarefa não encontrada"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerTarefa(
            @Parameter(description = "ID da tarefa a ser removida", required = true)
            @PathVariable Long id) {
        boolean removido = tarefaService.removerTarefa(id);
        if (removido) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

