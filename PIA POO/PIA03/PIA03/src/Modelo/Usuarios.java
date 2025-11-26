package Modelo;
public class Usuarios {
    private String contrasena;
    private String usuario;
    private int id; 
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getContraseña() {
        return contrasena;
    }
    public void setContraseña(String contraseña) {
        this.contrasena = contraseña;
    }
    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }   
}