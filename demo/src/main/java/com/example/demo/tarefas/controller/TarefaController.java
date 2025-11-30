package com.example.demo.tarefas.controller;

import com.example.demo.tarefas.model.Tarefa;
import com.example.demo.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping
    public String listarTarefas(Model model) {
        model.addAttribute("tarefas", tarefaService.listarTodas());
        model.addAttribute("tarefa", new Tarefa());
        return "index";
    }

    @GetMapping("/{id}")
    public String visualizarTarefa(@PathVariable Long id, Model model) {
        Optional<Tarefa> tarefa = tarefaService.buscarPorId(id);
        if (tarefa.isPresent()) {
            model.addAttribute("tarefa", tarefa.get());
            return "detalhes";
        }
        return "redirect:/tarefas";
    }

    @PostMapping
    public String criarTarefa(@Valid @ModelAttribute Tarefa tarefa, 
                             BindingResult result, 
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("tarefas", tarefaService.listarTodas());
            return "index";
        }
        tarefaService.criarTarefa(tarefa);
        redirectAttributes.addFlashAttribute("mensagem", "Tarefa criada com sucesso!");
        return "redirect:/tarefas";
    }

    @GetMapping("/{id}/editar")
    public String formEditarTarefa(@PathVariable Long id, Model model) {
        Optional<Tarefa> tarefa = tarefaService.buscarPorId(id);
        if (tarefa.isPresent()) {
            model.addAttribute("tarefa", tarefa.get());
            return "editar";
        }
        return "redirect:/tarefas";
    }

    @PostMapping("/{id}/editar")
    public String atualizarTarefa(@PathVariable Long id, 
                                 @Valid @ModelAttribute Tarefa tarefa,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            tarefa.setId(id);
            model.addAttribute("tarefa", tarefa);
            return "editar";
        }
        Optional<Tarefa> tarefaAtualizada = tarefaService.atualizarTarefa(id, tarefa);
        if (tarefaAtualizada.isPresent()) {
            redirectAttributes.addFlashAttribute("mensagem", "Tarefa atualizada com sucesso!");
        } else {
            redirectAttributes.addFlashAttribute("erro", "Tarefa não encontrada!");
        }
        return "redirect:/tarefas";
    }

    @PostMapping("/{id}/remover")
    public String removerTarefa(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean removido = tarefaService.removerTarefa(id);
        if (removido) {
            redirectAttributes.addFlashAttribute("mensagem", "Tarefa removida com sucesso!");
        } else {
            redirectAttributes.addFlashAttribute("erro", "Tarefa não encontrada!");
        }
        return "redirect:/tarefas";
    }
}

