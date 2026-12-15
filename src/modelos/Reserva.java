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