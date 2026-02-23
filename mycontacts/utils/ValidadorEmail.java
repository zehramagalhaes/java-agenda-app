package mycontacts.utils;

import java.util.regex.Pattern;

// Classe utilitária para validar formato de email usando regex
public class ValidadorEmail {
    // Regex: 
    // ^[A-Za-z0-9+_.-]+ → início, permite letras, números e alguns símbolos comuns antes do @
    // @[A-Za-z0-9.-]+   → exige o @ seguido de domínio com letras/números/pontos/hífens
    // \.[A-Za-z]{2,}$   → exige um ponto seguido de pelo menos 2 letras (ex.: .com, .br)
    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public static boolean validar(String email) {
        return email != null && Pattern.matches(EMAIL_REGEX, email);
    }
}
