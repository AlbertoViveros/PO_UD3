package modelos;

import java.time.LocalDate;

public class Usuario {
    // Atributos
    private String nombre;
    private String apellidos;
    private String correoElectronico;
    private String contrasena;
    private Reserva reserva1;
    private Reserva reserva2;

    // Constructor
    public Usuario(String nombre, String apellidos, String correoElectronico, String contrasena) {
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

    public Reserva getReserva1() {
        return reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    // Otros metodos

    // Metodo que busca una reserva mediante su identificador
    public Reserva buscarReserva(int identificador) {
        if (reserva1 != null && reserva1.getIdentificador() == identificador) return reserva1;
        if (reserva2 != null && reserva2.getIdentificador() == identificador) return reserva2;
        return null;
    }

    // Metodo que modifica los datos personales del usuario
    public void modificarDatos(String nombre, String apellidos, String correoElectronico, String contrasena) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
    }

    // Metodo que comprueba las credenciales del usuario
    public boolean comprobarCredenciales(String correoElectronico, String contrasena) {
        return this.correoElectronico.equalsIgnoreCase(correoElectronico)
                && this.contrasena.equals(contrasena);
    }

    // Metodo que crea una reserva y la guarda en el usuario y en la vivienda
    public Reserva crearReserva(int identificador, Vivienda vivienda, LocalDate fechaEntrada,
                                LocalDate fechaSalida, int numeroHuespedes) {
        if (vivienda == null || getNumeroReservas() >= 2 || vivienda.getNumeroReservas() >= 2) return null;
        if (!vivienda.cabenHuespedes(numeroHuespedes)) return null;
        if (!vivienda.estaDisponible(fechaEntrada, fechaSalida)) return null;

        Reserva nuevaReserva = new Reserva(identificador, this, vivienda,
                fechaEntrada, fechaSalida, numeroHuespedes);

        if (!agregarReserva(nuevaReserva)) return null;

        if (!vivienda.agregarReserva(nuevaReserva)) {
            eliminarReserva(nuevaReserva);
            return null;
        }

        return nuevaReserva;
    }

    // Metodo que añade una reserva al usuario
    public boolean agregarReserva(Reserva nuevaReserva) {

        // Comprobamos que la reserva sea valida y pertenezca al usuario
        if (nuevaReserva == null || nuevaReserva.getUsuario() != this) {
            return false;
        }

        // Comprobamos que la reserva no este guardada
        if (reserva1 == nuevaReserva || reserva2 == nuevaReserva) {
            return false;
        }

        // Guardamos la reserva en el primer espacio disponible
        if (reserva1 == null) {
            reserva1 = nuevaReserva;
            return true;
        }

        // Guardamos la reserva en el segundo espacio disponible
        if (reserva2 == null) {
            reserva2 = nuevaReserva;
            return true;
        }

        return false;
    }

    // Metodo que elimina una reserva del usuario
    public boolean eliminarReserva(Reserva reserva) {

        // Comprobamos si es la primera reserva
        if (reserva1 == reserva && reserva != null) {
            reserva1 = reserva2;
            reserva2 = null;
            return true;
        }

        // Comprobamos si es la segunda reserva
        if (reserva2 == reserva && reserva != null) {
            reserva2 = null;
            return true;
        }

        return false;
    }

    // Metodo que devuelve el numero de reservas del usuario
    public int getNumeroReservas() {
        int numeroReservas = 0;

        if (reserva1 != null) {
            numeroReservas++;
        }

        if (reserva2 != null) {
            numeroReservas++;
        }

        return numeroReservas;
    }

    // Metodo que devuelve las reservas del usuario en formato de texto
    public String pintaReservas() {
        String resultado = "";

        if (reserva1 != null) resultado += reserva1 + "\n";
        if (reserva2 != null) resultado += reserva2;

        return resultado;
    }

    // Metodo que pinta los datos del usuario
    public String pinta() {
        return """
                ╔══════════════════════════════════════════════════╗
                  👤 PERFIL DE USUARIO
                ╠══════════════════════════════════════════════════╣
                  📝 Nombre:                %s
                  📝 Apellidos:             %s
                  📧 Correo electrónico:    %s
                  📑 Reservas:              %d
                ╚══════════════════════════════════════════════════╝
                """.formatted(
                nombre,
                apellidos,
                correoElectronico,
                getNumeroReservas()
        );
    }

    // toString
    @Override
    public String toString() {
        return pinta();
    }
}