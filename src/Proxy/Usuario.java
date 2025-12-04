package Proxy;

class Usuario {
    private String nombre;
    private String rol; // "Administrador" o "Lector"

    public Usuario(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
}