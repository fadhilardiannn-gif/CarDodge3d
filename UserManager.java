import java.util.ArrayList;

public class UserManager {
    private final ArrayList<User> users = new ArrayList<>();

    public void addUser(User u) { users.add(u); }
    
    public void setDaftarUser(ArrayList<User> savedUsers) {
        this.users.clear();
        this.users.addAll(savedUsers);
    }

    public ArrayList<User> getDaftarUser() { return users; }

    public boolean emailTerdaftar(String email) {
        return users.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public User findUser(String email, String password) {
        return users.stream()
            .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
            .findFirst().orElse(null);
    }
}