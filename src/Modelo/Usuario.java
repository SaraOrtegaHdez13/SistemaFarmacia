package Modelo;

public class Usuario {

    private int id;
    private String nombre;
    private String password;
    private String puesto;

    public Usuario() {

    }

    public Usuario(int id, String nombre, String password, String puesto) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.puesto = puesto;
    }

    public Usuario(int id, String nombre, String password) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

}
