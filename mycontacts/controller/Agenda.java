package mycontacts.controller;

import mycontacts.model.Contato;
import mycontacts.exceptions.ContatoNaoEncontradoException;
import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contato> contatos = new ArrayList<>();

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }

    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
        } else {
            contatos.forEach(System.out::println);
        }
    }

    public Contato buscarPorNome(String nome) throws ContatoNaoEncontradoException {
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        throw new ContatoNaoEncontradoException("Contato não encontrado: " + nome);
    }

    public void removerContato(String nome) throws ContatoNaoEncontradoException {
        Contato contato = buscarPorNome(nome);
        contatos.remove(contato);
    }
}