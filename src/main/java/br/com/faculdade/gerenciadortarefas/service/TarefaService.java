package br.com.faculdade.gerenciadortarefas.service;

import br.com.faculdade.gerenciadortarefas.model.Tarefa;
import br.com.faculdade.gerenciadortarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;


    public Tarefa criarTarefa(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }


    public List<Tarefa> listarTodasTarefas() {
        return tarefaRepository.findAll();
    }


    public Tarefa buscarTarefaPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));
    }


    public Tarefa atualizarTarefa(Long id, Tarefa tarefaDetails) {
        Tarefa tarefaExistente = buscarTarefaPorId(id);

        tarefaExistente.setNome(tarefaDetails.getNome());
        tarefaExistente.setDataEntrega(tarefaDetails.getDataEntrega());
        tarefaExistente.setResponsavel(tarefaDetails.getResponsavel());

        return tarefaRepository.save(tarefaExistente);
    }


    public void deletarTarefa(Long id) {
        Tarefa tarefaExistente = buscarTarefaPorId(id);
        tarefaRepository.delete(tarefaExistente);
    }
}