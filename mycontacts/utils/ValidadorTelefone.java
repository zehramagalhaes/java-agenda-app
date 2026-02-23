package mycontacts.utils;

public class ValidadorTelefone {
    public static boolean validar(String telefone) {
        if (telefone == null) return false;
        String trimmed = telefone.trim();

        // Regex:
        // ^\\+?[0-9 ()-]{3,20}$ → permite:
        // - opcional "+" no início (códigos internacionais)
        // - dígitos, espaços, parênteses e hífens
        // - entre 3 e 20 caracteres no total (mínimo 3 para casos como "190")
        boolean formatoValido = trimmed.matches("^\\+?[0-9 ()-]{3,20}$");

        // Verificação extra: garantir que haja pelo menos um dígito
        boolean contemDigitos = trimmed.matches(".*[0-9].*");

        return formatoValido && contemDigitos;
    }

    // Método para formatar o telefone em um padrão legível
    public static String formatar(String telefone) {
        if (telefone == null) return "";
        // Remove tudo que não for dígito
        String digits = telefone.replaceAll("\\D", "");

        // Máscara para números comuns
        if (digits.length() == 11) {
            return String.format("(%s) %s-%s",
                    digits.substring(0, 2),
                    digits.substring(2, 7),
                    digits.substring(7));
        } else if (digits.length() == 10) {
            return String.format("(%s) %s-%s",
                    digits.substring(0, 2),
                    digits.substring(2, 6),
                    digits.substring(6));
        } else {
            // Caso não encaixe em nenhum padrão, retorna como está
            return digits;
        }
    }
}
