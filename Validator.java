public class Validator {
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
    public static boolean isValidUmur(int umur) {
        return umur > 0;
    }
}