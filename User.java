import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nama;
    private int umur;
    private String email;
    private String password;

    public User(String nama, int umur, String email, String password) {
        this.nama = nama;
        this.umur = umur;
        this.email = email;
        this.password = password;
    }

    public String getNama() { 
        return nama; 
    }

    public int getUmur() { 
         return umur; 
    }

    public String getEmail() { 
        return email; 
    }

    public String getPassword() { 
        return password; 
    }

    
}