package modelos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Vivienda {
    // Atributos
    private int identificador;
    private String nombre;
    private String localidad;
    private String direccion;
    private int maximoHuespedes;
    private double precioPorNoche;
    private Reserva reserva1;
    private Reserva reserva2;
    private LocalDate inicioNoDisponible;
    private LocalDate finNoDisponible;

    // Constructor
    public Vivienda(int identificador, String nombre, String localidad,
                    String direccion, int maximoHuespedes, double precioPorNoche) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.localidad = localidad;
        this.direccion = direccion;
        this.maximoHuespedes = maximoHuespedes;
        this.precioPorNoche = precioPorNoche;
    }

    // Getters y setters
    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getMaximoHuespedes() {
        return maximoHuespedes;
    }

    public void setMaximoHuespedes(int maximoHuespedes) {
        this.maximoHuespedes = maximoHuespedes;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    public Reserva getReserva1() {
        return reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    public LocalDate getInicioNoDisponible() {
        return inicioNoDisponible;
    }

    public LocalDate getFinNoDisponible() {
        return finNoDisponible;
    }

    // Otros metodos

    // Metodo que modifica los datos de la vivienda
    public void modificarDatos(int identificador, String nombre, String localidad,
                               String direccion, int maximoHuespedes, double precioPorNoche) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.localidad = localidad;
        this.direccion = direccion;
        this.maximoHuespedes = maximoHuespedes;
        this.precioPorNoche = precioPorNoche;
    }

    // Metodo que busca una reserva mediante su identificador
    public Reserva buscarReserva(int identificador) {
        if (reserva1 != null && reserva1.getIdentificador() == identificador) return reserva1;
        if (reserva2 != null && reserva2.getIdentificador() == identificador) return reserva2;
        return null;
    }

    // Metodo que añade una reserva a la vivienda
    public boolean agregarReserva(Reserva nuevaReserva) {

        // Comprobamos que la reserva sea valida y pertenezca a esta vivienda
        if (nuevaReserva == null || nuevaReserva.getVivienda() != this) {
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

    // Metodo que elimina una reserva de la vivienda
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

    // Metodo que devuelve el numero de reservas de la vivienda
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

    // Metodo que comprueba si caben los huespedes indicados
    public boolean cabenHuespedes(int numeroHuespedes) {
        return numeroHuespedes > 0 && numeroHuespedes <= maximoHuespedes;
    }

    // Metodo que comprueba si la vivienda esta disponible entre dos fechas
    public boolean estaDisponible(LocalDate fechaEntrada, LocalDate fechaSalida) {
        return estaDisponible(fechaEntrada, fechaSalida, null);
    }

    // Metodo que comprueba la disponibilidad ignorando una reserva concreta
    public boolean estaDisponible(LocalDate fechaEntrada, LocalDate fechaSalida, Reserva reservaIgnorada) {

        // Comprobamos que las fechas sean validas
        if (fechaEntrada == null || fechaSalida == null
                || !fechaEntrada.isBefore(fechaSalida)) return false;

        // Comprobamos si se solapa con la primera reserva
        if (reserva1 != null && reserva1 != reservaIgnorada
                && !fechaEntrada.isAfter(reserva1.getFechaSalida())
                && !fechaSalida.isBefore(reserva1.getFechaEntrada())) return false;

        // Comprobamos si se solapa con la segunda reserva
        if (reserva2 != null && reserva2 != reservaIgnorada
                && !fechaEntrada.isAfter(reserva2.getFechaSalida())
                && !fechaSalida.isBefore(reserva2.getFechaEntrada())) return false;

        // Comprobamos si se solapa con el periodo de no disponibilidad
        if (inicioNoDisponible != null
                && !fechaEntrada.isAfter(finNoDisponible)
                && !fechaSalida.isBefore(inicioNoDisponible)) return false;

        return true;
    }

    // Metodo que establece un periodo de no disponibilidad
    public boolean establecerPeriodoNoDisponible(LocalDate fechaInicio, LocalDate fechaFin) {

        // Comprobamos que las fechas sean validas
        if (fechaInicio == null || fechaFin == null || !fechaInicio.isBefore(fechaFin)) {
            return false;
        }

        inicioNoDisponible = fechaInicio;
        finNoDisponible = fechaFin;

        return true;
    }

    // Metodo que elimina el periodo de no disponibilidad
    public boolean quitarPeriodoNoDisponible() {

        if (inicioNoDisponible == null) {
            return false;
        }

        inicioNoDisponible = null;
        finNoDisponible = null;

        return true;
    }

    // Metodo que devuelve las reservas de la vivienda en formato de texto
    public String pintaReservas() {
        String resultado = "";

        if (reserva1 != null) resultado += reserva1 + "\n";
        if (reserva2 != null) resultado += reserva2;

        return resultado;
    }

    // Metodo que pinta los datos de la vivienda
    public String pinta() {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String periodoNoDisponible = "Ninguno";

        if (inicioNoDisponible != null) {
            periodoNoDisponible = inicioNoDisponible.format(formatoFecha)
                    + " - " + finNoDisponible.format(formatoFecha);
        }

        return """
                ╔══════════════════════════════════════════════════╗
                  🏠 ALOJAMIENTO CON ID: %d
                ╠══════════════════════════════════════════════════╣
                  🏡 Vivienda:              %s
                  📍 Localidad:             %s
                  🛣️ Dirección:             %s
                  👥 Máximo de huéspedes:   %d
                  💶 Precio por noche:      %.2f €
                  📑 Reservas:              %d
                  📅 No disponible:         %s
                ╚══════════════════════════════════════════════════╝
                """.formatted(
                identificador,
                nombre,
                localidad,
                direccion,
                maximoHuespedes,
                precioPorNoche,
                getNumeroReservas(),
                periodoNoDisponible
        );
    }

    // toString
    @Override
    public String toString() {
        return pinta();
    }
}