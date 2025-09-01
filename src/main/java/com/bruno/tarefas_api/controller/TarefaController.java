package com.bruno.tarefas_api.controller;

import com.bruno.tarefas_api.model.Tarefa;
import com.bruno.tarefas_api.repository.TarefaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    @GetMapping
    public List<Tarefa> listarTarefas() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa nova) {
        return repository.findById(id)
                .map(tarefa -> {
                    tarefa.setNome(nova.getNome());
                    tarefa.setDataEntrega(nova.getDataEntrega());
                    tarefa.setResponsavel(nova.getResponsavel());
                    return repository.save(tarefa);
                }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
