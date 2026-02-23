package mycontacts.model;

// Subclasse de Contato que adiciona o campo "empresa"
public class ContatoComercial extends Contato {
    private String empresa;

    // Construtor com validação adicional para empresa
    public ContatoComercial(String nome, String telefone, String email, String empresa) {
        super(nome, telefone, email);
        if (empresa == null || empresa.trim().isEmpty()) {
            throw new IllegalArgumentException("Empresa não pode ser vazia.");
        }
        this.empresa = empresa;
    }

    public String getEmpresa() { return empresa; }

    // Sobrescreve toString para incluir empresa
    @Override
    public String toString() {
        return super.toString() + ", Empresa: " + empresa;
    }
}
