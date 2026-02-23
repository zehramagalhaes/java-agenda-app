package mycontacts.utils;

public class ValidadorEmail {
    public static boolean validar(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
