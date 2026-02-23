package mycontacts.controller;

import mycontacts.model.Contato;
import mycontacts.model.ContatoComercial;
import mycontacts.exceptions.ContatoNaoEncontradoException;
import java.util.ArrayList;

// Classe responsável pela lógica de negócio da agenda
public class Agenda {
    private ArrayList<Contato> contatos = new ArrayList<>();

    // Regra de negócio: não permitir contatos duplicados pelo nome
    public void adicionarContatoAgenda(Contato contato) {
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(contato.getNome())) {
                throw new IllegalArgumentException("Já existe um contato com esse nome.");
            }
        }
        contatos.add(contato);
    }

    public void cadastrarContato(String nome, String telefone, String email, boolean comercial, String empresa) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (comercial) {
            adicionarContatoAgenda(new ContatoComercial(nome, telefone, email, empresa));
        } else {
            adicionarContatoAgenda(new Contato(nome, telefone, email));
        }
    }

    // Lista todos os contatos com separadores visuais
    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
        } else {
            for (int i = 0; i < contatos.size(); i++) {
                System.out.println(contatos.get(i));
                if (i < contatos.size() - 1) {
                    System.out.println("--------------------");
                }
            }
        }
    }

    // Busca contato por nome completo ou por trecho
    public Contato buscarPorNome(String nome) throws ContatoNaoEncontradoException {
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome) || c.getNome().toLowerCase().contains(nome.toLowerCase())) {
                return c;
            }
        }
        throw new ContatoNaoEncontradoException("Contato não encontrado: " + nome);
    }

    // Remove contato pelo nome
    public void removerContato(String nome) throws ContatoNaoEncontradoException {
        Contato contato = buscarPorNome(nome);
        contatos.remove(contato);
        System.out.println("Contato removido com sucesso.");
    }
}
