package pt.ipleiria.taskmaster.service;

import pt.ipleiria.taskmaster.model.Estado;
import pt.ipleiria.taskmaster.model.Tarefa;
import java.util.ArrayList;

public class TarefaService {

    //--------------------------------------------------------
    // Atributos
    //--------------------------------------------------------
    private ArrayList<Tarefa> tarefas = new ArrayList<Tarefa>();
    private int proximoId = 1;


    //--------------------------------------------------------
    // UC01 - Adicionar tarefa (implementado pelo Líder)
    //--------------------------------------------------------
    public void adicionar(Tarefa t) {
        t.setId(proximoId);
        proximoId++;
        tarefas.add(t);
    }


    //--------------------------------------------------------
    // UC02 - Apagar tarefa (implementado pelo Líder)
    //--------------------------------------------------------
    public void apagar(int id) {
        int posicao = -1;

        // Procurar a posição da tarefa com esse id
        for (int i = 0; i < tarefas.size(); i++) {
            if (tarefas.get(i).getId() == id) {
                posicao = i;
            }
        }

        // Remover se encontrou
        if (posicao != -1) {
            tarefas.remove(posicao);
        }
    }


    //--------------------------------------------------------
    // UC03 - Marcar como concluída (Elemento B implementa)
    //--------------------------------------------------------
    public void marcarConcluida(int id) {
        // Elemento B implementa aqui
    }


    //--------------------------------------------------------
    // UC04 - Filtrar por estado (Elemento B implementa)
    //--------------------------------------------------------
    public ArrayList<Tarefa> filtrarPorEstado(Estado estado) {
        // Elemento B implementa aqui
        return new ArrayList<Tarefa>();
    }


    //--------------------------------------------------------
    // UC05/UC06 - Editar tarefa (Elemento C implementa)
    //--------------------------------------------------------
    public void editar(int id, Tarefa atualizada) {
        // Elemento C implementa aqui
    }


    //--------------------------------------------------------
    // UC07/UC08 - Listar tarefas (Elemento D implementa)
    //--------------------------------------------------------
    public ArrayList<Tarefa> listarTodas() {
        return tarefas;
    }


    //--------------------------------------------------------
    // Método auxiliar - encontrar tarefa pelo id
    // Devolve null se não encontrar
    //--------------------------------------------------------
    public Tarefa encontrarPorId(int id) {
        for (int i = 0; i < tarefas.size(); i++) {
            if (tarefas.get(i).getId() == id) {
                return tarefas.get(i);
            }
        }
        return null;
    }

}