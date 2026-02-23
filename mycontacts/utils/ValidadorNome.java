package mycontacts.utils;

public class ValidadorNome {
    public static boolean validar(String nome) {
        if (nome == null) return false;
        String trimmed = nome.trim();

        // Regex:
        // ^[\\p{L}\\p{M}0-9 ]+$ → permite letras (com acentos, pois \p{L} cobre letras Unicode e \p{M} marcas de acentuação),
        // números e espaços.
        // Não permite símbolos como @, #, $, etc.
        boolean formatoValido = trimmed.matches("^[\\p{L}\\p{M}0-9 ]+$");

        // Verificação extra: impedir que seja apenas números
        boolean apenasNumeros = trimmed.matches("^[0-9]+$");

        return formatoValido && !apenasNumeros;
    }
}
