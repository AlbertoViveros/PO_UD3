package modelos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reserva {
    // Atributos
    private int identificador;
    private Usuario usuario;
    private Vivienda vivienda;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private long noches;
    private int numeroHuespedes;
    private double precioPorNoche;
    private double precioTotal;

    // Constructor
    public Reserva(int identificador, Usuario usuario, Vivienda vivienda,
                   LocalDate fechaEntrada, LocalDate fechaSalida, int numeroHuespedes) {
        this.identificador = identificador;
        this.usuario = usuario;
        this.vivienda = vivienda;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;

        // Calculamos las noches de la reserva
        noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);

        // Calculamos los precios
        precioPorNoche = vivienda.getPrecioPorNoche();
        precioTotal = noches * precioPorNoche;
    }

    // Getters
    public int getIdentificador() {
        return identificador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public long getNoches() {
        return noches;
    }

    public int getNumeroHuespedes() {
        return numeroHuespedes;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    // Otros metodos

    // Metodo que modifica las fechas y el numero de huespedes de una reserva
    public boolean modificarDatos(LocalDate fechaEntrada, LocalDate fechaSalida, int numeroHuespedes) {
        if (fechaEntrada == null || fechaSalida == null || !fechaEntrada.isBefore(fechaSalida)) return false;
        if (numeroHuespedes <= 0 || !vivienda.cabenHuespedes(numeroHuespedes)) return false;
        if (!vivienda.estaDisponible(fechaEntrada, fechaSalida, this)) return false;

        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;
        noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        precioTotal = noches * precioPorNoche;

        return true;
    }

    // Metodo que cancela la reserva tanto del usuario como de la vivienda
    public boolean cancelar() {
        if (usuario == null || vivienda == null) return false;

        boolean eliminadaUsuario = usuario.eliminarReserva(this);
        boolean eliminadaVivienda = vivienda.eliminarReserva(this);

        if (eliminadaUsuario && eliminadaVivienda) return true;

        // Si solo se ha eliminado de un sitio, restauramos la referencia
        if (eliminadaUsuario) usuario.agregarReserva(this);
        if (eliminadaVivienda) vivienda.agregarReserva(this);

        return false;
    }

    // Metodo que pinta los datos de la reserva
    public String pinta() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return """
                ╔══════════════════════════════════════════════════╗
                  🏠 RESERVA CON ID: %d
                ╠══════════════════════════════════════════════════╣
                  👤 Usuario:       %s %s
                  🏡 Vivienda:      %s (ID: %d)
                  📅 Entrada:       %s
                  📅 Salida:        %s
                  🌙 Noches:        %d
                  👥 Huéspedes:     %d
                  💶 Precio/noche:  %.2f €
                  💰 Precio total:  %.2f €
                ╚══════════════════════════════════════════════════╝
                """.formatted(
                identificador,
                usuario.getNombre(), usuario.getApellidos(),
                vivienda.getNombre(), vivienda.getIdentificador(),
                fechaEntrada.format(formato),
                fechaSalida.format(formato),
                noches,
                numeroHuespedes,
                precioPorNoche,
                precioTotal
        );
    }

    // toString
    @Override
    public String toString() {
        return pinta();
    }
}