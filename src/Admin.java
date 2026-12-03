package model;

public class Admin {

    private int idAdmin;
    private String nama;
    private String username;
    private String passwordHash;

    public Admin(int idAdmin, String nama,
            String username, String passwordHash) {

        this.idAdmin = idAdmin;
        this.nama = nama;
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}