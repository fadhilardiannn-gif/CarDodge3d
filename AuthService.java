public class AuthService {
    private final UserManager userManager;
    private final FileHandler fileHandler;

    public AuthService(UserManager um, FileHandler fh) {
        this.userManager = um;
        this.fileHandler = fh;
    }

    public boolean register(String nama, int umur, String email, String password) {
        if (!Validator.isValidUmur(umur) || !Validator.isValidEmail(email)) return false;
        if (userManager.emailTerdaftar(email)) return false;

        User user = new User(nama, umur, email, password);
        userManager.addUser(user);
        fileHandler.saveUsers(userManager.getDaftarUser());
        return true;
    }
}