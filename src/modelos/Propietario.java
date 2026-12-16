package modelos;

public class Propietario {
    // Atributos
    private String nombre;
    private String apellidos;
    private String correoElectronico;
    private String contrasena;
    private Vivienda vivienda;

    // Constructor
    public Propietario(String nombre, String apellidos, String correoElectronico, String contrasena) {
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

    public Vivienda getVivienda() {
        return vivienda;
    }

    // Otros metodos

    // Metodo que modifica los datos personales del propietario
    public void modificarDatos(String nombre, String apellidos, String correoElectronico, String contrasena) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
    }

    // Metodo que comprueba las credenciales del propietario
    public boolean comprobarCredenciales(String correoElectronico, String contrasena) {
        return this.correoElectronico.equalsIgnoreCase(correoElectronico)
                && this.contrasena.equals(contrasena);
    }

    // Metodo que asigna una vivienda al propietario
    public boolean asignarVivienda(Vivienda vivienda) {
        if (this.vivienda != null || vivienda == null) {
            return false;
        }

        this.vivienda = vivienda;
        return true;
    }

    // Metodo que comprueba si el propietario tiene una vivienda
    public boolean tieneVivienda() {
        return vivienda != null;
    }

    // Metodo que pinta los datos del propietario
    public String pinta() {
        return """
                ╔══════════════════════════════════════════════════╗
                  🏠 PERFIL DE PROPIETARIO
                ╠══════════════════════════════════════════════════╣
                  📝 Nombre:                %s
                  📝 Apellidos:             %s
                  📧 Correo electrónico:    %s
                  🏡 Vivienda:              %s
                ╚══════════════════════════════════════════════════╝
                """.formatted(
                nombre,
                apellidos,
                correoElectronico,
                tieneVivienda() ? vivienda.getNombre() : "Sin vivienda registrada"
        );
    }

    // toString
    @Override
    public String toString() {
        return pinta();
    }
}