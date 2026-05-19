package Modelo;

public class Usuario {
    private int id;
    private String nombre;
    private String correo;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor completo
    public Usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }
    
    // Constructor para inserción (sin ID)
    public Usuario(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    // Getters y Setters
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

    public String getCorreo() {
        return correo;
    }

   
    public void setCorreo(String correo) {
        
        this.correo = correo;
    }

    @Override
    public String toString() {
        return id + " | " + nombre + " | " + correo;
    }
}