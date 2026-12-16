package modelos;

public class Administrador {
    // Atributos
    private String nombre;
    private String apellidos;
    private String correoElectronico;
    private String contrasena;

    // Constructor
    public Administrador(String nombre, String apellidos, String correoElectronico, String contrasena) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    // Otros metodos

    // Metodo que modifica los datos personales del administrador
    public void modificarDatos(String nombre, String apellidos, String correoElectronico, String contrasena) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
    }

    // Metodo que comprueba las credenciales del administrador
    public boolean comprobarCredenciales(String correoElectronico, String contrasena) {
        return this.correoElectronico.equalsIgnoreCase(correoElectronico)
                && this.contrasena.equals(contrasena);
    }

    // Metodo que pinta los datos del administrador
    public String pinta() {
        return """
                ╔══════════════════════════════════════════════════╗
                  👑 PERFIL DE ADMINISTRADOR
                ╠══════════════════════════════════════════════════╣
                  📝 Nombre:                %s
                  📝 Apellidos:             %s
                  📧 Correo electrónico:    %s
                ╚══════════════════════════════════════════════════╝
                """.formatted(
                nombre,
                apellidos,
                correoElectronico
        );
    }

    // toString
    @Override
    public String toString() {
        return pinta();
    }
}