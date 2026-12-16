package menus;

public class Menus {

    // Metodo que muestra el menú principal
    public static int menuPrincipal() {
        return Integer.parseInt(IO.readln("""
                ╔══════════════════════════════════════════════════╗
                  🏠 PLATAFORMA DE ALOJAMIENTOS
                ╠══════════════════════════════════════════════════╣
                  1. Iniciar sesión
                  2. Registrar una cuenta
                  3. Salir
                ╚══════════════════════════════════════════════════╝
                Selecciona una opción:
                """));
    }

    // Metodo que muestra el menú para seleccionar el tipo de cuenta
    public static int menuTipoCuenta() {
        return Integer.parseInt(IO.readln("""
                ╔══════════════════════════════════════════════════╗
                  📝 REGISTRO DE CUENTA
                ╠══════════════════════════════════════════════════╣
                  1. Usuario
                  2. Propietario
                ╚══════════════════════════════════════════════════╝
                Selecciona el tipo de cuenta:
                """));
    }

    // Metodo que muestra el menú de usuario
    public static int menuUsuario(String nombre) {
        return Integer.parseInt(IO.readln("""
                ╔══════════════════════════════════════════════════╗
                  👤 MENÚ DE USUARIO: %s
                ╠══════════════════════════════════════════════════╣
                  1. Búsqueda de alojamientos
                  2. Ver mis reservas
                  3. Modificar mis reservas
                  4. Ver mi perfil
                  5. Modificar mi perfil
                  6. Cerrar sesión
                ╚══════════════════════════════════════════════════╝
                Selecciona una opción:
                """.formatted(nombre)));
    }

    // Metodo que muestra el menú de propietario
    public static int menuPropietario(String nombre) {
        return Integer.parseInt(IO.readln("""
                ╔══════════════════════════════════════════════════╗
                  🏡 MENÚ DE PROPIETARIO: %s
                ╠══════════════════════════════════════════════════╣
                  1. Ver mis viviendas en alquiler
                  2. Editar mis viviendas
                  3. Ver las reservas de mis viviendas
                  4. Establecer un periodo de no disponibilidad
                  5. Ver mi perfil
                  6. Modificar mi perfil
                  7. Cerrar sesión
                ╚══════════════════════════════════════════════════╝
                Selecciona una opción:
                """.formatted(nombre)));
    }

    // Metodo que muestra el menú de administrador
    public static int menuAdministrador(String nombre) {
        return Integer.parseInt(IO.readln("""
                ╔══════════════════════════════════════════════════╗
                  👑 MENÚ DE ADMINISTRADOR: %s
                ╠══════════════════════════════════════════════════╣
                  1. Ver todas las viviendas en alquiler
                  2. Ver todos los usuarios del sistema
                  3. Ver todas las reservas de viviendas
                  4. Cancelar una reserva
                  5. Ver mi perfil
                  6. Modificar mi perfil
                  7. Cerrar sesión
                ╚══════════════════════════════════════════════════╝
                Selecciona una opción:
                """.formatted(nombre)));
    }

    // Metodos para pedir los datos
    public static String pedirNombre() {
        return IO.readln("Introduce tu nombre: ");
    }

    public static String pedirApellidos() {
        return IO.readln("Introduce tus apellidos: ");
    }

    public static String pedirCorreoElectronico() {
        return IO.readln("Introduce tu correo electrónico: ");
    }

    public static String pedirContrasena() {
        return IO.readln("Introduce tu contraseña: ");
    }

    // Metodos para pedir los datos de una vivienda
    public static int pedirIdentificadorVivienda() {
        return Integer.parseInt(IO.readln("Introduce el identificador de la vivienda: "));
    }

    public static String pedirNombreVivienda() {
        return IO.readln("Introduce el nombre de la vivienda: ");
    }

    public static String pedirLocalidadVivienda() {
        return IO.readln("Introduce la localidad: ");
    }

    public static String pedirDireccionVivienda() {
        return IO.readln("Introduce la dirección: ");
    }

    public static int pedirMaximoHuespedes() {
        return Integer.parseInt(IO.readln("Introduce el número máximo de huéspedes: "));
    }

    public static double pedirPrecioPorNoche() {
        String precioTexto = IO.readln("Introduce el precio por noche (€): ").replace(",", ".");
        return Double.parseDouble(precioTexto);
    }

    public static String pedirFechaInicioNoDisponible() {
        return IO.readln("Introduce la fecha de inicio (dd/MM/yyyy): ");
    }

    public static String pedirFechaFinNoDisponible() {
        return IO.readln("Introduce la fecha de fin (dd/MM/yyyy): ");
    }

    public static String pedirLocalidadBusqueda() {
        return IO.readln("Introduce la localidad que quieres buscar: ");
    }

    public static String pedirFechaEntrada() {
        return IO.readln("Introduce la fecha de entrada (dd/MM/yyyy): ");
    }

    public static String pedirFechaSalida() {
        return IO.readln("Introduce la fecha de salida (dd/MM/yyyy): ");
    }

    public static int pedirNumeroHuespedes() {
        return Integer.parseInt(IO.readln("Introduce el número de huéspedes: "));
    }

    public static int pedirIdentificadorViviendaReserva() {
        return Integer.parseInt(IO.readln("Identificador del alojamiento: "));
    }

    public static int menuGestionarReservas() {
        return Integer.parseInt(IO.readln("""
                ╔══════════════════════════════════════════════════╗
                  📋 GESTIÓN DE RESERVAS
                ╠══════════════════════════════════════════════════╣
                  1. Modificar una reserva
                  2. Cancelar una reserva
                  3. Volver
                ╚══════════════════════════════════════════════════╝
                Selecciona una opción:
                """));
    }

    public static int pedirIdentificadorReserva() {
        return Integer.parseInt(IO.readln("Introduce el identificador de la reserva: "));
    }

}
