package mycontacts.app;

import mycontacts.controller.Agenda;
import mycontacts.model.Contato;
import mycontacts.exceptions.ContatoNaoEncontradoException;
import mycontacts.utils.ValidadorEmail;
import mycontacts.utils.ValidadorNome;
import mycontacts.utils.ValidadorTelefone;

import java.util.Scanner;
import java.util.NoSuchElementException;

// Classe principal responsável pela interação com o usuário
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao = 0;

        // Loop principal do menu
        do {
            try {
                System.out.println("===== AGENDA DE CONTATOS =====");
                System.out.println("1. Adicionar novo contato");
                System.out.println("2. Listar contatos");
                System.out.println("3. Buscar por nome");
                System.out.println("4. Remover contato");
                System.out.println("5. Sair");
                System.out.print("Escolha uma opção: ");
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {
                    case 1:
                        coletarDadosCadastro(sc, agenda);
                        break;
                    case 2:
                        agenda.listarContatos();
                        break;
                    case 3:
                        System.out.print("Digite o nome ou parte dele: ");
                        String busca = sc.nextLine();
                        Contato encontrado = agenda.buscarPorNome(busca);
                        System.out.println("Encontrado: " + encontrado);
                        break;
                    case 4:
                        System.out.print("Digite o nome: ");
                        String remover = sc.nextLine();
                        agenda.removerContato(remover);
                        break;
                    case 5:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (ContatoNaoEncontradoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números para o menu.");
            } catch (NoSuchElementException e) {
                System.out.println("Entrada finalizada. Saindo...");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 5);

        sc.close();
    }

    // Método auxiliar: coleta dados do usuário e delega cadastro para Agenda
    private static void coletarDadosCadastro(Scanner sc, Agenda agenda) {
        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine().trim();
            if (!ValidadorNome.validar(nome)) {
                throw new IllegalArgumentException("Nome inválido. Use apenas letras e espaços.");
            }

            System.out.print("Telefone: ");
            String telefone = sc.nextLine().trim();
            if (!ValidadorTelefone.validar(telefone)) {
                throw new IllegalArgumentException("Telefone inválido. Use apenas números (3 a 15 dígitos).");
            }

            System.out.print("Email: ");
            String email = sc.nextLine().trim();
            if (!ValidadorEmail.validar(email)) {
                throw new IllegalArgumentException("Email inválido!");
            }

            System.out.print("É contato comercial? (s/n): ");
            String resp = sc.nextLine();
            boolean comercial = resp.equalsIgnoreCase("s");
            String empresa = null;
            if (comercial) {
                System.out.print("Empresa: ");
                empresa = sc.nextLine().trim();
            }

            agenda.cadastrarContato(nome, telefone, email, comercial, empresa);
            System.out.println("Contato adicionado com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
