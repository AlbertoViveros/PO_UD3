import Utils.Utils;
import menus.Menus;
import modelos.Usuario;
import modelos.Propietario;
import modelos.Administrador;
import modelos.Vivienda;
import modelos.Reserva;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

void main() {

    // Declaración de perfiles registrados
    Usuario usuario1 = null;
    Usuario usuario2 = null;

    Propietario propietario1 = null;
    Propietario propietario2 = null;

    Administrador administrador = new Administrador("Antonio", "Toranzo", "admin@prueba.com", "1234");

    int opcion;
    int siguienteIdentificadorReserva = 1;

    // Menú principal
    do {
        Utils.limpiaPantalla();
        opcion = Menus.menuPrincipal();

        // Iniciar sesión
        if (opcion == 1) {

            // Pedimos las credenciales
            String correoElectronico = Menus.pedirCorreoElectronico().trim();
            String contrasena = Menus.pedirContrasena();
            boolean inicioCorrecto = false;
            int tipoPerfil = 0;
            String nombrePerfil = "";
            Propietario propietarioSesion = null;
            Usuario usuarioSesion = null;

            // Comprobamos si las credenciales pertenecen al administrador
            if (administrador.comprobarCredenciales(correoElectronico, contrasena)) {
                tipoPerfil = 3;
                nombrePerfil = administrador.getNombre();
                inicioCorrecto = true;
                IO.println("Bienvenida " + nombrePerfil + ", perfil de administración");
            }

            // Comprobamos si las credenciales pertenecen al primer usuario
            if (!inicioCorrecto && usuario1 != null
                    && usuario1.comprobarCredenciales(correoElectronico, contrasena)) {
                usuarioSesion = usuario1;
                tipoPerfil = 1;
                nombrePerfil = usuario1.getNombre();
                inicioCorrecto = true;
                IO.println("Bienvenido " + nombrePerfil
                        + ", busca un alojamiento para tus próximas vacaciones");
            }

            // Comprobamos si las credenciales pertenecen al segundo usuario
            if (!inicioCorrecto && usuario2 != null
                    && usuario2.comprobarCredenciales(correoElectronico, contrasena)) {
                usuarioSesion = usuario2;
                tipoPerfil = 1;
                nombrePerfil = usuario2.getNombre();
                inicioCorrecto = true;
                IO.println("Bienvenido " + nombrePerfil
                        + ", busca un alojamiento para tus próximas vacaciones");
            }

            // Comprobamos si las credenciales pertenecen al primer propietario
            if (!inicioCorrecto && propietario1 != null
                    && propietario1.comprobarCredenciales(correoElectronico, contrasena)) {
                propietarioSesion = propietario1;
                tipoPerfil = 2;
                nombrePerfil = propietario1.getNombre();
                inicioCorrecto = true;
                IO.println("Bienvenido " + nombrePerfil + ", gestiona tus viviendas en alquiler");
            }

            // Comprobamos si las credenciales pertenecen al segundo propietario
            if (!inicioCorrecto && propietario2 != null
                    && propietario2.comprobarCredenciales(correoElectronico, contrasena)) {
                propietarioSesion = propietario2;
                tipoPerfil = 2;
                nombrePerfil = propietario2.getNombre();
                inicioCorrecto = true;
                IO.println("Bienvenido " + nombrePerfil + ", gestiona tus viviendas en alquiler");
            }

            // Si el inicio de sesión es correcto, mostramos el menú correspondiente
            if (inicioCorrecto) {
                int opcionPerfil;
                int opcionCerrarSesion = tipoPerfil == 1 ? 6 : 7;

                do {
                    opcionPerfil = 0;
                    if (tipoPerfil == 1) opcionPerfil = Menus.menuUsuario(nombrePerfil);
                    if (tipoPerfil == 2) opcionPerfil = Menus.menuPropietario(nombrePerfil);
                    if (tipoPerfil == 3) opcionPerfil = Menus.menuAdministrador(nombrePerfil);

                    // Opción 1 del usuario: buscar alojamientos
                    if (tipoPerfil == 1 && opcionPerfil == 1) {
                        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        IO.println("""
                                ╔══════════════════════════════════════════════════╗
                                  🔎 BÚSQUEDA DE ALOJAMIENTOS
                                ╠══════════════════════════════════════════════════╣
                                  Busca viviendas por localidad, fechas y huéspedes.
                                ╚══════════════════════════════════════════════════╝
                                """);

                        String localidadBuscada = Menus.pedirLocalidadBusqueda().trim();
                        LocalDate fechaEntrada = LocalDate.parse(Menus.pedirFechaEntrada(), formatoFecha);
                        LocalDate fechaSalida = LocalDate.parse(Menus.pedirFechaSalida(), formatoFecha);
                        int numeroHuespedes = Menus.pedirNumeroHuespedes();

                        if (!fechaEntrada.isBefore(fechaSalida)) IO.println(
                                "La fecha de entrada debe ser anterior a la fecha de salida."
                        );

                        if (fechaEntrada.isBefore(fechaSalida) && numeroHuespedes > 0) {
                            IO.println("Buscando alojamientos...");

                            // Comprobamos si la primera vivienda pertenece a la localidad buscada
                            boolean vivienda1Encontrada = propietario1 != null
                                    && propietario1.tieneVivienda()
                                    && propietario1.getVivienda().getLocalidad()
                                    .equalsIgnoreCase(localidadBuscada);

                            // Comprobamos si la segunda vivienda pertenece a la localidad buscada
                            boolean vivienda2Encontrada = propietario2 != null
                                    && propietario2.tieneVivienda()
                                    && propietario2.getVivienda().getLocalidad()
                                    .equalsIgnoreCase(localidadBuscada);

                            // Clasificamos la primera vivienda según su capacidad y disponibilidad
                            boolean vivienda1Pequena = vivienda1Encontrada
                                    && !propietario1.getVivienda().cabenHuespedes(numeroHuespedes);
                            boolean vivienda1Disponible = vivienda1Encontrada
                                    && propietario1.getVivienda().cabenHuespedes(numeroHuespedes)
                                    && propietario1.getVivienda().estaDisponible(fechaEntrada, fechaSalida);
                            boolean vivienda1Ocupada = vivienda1Encontrada
                                    && propietario1.getVivienda().cabenHuespedes(numeroHuespedes)
                                    && !propietario1.getVivienda().estaDisponible(fechaEntrada, fechaSalida);

                            // Clasificamos la segunda vivienda según su capacidad y disponibilidad
                            boolean vivienda2Pequena = vivienda2Encontrada
                                    && !propietario2.getVivienda().cabenHuespedes(numeroHuespedes);
                            boolean vivienda2Disponible = vivienda2Encontrada
                                    && propietario2.getVivienda().cabenHuespedes(numeroHuespedes)
                                    && propietario2.getVivienda().estaDisponible(fechaEntrada, fechaSalida);
                            boolean vivienda2Ocupada = vivienda2Encontrada
                                    && propietario2.getVivienda().cabenHuespedes(numeroHuespedes)
                                    && !propietario2.getVivienda().estaDisponible(fechaEntrada, fechaSalida);

                            boolean hayViviendas = vivienda1Encontrada || vivienda2Encontrada;
                            boolean hayDisponibles = vivienda1Disponible || vivienda2Disponible;

                            if (!hayViviendas) IO.println("No hay alojamientos en la localidad indicada.");

                            if (hayViviendas && !hayDisponibles) IO.println(
                                    "No hay alojamientos con disponibilidad en esas fechas."
                            );

                            // Mostramos las viviendas disponibles que admiten a todos los huéspedes
                            if (hayDisponibles) {
                                IO.println("\nHemos encontrado los siguientes alojamientos con disponibilidad:");
                                if (vivienda1Disponible) IO.println(propietario1.getVivienda());
                                if (vivienda2Disponible) IO.println(propietario2.getVivienda());
                            }

                            // Mostramos las viviendas con capacidad suficiente que están ocupadas
                            if (vivienda1Ocupada || vivienda2Ocupada) {
                                IO.println("\nAlojamientos sin disponibilidad en esas fechas:");
                                if (vivienda1Ocupada) IO.println(propietario1.getVivienda());
                                if (vivienda2Ocupada) IO.println(propietario2.getVivienda());
                            }

                            // Mostramos las viviendas que no admiten el número de huéspedes indicado
                            if (vivienda1Pequena || vivienda2Pequena) {
                                IO.println("\nAlojamientos para menos huéspedes de los que buscas:");
                                if (vivienda1Pequena) IO.println(propietario1.getVivienda());
                                if (vivienda2Pequena) IO.println(propietario2.getVivienda());
                            }

                            // Si hay alojamientos disponibles, permitimos realizar una reserva
                            if (hayDisponibles) {
                                IO.println("\nIntroduce el identificador del alojamiento que quieres reservar.");
                                IO.println("Introduce 0 si no quieres realizar ninguna reserva.");
                                int identificadorVivienda = Menus.pedirIdentificadorViviendaReserva();
                                Vivienda viviendaSeleccionada = null;

                                // Buscamos la vivienda seleccionada entre las disponibles
                                if (vivienda1Disponible
                                        && propietario1.getVivienda().getIdentificador() == identificadorVivienda) {
                                    viviendaSeleccionada = propietario1.getVivienda();
                                }

                                if (vivienda2Disponible && viviendaSeleccionada == null
                                        && propietario2.getVivienda().getIdentificador() == identificadorVivienda) {
                                    viviendaSeleccionada = propietario2.getVivienda();
                                }

                                if (identificadorVivienda == 0) IO.println("No se ha realizado ninguna reserva.");
                                if (identificadorVivienda != 0 && viviendaSeleccionada == null) {
                                    IO.println("El identificador no corresponde a un alojamiento disponible.");
                                }

                                // Comprobamos los límites antes de crear la reserva
                                if (viviendaSeleccionada != null) {
                                    boolean puedeReservar = true;

                                    if (usuarioSesion.getNumeroReservas() >= 2) {
                                        IO.println("No puedes realizar más reservas. Has alcanzado el límite de dos.");
                                        puedeReservar = false;
                                    }

                                    if (viviendaSeleccionada.getNumeroReservas() >= 2) {
                                        IO.println("Esta vivienda ya tiene el máximo de dos reservas.");
                                        puedeReservar = false;
                                    }

                                    if (puedeReservar && !viviendaSeleccionada.cabenHuespedes(numeroHuespedes)) {
                                        IO.println("La vivienda no admite el número de huéspedes indicado.");
                                        puedeReservar = false;
                                    }

                                    if (puedeReservar
                                            && !viviendaSeleccionada.estaDisponible(fechaEntrada, fechaSalida)) {
                                        IO.println("La vivienda ya no está disponible para esas fechas.");
                                        puedeReservar = false;
                                    }

                                    if (puedeReservar) {
                                        Reserva nuevaReserva = usuarioSesion.crearReserva(siguienteIdentificadorReserva,
                                                viviendaSeleccionada, fechaEntrada, fechaSalida, numeroHuespedes);

                                        if (nuevaReserva != null) {
                                            IO.println("\nLa reserva se ha realizado correctamente.");
                                            IO.println("La reserva se ha guardado en tu perfil y en la vivienda.");
                                            IO.println(nuevaReserva);
                                            siguienteIdentificadorReserva++;
                                        }

                                        if (nuevaReserva == null) IO.println(
                                                "No se ha podido completar la reserva. No se ha guardado.");
                                    }
                                }
                            }
                        }

                        if (numeroHuespedes <= 0) IO.println("El número de huéspedes debe ser mayor que cero.");
                    }

                    // Opción 2 del usuario: consultar sus reservas
                    if (tipoPerfil == 1 && opcionPerfil == 2) {

                        IO.println("""
                                ╔══════════════════════════════════════════════════╗
                                  📋 MIS RESERVAS
                                ╠══════════════════════════════════════════════════╣
                                  Estas son las reservas asociadas a tu perfil.
                                ╚══════════════════════════════════════════════════╝
                                """);

                        if (usuarioSesion.getNumeroReservas() == 0) IO.println("Todavía no tienes ninguna reserva.");
                        if (usuarioSesion.getNumeroReservas() > 0) IO.println(usuarioSesion.pintaReservas());
                    }

                    // Opción 3 del usuario: modificar o cancelar sus reservas
                    if (tipoPerfil == 1 && opcionPerfil == 3) {

                        if (usuarioSesion.getNumeroReservas() == 0) IO.println(
                                "Todavía no tienes reservas que puedas modificar o cancelar.");

                        if (usuarioSesion.getNumeroReservas() > 0) {
                            int opcionReservas = Menus.menuGestionarReservas();

                            // Modificar una reserva
                            if (opcionReservas == 1) {
                                int identificadorReserva = Menus.pedirIdentificadorReserva();
                                Reserva reservaModificar = usuarioSesion.buscarReserva(identificadorReserva);

                                if (reservaModificar == null) IO.println(
                                        "No tienes ninguna reserva con ese identificador.");

                                if (reservaModificar != null) {
                                    DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                    Vivienda viviendaReserva = reservaModificar.getVivienda();

                                    IO.println("Estos son los datos actuales de tu reserva:");
                                    IO.println(reservaModificar);
                                    IO.println("Introduce los nuevos datos de la reserva:");

                                    LocalDate nuevaFechaEntrada = LocalDate.parse(
                                            Menus.pedirFechaEntrada(), formatoFecha);
                                    LocalDate nuevaFechaSalida = LocalDate.parse(
                                            Menus.pedirFechaSalida(), formatoFecha);
                                    int nuevosHuespedes = Menus.pedirNumeroHuespedes();

                                    boolean fechasCorrectas = nuevaFechaEntrada.isBefore(nuevaFechaSalida);
                                    boolean huespedesCorrectos = nuevosHuespedes > 0;
                                    boolean capacidadCorrecta = viviendaReserva.cabenHuespedes(nuevosHuespedes);
                                    boolean fechasDisponibles = false;

                                    if (!fechasCorrectas) IO.println(
                                            "La fecha de entrada debe ser anterior a la fecha de salida.");
                                    if (fechasCorrectas && !huespedesCorrectos) IO.println(
                                            "El número de huéspedes debe ser mayor que cero.");
                                    if (fechasCorrectas && huespedesCorrectos && !capacidadCorrecta) IO.println(
                                            "La vivienda no admite el número de huéspedes indicado.");

                                    if (fechasCorrectas && huespedesCorrectos && capacidadCorrecta) {
                                        fechasDisponibles = viviendaReserva.estaDisponible(
                                                nuevaFechaEntrada, nuevaFechaSalida, reservaModificar);
                                    }

                                    if (fechasCorrectas && huespedesCorrectos && capacidadCorrecta
                                            && !fechasDisponibles) IO.println(
                                            "La vivienda no está disponible para las nuevas fechas.");

                                    if (fechasCorrectas && huespedesCorrectos && capacidadCorrecta
                                            && fechasDisponibles) {
                                        boolean modificada = reservaModificar.modificarDatos(
                                                nuevaFechaEntrada, nuevaFechaSalida, nuevosHuespedes);

                                        if (modificada) {
                                            IO.println("La reserva se ha modificado correctamente.");
                                            IO.println(reservaModificar);
                                        }

                                        if (!modificada) IO.println(
                                                "No se ha podido completar la modificación de la reserva.");
                                    }
                                }
                            }

                            // Cancelar una reserva
                            if (opcionReservas == 2) {
                                int identificadorReserva = Menus.pedirIdentificadorReserva();
                                Reserva reservaCancelar = usuarioSesion.buscarReserva(identificadorReserva);

                                if (reservaCancelar == null) IO.println(
                                        "No tienes ninguna reserva con ese identificador.");

                                if (reservaCancelar != null) {
                                    boolean cancelada = reservaCancelar.cancelar();

                                    if (cancelada) {
                                        IO.println("La reserva se ha cancelado correctamente.");
                                        IO.println("Se ha eliminado de tu perfil y de la vivienda.");
                                    }

                                    if (!cancelada) IO.println("No se ha podido cancelar la reserva.");
                                }
                            }

                            if (opcionReservas < 1 || opcionReservas > 3) IO.println("Opción no válida.");
                            if (opcionReservas == 3) IO.println("Volviendo al menú de usuario.");
                        }
                    }

                    // Opción 4 del usuario: consultar su perfil
                    if (tipoPerfil == 1 && opcionPerfil == 4) {
                        IO.println(usuarioSesion);
                    }

                    // Opción 5 del usuario: modificar su perfil
                    if (tipoPerfil == 1 && opcionPerfil == 5) {
                        IO.println("MODIFICACIÓN DE PERFIL DE USUARIO");

                        String nuevoNombre = Menus.pedirNombre();
                        String nuevosApellidos = Menus.pedirApellidos();
                        String nuevoCorreo = Menus.pedirCorreoElectronico().trim();
                        String nuevaContrasena = Menus.pedirContrasena();

                        boolean correoDisponible = !administrador.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo)
                                && (usuario1 == null || usuario1 == usuarioSesion
                                || !usuario1.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (usuario2 == null || usuario2 == usuarioSesion
                                || !usuario2.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (propietario1 == null
                                || !propietario1.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (propietario2 == null
                                || !propietario2.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo));

                        if (correoDisponible) {
                            usuarioSesion.modificarDatos(nuevoNombre, nuevosApellidos, nuevoCorreo, nuevaContrasena);
                            nombrePerfil = nuevoNombre;
                            IO.println("Tu perfil se ha modificado correctamente.");
                            IO.println(usuarioSesion);
                        }

                        if (!correoDisponible) IO.println("Ese correo electrónico ya está registrado.");
                    }

                    // Opción 1 del propietario: consultar su vivienda
                    if (tipoPerfil == 2 && opcionPerfil == 1) {

                        if (propietarioSesion.tieneVivienda()) {
                            IO.println("""
                                    ╔══════════════════════════════════════════════════╗
                                      🏠 CONSULTA DE VIVIENDA
                                    ╠══════════════════════════════════════════════════╣
                                      Esta es la vivienda que tienes registrada:
                                    ╚══════════════════════════════════════════════════╝
                                    """);
                            IO.println(propietarioSesion.getVivienda());
                        }

                        if (!propietarioSesion.tieneVivienda()) {
                            IO.println("""
                                    ╔══════════════════════════════════════════════════╗
                                      🏠 CONSULTA DE VIVIENDA
                                    ╠══════════════════════════════════════════════════╣
                                      Todavía no tienes ninguna vivienda registrada.
                                    ╚══════════════════════════════════════════════════╝
                                    """);
                        }
                    }

                    // Opción 2 del propietario: registrar o modificar su vivienda
                    if (tipoPerfil == 2 && opcionPerfil == 2) {
                        boolean teniaVivienda = propietarioSesion.tieneVivienda();

                        // Si todavía no tiene vivienda, registramos la primera
                        if (!teniaVivienda) {
                            IO.println("""
                                    ╔══════════════════════════════════════════════════╗
                                      📝 REGISTRO DE VIVIENDA
                                    ╠══════════════════════════════════════════════════╣
                                      Todavía no tienes ninguna vivienda registrada.
                                      Vamos a registrar tu primera vivienda.

                                      Introduce los datos de tu vivienda:
                                    ╚══════════════════════════════════════════════════╝
                                    """);

                            int identificador = Menus.pedirIdentificadorVivienda();
                            String nombre = Menus.pedirNombreVivienda();
                            String localidad = Menus.pedirLocalidadVivienda();
                            String direccion = Menus.pedirDireccionVivienda();
                            int maximoHuespedes = Menus.pedirMaximoHuespedes();
                            double precioPorNoche = Menus.pedirPrecioPorNoche();

                            Vivienda nuevaVivienda = new Vivienda(identificador, nombre, localidad,
                                    direccion, maximoHuespedes, precioPorNoche);

                            boolean viviendaAsignada = propietarioSesion.asignarVivienda(nuevaVivienda);

                            if (viviendaAsignada) {
                                IO.println("Vivienda registrada correctamente.");
                                IO.println("Estos son los datos de tu vivienda:");
                                IO.println(nuevaVivienda);
                            }

                            if (!viviendaAsignada) IO.println("No se ha podido registrar la vivienda.");
                        }

                        // Si ya tiene vivienda, mostramos los datos y modificamos sus campos
                        if (teniaVivienda) {
                            Vivienda vivienda = propietarioSesion.getVivienda();

                            IO.println("""
                                    ╔══════════════════════════════════════════════════╗
                                      ✏️ MODIFICACIÓN DE VIVIENDA
                                    ╠══════════════════════════════════════════════════╣
                                      Ya tienes una vivienda registrada.
                                      Vas a modificar los datos de esa vivienda.
                                    ╚══════════════════════════════════════════════════╝
                                    """);
                            IO.println("Estos son los datos que tienes actualmente:");
                            IO.println(vivienda);
                            IO.println("Introduce los nuevos datos para actualizar tu vivienda:");

                            int identificador = Menus.pedirIdentificadorVivienda();
                            String nombre = Menus.pedirNombreVivienda();
                            String localidad = Menus.pedirLocalidadVivienda();
                            String direccion = Menus.pedirDireccionVivienda();
                            int maximoHuespedes = Menus.pedirMaximoHuespedes();
                            double precioPorNoche = Menus.pedirPrecioPorNoche();

                            vivienda.modificarDatos(identificador, nombre, localidad, direccion,
                                    maximoHuespedes, precioPorNoche);

                            IO.println("Los datos de tu vivienda se han actualizado correctamente.");
                            IO.println("Estos son los nuevos datos:");
                            IO.println(vivienda);
                        }
                    }

                    // Opción 3 del propietario: consultar las reservas de su vivienda
                    if (tipoPerfil == 2 && opcionPerfil == 3) {

                        IO.println("""
                                ╔══════════════════════════════════════════════════╗
                                  📋 RESERVAS DE MI VIVIENDA
                                ╠══════════════════════════════════════════════════╣
                                  Estas son las reservas realizadas en tu vivienda.
                                ╚══════════════════════════════════════════════════╝
                                """);

                        if (!propietarioSesion.tieneVivienda()) {
                            IO.println("Todavía no tienes ninguna vivienda registrada.");
                        }

                        if (propietarioSesion.tieneVivienda()) {
                            Vivienda vivienda = propietarioSesion.getVivienda();

                            if (vivienda.getNumeroReservas() == 0) {
                                IO.println("Tu vivienda todavía no tiene ninguna reserva.");
                            }
                            if (vivienda.getNumeroReservas() > 0) IO.println(vivienda.pintaReservas());
                        }
                    }

                    // Opción 4 del propietario: establecer un periodo de no disponibilidad
                    if (tipoPerfil == 2 && opcionPerfil == 4) {

                        if (!propietarioSesion.tieneVivienda()) {
                            IO.println("No puedes establecer un periodo porque todavía no tienes una vivienda.");
                        }

                        if (propietarioSesion.tieneVivienda()) {
                            Vivienda vivienda = propietarioSesion.getVivienda();
                            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                            IO.println("""
                                    ╔══════════════════════════════════════════════════╗
                                      📅 PERIODO DE NO DISPONIBILIDAD
                                    ╠══════════════════════════════════════════════════╣
                                      Vas a indicar las fechas en las que tu vivienda
                                      no estará disponible para realizar reservas.
                                    ╚══════════════════════════════════════════════════╝
                                    """);

                            if (vivienda.getInicioNoDisponible() == null) IO.println(
                                    "Tu vivienda no tiene ningún periodo de no disponibilidad."
                            );

                            if (vivienda.getInicioNoDisponible() != null) {
                                IO.println("Actualmente tienes este periodo de no disponibilidad:");
                                IO.println("Desde: " + vivienda.getInicioNoDisponible().format(formatoFecha));
                                IO.println("Hasta: " + vivienda.getFinNoDisponible().format(formatoFecha));
                                IO.println("Al establecer otro periodo, se sustituirá el actual.");
                            }

                            IO.println("Introduce las fechas del nuevo periodo:");
                            LocalDate fechaInicio = LocalDate.parse(
                                    Menus.pedirFechaInicioNoDisponible(), formatoFecha
                            );
                            LocalDate fechaFin = LocalDate.parse(
                                    Menus.pedirFechaFinNoDisponible(), formatoFecha
                            );

                            boolean periodoEstablecido =
                                    vivienda.establecerPeriodoNoDisponible(fechaInicio, fechaFin);

                            if (periodoEstablecido) {
                                IO.println("El periodo de no disponibilidad se ha establecido correctamente.");
                                IO.println("Desde: " + fechaInicio.format(formatoFecha));
                                IO.println("Hasta: " + fechaFin.format(formatoFecha));
                            }

                            if (!periodoEstablecido) {
                                IO.println("No se ha podido establecer el periodo.");
                                IO.println("La fecha de inicio debe ser anterior a la fecha de fin.");
                            }
                        }
                    }

                    // Opción 5 del propietario: consultar su perfil
                    if (tipoPerfil == 2 && opcionPerfil == 5) {
                        IO.println(propietarioSesion);
                    }

                    // Opción 6 del propietario: modificar su perfil
                    if (tipoPerfil == 2 && opcionPerfil == 6) {
                        IO.println("MODIFICACIÓN DE PERFIL DE PROPIETARIO");

                        String nuevoNombre = Menus.pedirNombre();
                        String nuevosApellidos = Menus.pedirApellidos();
                        String nuevoCorreo = Menus.pedirCorreoElectronico().trim();
                        String nuevaContrasena = Menus.pedirContrasena();

                        boolean correoDisponible = !administrador.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo)
                                && (usuario1 == null
                                || !usuario1.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (usuario2 == null
                                || !usuario2.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (propietario1 == null || propietario1 == propietarioSesion
                                || !propietario1.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (propietario2 == null || propietario2 == propietarioSesion
                                || !propietario2.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo));

                        if (correoDisponible) {
                            propietarioSesion.modificarDatos(
                                    nuevoNombre, nuevosApellidos, nuevoCorreo, nuevaContrasena);
                            nombrePerfil = nuevoNombre;
                            IO.println("Tu perfil se ha modificado correctamente.");
                            IO.println(propietarioSesion);
                        }

                        if (!correoDisponible) IO.println("Ese correo electrónico ya está registrado.");
                    }

                    // Opción 1 del administrador: consultar todas las viviendas
                    if (tipoPerfil == 3 && opcionPerfil == 1) {
                        IO.println("TODAS LAS VIVIENDAS EN ALQUILER");
                        boolean hayViviendas = false;

                        if (propietario1 != null && propietario1.tieneVivienda()) {
                            IO.println(propietario1.getVivienda());
                            hayViviendas = true;
                        }

                        if (propietario2 != null && propietario2.tieneVivienda()) {
                            IO.println(propietario2.getVivienda());
                            hayViviendas = true;
                        }

                        if (!hayViviendas) IO.println("Todavía no hay viviendas registradas.");
                    }

                    // Opción 2 del administrador: consultar todos los usuarios y propietarios
                    if (tipoPerfil == 3 && opcionPerfil == 2) {
                        IO.println("TODOS LOS USUARIOS DEL SISTEMA");
                        IO.println(administrador);
                        if (usuario1 != null) IO.println(usuario1);
                        if (usuario2 != null) IO.println(usuario2);
                        if (propietario1 != null) IO.println(propietario1);
                        if (propietario2 != null) IO.println(propietario2);
                    }

                    // Opción 3 del administrador: consultar todas las reservas
                    if (tipoPerfil == 3 && opcionPerfil == 3) {
                        IO.println("TODAS LAS RESERVAS DE LA PLATAFORMA");
                        int numeroReservas = 0;

                        if (propietario1 != null && propietario1.tieneVivienda()) {
                            Vivienda vivienda = propietario1.getVivienda();
                            if (vivienda.getNumeroReservas() > 0) IO.println(vivienda.pintaReservas());
                            numeroReservas += vivienda.getNumeroReservas();
                        }

                        if (propietario2 != null && propietario2.tieneVivienda()) {
                            Vivienda vivienda = propietario2.getVivienda();
                            if (vivienda.getNumeroReservas() > 0) IO.println(vivienda.pintaReservas());
                            numeroReservas += vivienda.getNumeroReservas();
                        }

                        if (numeroReservas == 0) IO.println("Todavía no hay reservas registradas.");
                    }

                    // Opción 4 del administrador: cancelar cualquier reserva
                    if (tipoPerfil == 3 && opcionPerfil == 4) {
                        IO.println("CANCELACIÓN DE RESERVA");
                        int identificadorReserva = Menus.pedirIdentificadorReserva();
                        Reserva reservaCancelar = null;

                        if (propietario1 != null && propietario1.tieneVivienda()) {
                            reservaCancelar = propietario1.getVivienda().buscarReserva(identificadorReserva);
                        }

                        if (reservaCancelar == null && propietario2 != null && propietario2.tieneVivienda()) {
                            reservaCancelar = propietario2.getVivienda().buscarReserva(identificadorReserva);
                        }

                        if (reservaCancelar == null) IO.println("No existe ninguna reserva con ese identificador.");

                        if (reservaCancelar != null) {
                            boolean cancelada = reservaCancelar.cancelar();

                            if (cancelada) {
                                IO.println("La reserva se ha cancelado correctamente.");
                                IO.println("Se ha eliminado del usuario y de la vivienda.");
                            }

                            if (!cancelada) IO.println("No se ha podido completar la cancelación.");
                        }
                    }

                    // Opción 5 del administrador: consultar su perfil
                    if (tipoPerfil == 3 && opcionPerfil == 5) {
                        IO.println(administrador);
                    }

                    // Opción 6 del administrador: modificar su perfil
                    if (tipoPerfil == 3 && opcionPerfil == 6) {
                        IO.println("MODIFICACIÓN DE PERFIL DE ADMINISTRADOR");

                        String nuevoNombre = Menus.pedirNombre();
                        String nuevosApellidos = Menus.pedirApellidos();
                        String nuevoCorreo = Menus.pedirCorreoElectronico().trim();
                        String nuevaContrasena = Menus.pedirContrasena();

                        boolean correoDisponible = (usuario1 == null
                                || !usuario1.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (usuario2 == null
                                || !usuario2.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (propietario1 == null
                                || !propietario1.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo))
                                && (propietario2 == null
                                || !propietario2.getCorreoElectronico().equalsIgnoreCase(nuevoCorreo));

                        if (correoDisponible) {
                            administrador.modificarDatos(nuevoNombre, nuevosApellidos,
                                    nuevoCorreo, nuevaContrasena);
                            nombrePerfil = nuevoNombre;
                            IO.println("Tu perfil se ha modificado correctamente.");
                            IO.println(administrador);
                        }

                        if (!correoDisponible) IO.println("Ese correo electrónico ya está registrado.");
                    }

                    // Comprobamos que la opción del perfil sea correcta
                    if (opcionPerfil < 1 || opcionPerfil > opcionCerrarSesion) IO.println("Opción no válida");

                    if (opcionPerfil != opcionCerrarSesion) {
                        Utils.pulsaParaContinuar();
                        Utils.limpiaPantalla();
                    }

                } while (opcionPerfil != opcionCerrarSesion);

                IO.println("Sesión cerrada correctamente.");
                Utils.pulsaParaContinuar();
            }

            // Avisamos si las credenciales son incorrectas
            if (!inicioCorrecto) {
                IO.println("Correo electrónico o contraseña incorrectos");
                Utils.pulsaParaContinuar();
            }
        }

        // Registrar una cuenta
        if (opcion == 2) {
            int tipoCuenta = Menus.menuTipoCuenta();
            boolean hayEspacio = false;

            // Comprobamos si queda espacio para el tipo de cuenta elegido
            if (tipoCuenta == 1 && (usuario1 == null || usuario2 == null)) hayEspacio = true;

            if (tipoCuenta == 2 && (propietario1 == null || propietario2 == null)) hayEspacio = true;

            if (tipoCuenta != 1 && tipoCuenta != 2) IO.println("Tipo de cuenta no válido");

            if ((tipoCuenta == 1 || tipoCuenta == 2) && !hayEspacio) {
                IO.println(tipoCuenta == 1
                        ? "No se pueden registrar más usuarios"
                        : "No se pueden registrar más propietarios");
            }

            if (hayEspacio) {

                // Pedimos los datos de la nueva cuenta
                String nombre = Menus.pedirNombre();
                String apellidos = Menus.pedirApellidos();
                String correoElectronico = Menus.pedirCorreoElectronico().trim();
                String contrasena = Menus.pedirContrasena();

                // Comprobamos que el correo no esté registrado en ningún perfil
                boolean correoDisponible =
                        !administrador.getCorreoElectronico().equalsIgnoreCase(correoElectronico)
                                && (usuario1 == null
                                || !usuario1.getCorreoElectronico().equalsIgnoreCase(correoElectronico))
                                && (usuario2 == null
                                || !usuario2.getCorreoElectronico().equalsIgnoreCase(correoElectronico))
                                && (propietario1 == null
                                || !propietario1.getCorreoElectronico().equalsIgnoreCase(correoElectronico))
                                && (propietario2 == null
                                || !propietario2.getCorreoElectronico().equalsIgnoreCase(correoElectronico));

                // Creamos y guardamos el usuario si el correo está disponible
                if (correoDisponible && tipoCuenta == 1) {
                    Usuario nuevoUsuario = new Usuario(nombre, apellidos, correoElectronico, contrasena);

                    if (usuario1 == null) usuario1 = nuevoUsuario;
                    if (usuario1 != nuevoUsuario && usuario2 == null) usuario2 = nuevoUsuario;

                    IO.println("Usuario registrado correctamente");
                    IO.println(nuevoUsuario);
                }

                // Creamos y guardamos el propietario si el correo está disponible
                if (correoDisponible && tipoCuenta == 2) {
                    Propietario nuevoPropietario = new Propietario(nombre, apellidos, correoElectronico, contrasena);

                    if (propietario1 == null) propietario1 = nuevoPropietario;
                    if (propietario1 != nuevoPropietario && propietario2 == null) propietario2 = nuevoPropietario;

                    IO.println("Propietario registrado correctamente");
                    IO.println(nuevoPropietario);
                }

                if (!correoDisponible) IO.println("Ese correo electrónico ya está registrado");
            }
            Utils.pulsaParaContinuar();
        }

        // Salir del programa
        if (opcion == 3) IO.println("Saliendo de la plataforma...");

        // Comprobamos si la opción del menú principal es correcta
        if (opcion < 1 || opcion > 3) {
            IO.println("Opción no válida");
            Utils.pulsaParaContinuar();
        }

    } while (opcion != 3);
}
