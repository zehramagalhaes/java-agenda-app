package mycontacts.tests;

import mycontacts.controller.Agenda;
import mycontacts.exceptions.ContatoNaoEncontradoException;
import mycontacts.model.Contato;
import mycontacts.model.ContatoComercial;
import mycontacts.utils.ValidadorEmail;
import mycontacts.utils.ValidadorNome;
import mycontacts.utils.ValidadorTelefone;

public class TestSuite {
    public static void main(String[] args) {
        System.out.println("Running manual tests...");
        testValidators();
        testAgendaOperations();
        System.out.println("All tests completed.");
    }

    private static void testValidators() {
        System.out.println("\n-- Validator tests --");

        // Nome
        assertVal(true, ValidadorNome.validar("José Neto"), "Nome válido com acento");
        assertVal(true, ValidadorNome.validar("Ana123"), "Nome válido com números misturados");
        assertVal(true, ValidadorNome.validar("João Çunha"), "Nome válido com Ç");
        assertVal(false, ValidadorNome.validar("12345"), "Nome inválido apenas números");
        assertVal(false, ValidadorNome.validar(""), "Nome vazio");
        assertVal(false, ValidadorNome.validar("@Carlos"), "Nome inválido com símbolo");

        // Telefone
        assertVal(true, ValidadorTelefone.validar("+55 (11) 99999-8888"), "Telefone válido com +, parênteses e hífen");
        assertVal(true, ValidadorTelefone.validar("190"), "Telefone curto válido (emergência)");
        assertVal(false, ValidadorTelefone.validar("12"), "Telefone muito curto (<3 dígitos)");
        assertVal(false, ValidadorTelefone.validar("phone"), "Telefone inválido com letras");

        // Email
        assertVal(true, ValidadorEmail.validar("user@example.com"), "Email válido");
        assertVal(true, ValidadorEmail.validar("joao.silva@empresa.com.br"), "Email válido com domínio longo");
        assertVal(false, ValidadorEmail.validar("user@"), "Email incompleto");
        assertVal(false, ValidadorEmail.validar(null), "Email nulo");
    }

    private static void testAgendaOperations() {
        System.out.println("\n-- Agenda operations tests --");
        Agenda agenda = new Agenda();
        Contato c1 = new Contato("Alice", "12345678", "a@a.com");
        ContatoComercial c2 = new ContatoComercial("Bob", "87654321", "b@b.com", "Acme");
        Contato c3 = new Contato("Carlos123", "190", "c@c.com");

        // Adicionar contatos
        agenda.adicionarContatoAgenda(c1);
        agenda.adicionarContatoAgenda(c2);
        agenda.adicionarContatoAgenda(c3);

        System.out.println("List should show 3 entries (with formatted phones):");
        agenda.listarContatos();

        // Teste duplicado
        try {
            agenda.adicionarContatoAgenda(new Contato("Alice", "99999999", "dup@dup.com"));
            throw new RuntimeException("Adição de duplicado não lançou exceção");
        } catch (IllegalArgumentException expected) {
            System.out.println("Adição de duplicado lançou exceção conforme esperado");
        }

        // Buscar por nome exato
        try {
            Contato found = agenda.buscarPorNome("Alice");
            assertVal(found == c1, true, "Buscar por nome exato");
        } catch (ContatoNaoEncontradoException e) {
            throw new RuntimeException("Deveria encontrar Alice", e);
        }

        // Buscar por substring
        try {
            Contato found2 = agenda.buscarPorNome("ob");
            assertVal(found2 == c2, true, "Buscar por substring (Bob)");
        } catch (ContatoNaoEncontradoException e) {
            throw new RuntimeException("Deveria encontrar Bob pelo substring", e);
        }

        // Remover contato existente
        try {
            agenda.removerContato("Alice");
            System.out.println("Alice removida com sucesso");
            try {
                agenda.buscarPorNome("Alice");
                throw new RuntimeException("Alice ainda presente após remoção");
            } catch (ContatoNaoEncontradoException ignored) {
                System.out.println("Busca por Alice após remoção retornou exceção conforme esperado");
            }
        } catch (ContatoNaoEncontradoException e) {
            throw new RuntimeException("Falha removendo Alice", e);
        }

        // Remover inexistente
        try {
            agenda.removerContato("Nonexistent");
            throw new RuntimeException("Remoção de contato inexistente não lançou exceção");
        } catch (ContatoNaoEncontradoException expected) {
            System.out.println("Remoção de contato inexistente lançou exceção conforme esperado");
        }
    }

    private static void assertVal(boolean expected, boolean actual, String message) {
        if (actual == expected) {
            System.out.println("[OK] " + message);
        } else {
            System.out.println("[FAIL] " + message + " - expected " + expected + " but got " + actual);
        }
    }
}
