package br.com.faculdade.gerenciadortarefas.controller;

import br.com.faculdade.gerenciadortarefas.model.Tarefa;
import br.com.faculdade.gerenciadortarefas.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    @Autowired // O Spring injeta o Service aqui
    private TarefaService tarefaService;


    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        Tarefa novaTarefa = tarefaService.criarTarefa(tarefa);
        return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
    }


    @GetMapping
    public List<Tarefa> listarTarefas() {
        return tarefaService.listarTodasTarefas();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefa(@PathVariable Long id) {
        Tarefa tarefa = tarefaService.buscarTarefaPorId(id);
        return ResponseEntity.ok(tarefa); // Retorna 200
    }


    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaDetails) {
        Tarefa tarefaAtualizada = tarefaService.atualizarTarefa(id, tarefaDetails);
        return ResponseEntity.ok(tarefaAtualizada);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        tarefaService.deletarTarefa(id);
        return ResponseEntity.noContent().build(); // Retorna 204
    }
}