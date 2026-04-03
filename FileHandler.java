import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private final String filename;

    public FileHandler(String filename) { this.filename = filename; }

    public void saveUsers(ArrayList<User> users) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(users);
        } catch (Exception e) { e.printStackTrace(); }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<User> loadUsers() {
        File file = new File(filename);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (ArrayList<User>) in.readObject();
        } catch (Exception e) { return new ArrayList<>(); }
    }
}