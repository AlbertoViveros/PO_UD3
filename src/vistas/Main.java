import menus.Menus;
import modelos.Usuario;
import modelos.Propietario;
import modelos.Administrador;
import modelos.Vivienda;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

void main() {

    // Declaración de perfiles registrados
    Usuario usuario1 = null;
    Usuario usuario2 = null;

    Propietario propietario1 = null;
    Propietario propietario2 = null;

    Administrador administrador = new Administrador("Marta", "García", "admin@plataforma.com", "1234");

    int opcion;

    // Menú principal
    do {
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
                tipoPerfil = 1;
                nombrePerfil = usuario1.getNombre();
                inicioCorrecto = true;
                IO.println("Bienvenido " + nombrePerfil
                        + ", busca un alojamiento para tus próximas vacaciones");
            }

            // Comprobamos si las credenciales pertenecen al segundo usuario
            if (!inicioCorrecto && usuario2 != null
                    && usuario2.comprobarCredenciales(correoElectronico, contrasena)) {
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
                    boolean opcionGestionada = false;

                    if (tipoPerfil == 1) opcionPerfil = Menus.menuUsuario(nombrePerfil);
                    if (tipoPerfil == 2) opcionPerfil = Menus.menuPropietario(nombrePerfil);
                    if (tipoPerfil == 3) opcionPerfil = Menus.menuAdministrador(nombrePerfil);

                    // Opción 1 del usuario: buscar alojamientos
                    if (tipoPerfil == 1 && opcionPerfil == 1) {
                        opcionGestionada = true;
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
                        }

                        if (numeroHuespedes <= 0) IO.println("El número de huéspedes debe ser mayor que cero.");
                    }

                    // Opción 1 del propietario: consultar su vivienda
                    if (tipoPerfil == 2 && opcionPerfil == 1) {
                        opcionGestionada = true;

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
                        opcionGestionada = true;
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

                            vivienda.setIdentificador(identificador);
                            vivienda.setNombre(nombre);
                            vivienda.setLocalidad(localidad);
                            vivienda.setDireccion(direccion);
                            vivienda.setMaximoHuespedes(maximoHuespedes);
                            vivienda.setPrecioPorNoche(precioPorNoche);

                            IO.println("Los datos de tu vivienda se han actualizado correctamente.");
                            IO.println("Estos son los nuevos datos:");
                            IO.println(vivienda);
                        }
                    }

                    // Opción 4 del propietario: establecer un periodo de no disponibilidad
                    if (tipoPerfil == 2 && opcionPerfil == 4) {
                        opcionGestionada = true;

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

                    // Las demás opciones se implementarán en los siguientes pasos
                    if (opcionPerfil >= 1 && opcionPerfil < opcionCerrarSesion && !opcionGestionada) {
                        IO.println("Esta opción se implementará en el siguiente paso.");
                    }

                    // Comprobamos que la opción del perfil sea correcta
                    if (opcionPerfil < 1 || opcionPerfil > opcionCerrarSesion) IO.println("Opción no válida");

                } while (opcionPerfil != opcionCerrarSesion);

                IO.println("Sesión cerrada correctamente.");
            }

            // Avisamos si las credenciales son incorrectas
            if (!inicioCorrecto) IO.println("Correo electrónico o contraseña incorrectos");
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
        }

        // Salir del programa
        if (opcion == 3) IO.println("Saliendo de la plataforma...");

        // Comprobamos si la opción del menú principal es correcta
        if (opcion < 1 || opcion > 3) IO.println("Opción no válida");

    } while (opcion != 3);
}
