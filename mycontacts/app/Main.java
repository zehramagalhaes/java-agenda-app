package mycontacts.app;

import mycontacts.controller.Agenda;
import mycontacts.model.Contato;
import mycontacts.model.ContatoComercial;
import mycontacts.exceptions.ContatoNaoEncontradoException;
import mycontacts.utils.ValidadorEmail;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao;

        do {
            System.out.println("\n===== AGENDA DE CONTATOS =====");
            System.out.println("1. Adicionar novo contato");
            System.out.println("2. Listar contatos");
            System.out.println("3. Buscar por nome");
            System.out.println("4. Remover contato");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    if (!ValidadorEmail.validar(email)) {
                        System.out.println("Email inválido!");
                        break;
                    }

                    System.out.print("É contato comercial? (s/n): ");
                    String resp = sc.nextLine();
                    if (resp.equalsIgnoreCase("s")) {
                        System.out.print("Empresa: ");
                        String empresa = sc.nextLine();
                        agenda.adicionarContato(new ContatoComercial(nome, telefone, email, empresa));
                    } else {
                        agenda.adicionarContato(new Contato(nome, telefone, email));
                    }
                    break;

                case 2:
                    agenda.listarContatos();
                    break;

                case 3:
                    System.out.print("Nome para buscar: ");
                    String busca = sc.nextLine();
                    try {
                        System.out.println(agenda.buscarPorNome(busca));
                    } catch (ContatoNaoEncontradoException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Nome para remover: ");
                    String remover = sc.nextLine();
                    try {
                        agenda.removerContato(remover);
                        System.out.println("Contato removido com sucesso!");
                    } catch (ContatoNaoEncontradoException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 5);

        sc.close();
    }
}