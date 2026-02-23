package mycontacts.exceptions;

// Exceção customizada para quando um contato não é encontrado
public class ContatoNaoEncontradoException extends Exception {
    public ContatoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
