package com.tarefas.todolist;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;


    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    @DeleteMapping
    public void deletar(@PathVariable long id) {
        repository.deleteById(id);
        System.out.println(">>> Tarefa " + id + "deletada com sucesso!");


    }
}