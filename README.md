ºº# 🏠 Plataforma de Alojamientos 🏠

Práctica realizada para el módulo de Programación por David Castillo De Haro y Alberto Viveros (1º DAM).

# Índice

* INTRODUCCIÓN

* REQUISITOS MÍNIMOS

* DESCARGA Y EJECUCIÓN

* MANUAL DE USUARIO

  * MENÚ PRINCIPAL

  * REGISTRO E INICIO DE SESIÓN

  * PERFIL DE USUARIO

    * BÚSQUEDA DE ALOJAMIENTOS

    * VER MIS RESERVAS

    * MODIFICAR O CANCELAR RESERVAS

    * VER Y MODIFICAR MI PERFIL

  * PERFIL DE PROPIETARIO

    * VER Y EDITAR MI VIVIENDA

    * VER LAS RESERVAS DE MI VIVIENDA

    * ESTABLECER UN PERIODO DE NO DISPONIBILIDAD

    * VER Y MODIFICAR MI PERFIL

  * PERFIL DE ADMINISTRADOR

    * VER TODAS LAS VIVIENDAS

    * VER TODOS LOS USUARIOS

    * VER TODAS LAS RESERVAS

    * CANCELAR UNA RESERVA

    * VER Y MODIFICAR MI PERFIL

* EXPLICACIÓN TÉCNICA DEL CÓDIGO

* COLABORADORES

## INTRODUCCIÓN 📖

En este proyecto presentamos una **plataforma de alquiler vacacional**, desarrollada en Java. La aplicación de consola permite a los usuarios buscar alojamientos por localidad, fechas y número de huéspedes, consultar su disponibilidad y realizar reservas.

El programa cuenta con tres tipos de perfil:

* **Usuario:** puede buscar alojamientos, realizar reservas, consultar sus reservas, modificarlas, cancelarlas y gestionar sus datos personales.
* **Propietario:** puede registrar y gestionar una vivienda, consultar las reservas que recibe y establecer periodos de no disponibilidad.
* **Administrador:** puede consultar todas las viviendas, los perfiles registrados y las reservas de la plataforma, además de cancelar cualquier reserva.

La aplicación trabaja con datos almacenados en memoria. Para adaptarse a los contenidos vistos en clase, se han establecido límites de dos usuarios, dos propietarios y dos reservas por usuario y por vivienda. Cada propietario puede registrar una única vivienda.

## REQUISITOS MÍNIMOS 💻

Para poder utilizar el programa es necesario tener instalado el siguiente entorno:

* **Java Development Kit (JDK 25).**

> [!WARNING]
> El programa utiliza el formato simplificado de `main` y la clase `IO`, por lo que necesita Java 25 para ejecutarse correctamente.

Para comprobar la versión de Java instalada, realice los siguientes pasos:

1. Abra la consola del Símbolo del sistema (`cmd`) o PowerShell.

2. Escriba el siguiente comando:

```powershell
java -version
```

## DESCARGA Y EJECUCIÓN 💾

1. Abra la pestaña **"Code"** del repositorio de GitHub y descargue el proyecto comprimido mediante **"Download ZIP"**.

2. Descomprima el archivo en su equipo.

3. Entre en la carpeta `EJECUTABLE` y compruebe que se encuentran los archivos `PO_UD3.jar` y `Ejecutar_Plataforma.bat`.

4. Para iniciar el programa en Windows, haga doble clic sobre `Ejecutar_Plataforma.bat`. Se abrirá una consola y se ejecutará la plataforma de alojamientos.

> [!NOTE]
> También es posible ejecutar el programa manualmente desde una terminal situada en la carpeta `EJECUTABLE`, utilizando el siguiente comando:

```powershell
java -jar PO_UD3.jar
```

## MANUAL DE USUARIO 👨‍🏫

### MENÚ PRINCIPAL

Al iniciar el programa se mostrará el menú principal con tres opciones:

```text
╔══════════════════════════════════════════════════╗
  🏠 PLATAFORMA DE ALOJAMIENTOS
╠══════════════════════════════════════════════════╣
  1. Iniciar sesión
  2. Registrar una cuenta
  3. Salir
╚══════════════════════════════════════════════════╝
Selecciona una opción:
```

* **[1] Iniciar sesión:** solicita el correo electrónico y la contraseña. Si las credenciales son correctas, muestra el menú correspondiente al perfil.
* **[2] Registrar una cuenta:** permite crear una cuenta de Usuario o Propietario.
* **[3] Salir:** finaliza la ejecución de la aplicación.

### REGISTRO E INICIO DE SESIÓN

Al seleccionar la opción **[2]**, se muestra un menú para elegir el tipo de cuenta:

```text
╔══════════════════════════════════════════════════╗
  📝 REGISTRO DE CUENTA
╠══════════════════════════════════════════════════╣
  1. Usuario
  2. Propietario
╚══════════════════════════════════════════════════╝
Selecciona el tipo de cuenta:
```

A continuación, el programa solicita nombre, apellidos, correo electrónico y contraseña.

El correo electrónico debe ser diferente al de cualquier otro perfil registrado. La comparación no distingue entre mayúsculas y minúsculas.

Los límites de registro son:

* Máximo de **2 usuarios**.
* Máximo de **2 propietarios**.
* Cada propietario puede registrar **1 vivienda** como máximo.

Si se alcanza alguno de estos límites, el programa informa de que no se pueden registrar más cuentas o viviendas.

El administrador se crea automáticamente al iniciar el programa. Sus credenciales iniciales son:

* **Nombre:** Antonio Toranzo
* **Correo electrónico:** `admin@prueba.com`
* **Contraseña:** `1234`

Para iniciar sesión, seleccione **[1] Iniciar sesión** e introduzca el correo electrónico y la contraseña de la cuenta.

### PERFIL DE USUARIO 👤

Al iniciar sesión como Usuario se muestra el siguiente menú:

```text
╔══════════════════════════════════════════════════╗
  👤 MENÚ DE USUARIO
╠══════════════════════════════════════════════════╣
  1. Búsqueda de alojamientos
  2. Ver mis reservas
  3. Modificar mis reservas
  4. Ver mi perfil
  5. Modificar mi perfil
  6. Cerrar sesión
╚══════════════════════════════════════════════════╝
```

#### [1] BÚSQUEDA DE ALOJAMIENTOS

Al seleccionar esta opción, el programa solicita los datos necesarios para realizar la búsqueda:

* Localidad en la que se desea buscar.
* Fecha de entrada, con formato `dd/MM/yyyy`.
* Fecha de salida, con formato `dd/MM/yyyy`.
* Número de huéspedes.

Los alojamientos encontrados se organizan en tres apartados:

* **Hemos encontrado los siguientes alojamientos con disponibilidad:** muestra las viviendas que admiten el número de huéspedes indicado y están libres durante las fechas solicitadas.
* **Alojamientos sin disponibilidad en esas fechas:** muestra las viviendas que admiten a todos los huéspedes, pero tienen una reserva o un periodo de no disponibilidad que coincide con las fechas solicitadas.
* **Alojamientos para menos huéspedes de los que buscas:** muestra las viviendas que no tienen capacidad suficiente para el número de huéspedes indicado.

Cada vivienda aparece en un único apartado. Los apartados vacíos no se muestran. Si no existen alojamientos en la localidad indicada, el programa lo comunica.

Cuando hay alojamientos disponibles, se solicita el identificador de la vivienda que se desea reservar. Si no se quiere realizar ninguna reserva, se puede introducir `0`.

Antes de crear la reserva, el programa comprueba que:

* La vivienda seleccionada pertenece a los alojamientos disponibles de la búsqueda.
* El usuario no haya alcanzado el límite de dos reservas.
* La vivienda no tenga ya dos reservas.
* La vivienda admita el número de huéspedes solicitado.
* La vivienda siga disponible para las fechas indicadas.

Si todas las comprobaciones son correctas, se crea la reserva y se muestra su información.

#### [2] VER MIS RESERVAS

Muestra las reservas asociadas al usuario que ha iniciado sesión.

Para cada reserva se muestran el identificador, los datos del usuario y de la vivienda, las fechas de entrada y salida, el número de noches, los huéspedes, el precio por noche y el precio total.

Si el usuario todavía no tiene reservas, el programa muestra un mensaje informativo.

#### [3] MODIFICAR MIS RESERVAS

Al seleccionar esta opción, se abre un submenú:

```text
╔══════════════════════════════════════════════════╗
  📋 GESTIÓN DE RESERVAS
╠══════════════════════════════════════════════════╣
  1. Modificar una reserva
  2. Cancelar una reserva
  3. Volver
╚══════════════════════════════════════════════════╝
Selecciona una opción:
```

* **[1] Modificar una reserva:** solicita el identificador de la reserva y muestra sus datos actuales. Después pide las nuevas fechas de entrada y salida y el número de huéspedes.

  El programa comprueba que la fecha de entrada sea anterior a la fecha de salida, que el número de huéspedes sea válido, que la vivienda tenga capacidad y que las nuevas fechas estén disponibles. Si se cumplen las condiciones, modifica la reserva y actualiza las noches y el precio total.

* **[2] Cancelar una reserva:** solicita el identificador de la reserva. Si existe, se cancela y se elimina tanto del perfil del usuario como de la vivienda.

* **[3] Volver:** regresa al menú de usuario.

#### [4] VER MI PERFIL

Muestra los datos personales del usuario y el número de reservas que tiene asociadas.

#### [5] MODIFICAR MI PERFIL

Permite cambiar el nombre, los apellidos, el correo electrónico y la contraseña.

El nuevo correo electrónico debe estar disponible y no coincidir con el de otro perfil registrado. Si está disponible, los datos se actualizan y se muestra el perfil modificado.

#### [6] CERRAR SESIÓN

Cierra la sesión del usuario y vuelve al menú principal.

### PERFIL DE PROPIETARIO 🏡

Al iniciar sesión como Propietario se muestra el siguiente menú:

```text
╔══════════════════════════════════════════════════╗
  🏡 MENÚ DE PROPIETARIO
╠══════════════════════════════════════════════════╣
  1. Ver mis viviendas en alquiler
  2. Editar mis viviendas
  3. Ver las reservas de mis viviendas
  4. Establecer un periodo de no disponibilidad
  5. Ver mi perfil
  6. Modificar mi perfil
  7. Cerrar sesión
╚══════════════════════════════════════════════════╝
```

#### [1] VER MIS VIVIENDAS EN ALQUILER

Muestra los datos de la vivienda registrada por el propietario: identificador, nombre, localidad, dirección, número máximo de huéspedes, precio por noche, número de reservas y periodo de no disponibilidad.

Si el propietario todavía no tiene ninguna vivienda, el programa lo indica.

#### [2] EDITAR MIS VIVIENDAS

Cada propietario puede tener una única vivienda.

* Si todavía no tiene ninguna vivienda registrada, el programa solicita los datos para registrar la primera: identificador, nombre, localidad, dirección, número máximo de huéspedes y precio por noche.
* Si ya tiene una vivienda, muestra sus datos actuales y solicita los nuevos datos para actualizarla.

Después de registrar o modificar la vivienda, el programa muestra los datos actualizados.

#### [3] VER LAS RESERVAS DE MIS VIVIENDAS

Muestra las reservas realizadas en la vivienda del propietario.

Si todavía no tiene una vivienda registrada o no ha recibido reservas, el programa muestra el mensaje correspondiente.

#### [4] ESTABLECER UN PERIODO DE NO DISPONIBILIDAD

Permite indicar las fechas durante las que la vivienda no estará disponible para realizar reservas.

Las fechas se solicitan con el formato `dd/MM/yyyy`. La fecha de inicio debe ser anterior a la fecha de fin.

Si ya existe un periodo de no disponibilidad, el programa muestra las fechas actuales e informa de que el nuevo periodo sustituirá al anterior.

Cuando se establece correctamente, el periodo aparece también al consultar los datos de la vivienda y se tiene en cuenta durante las búsquedas.

#### [5] VER MI PERFIL

Muestra los datos personales del propietario y el nombre de su vivienda, si tiene una registrada.

#### [6] MODIFICAR MI PERFIL

Permite modificar el nombre, los apellidos, el correo electrónico y la contraseña. El nuevo correo electrónico debe estar disponible.

#### [7] CERRAR SESIÓN

Cierra la sesión del propietario y vuelve al menú principal.

### PERFIL DE ADMINISTRADOR 👑

El administrador dispone del siguiente menú:

```text
╔══════════════════════════════════════════════════╗
  👑 MENÚ DE ADMINISTRADOR
╠══════════════════════════════════════════════════╣
  1. Ver todas las viviendas en alquiler
  2. Ver todos los usuarios del sistema
  3. Ver todas las reservas de viviendas
  4. Cancelar una reserva
  5. Ver mi perfil
  6. Modificar mi perfil
  7. Cerrar sesión
╚══════════════════════════════════════════════════╝
```

#### [1] VER TODAS LAS VIVIENDAS EN ALQUILER

Muestra todas las viviendas registradas por los propietarios, con sus datos y el número de reservas.

Si todavía no hay viviendas registradas, el programa lo indica.

#### [2] VER TODOS LOS USUARIOS DEL SISTEMA

Muestra la información de todos los perfiles existentes: administrador, usuarios y propietarios registrados.

#### [3] VER TODAS LAS RESERVAS DE VIVIENDAS

Muestra las reservas que existen en las viviendas registradas.

Si todavía no hay reservas, el programa muestra un mensaje informativo.

#### [4] CANCELAR UNA RESERVA

Permite al administrador cancelar cualquier reserva de la plataforma.

El programa solicita el identificador de la reserva, la busca entre las viviendas registradas y, si existe, la cancela. La reserva se elimina tanto del usuario que la realizó como de la vivienda correspondiente.

#### [5] VER MI PERFIL

Muestra los datos personales del administrador.

#### [6] MODIFICAR MI PERFIL

Permite modificar el nombre, los apellidos, el correo electrónico y la contraseña del administrador. El nuevo correo no puede estar registrado por otro perfil.

#### [7] CERRAR SESIÓN

Cierra la sesión del administrador y vuelve al menú principal.

## EXPLICACIÓN TÉCNICA DEL CÓDIGO ⚙️

Para desarrollar la lógica interna del programa se han utilizado las clases y los contenidos trabajados en el módulo de Programación:

1. **Organización mediante clases:** el programa está dividido en las clases `Usuario`, `Propietario`, `Administrador`, `Vivienda` y `Reserva`. La clase `Menus` contiene los menús y las peticiones de datos, mientras que `Main` coordina las operaciones y muestra los mensajes al usuario.

2. **Almacenamiento sin arrays ni listas:** los perfiles se guardan mediante referencias individuales (`usuario1`, `usuario2`, `propietario1` y `propietario2`). Cada propietario tiene una única referencia a su vivienda y tanto los usuarios como las viviendas disponen de dos espacios para guardar reservas.

3. **Gestión de fechas:** se utiliza `LocalDate` para las fechas de entrada, salida y no disponibilidad. `DateTimeFormatter` permite leer y mostrar las fechas con el formato `dd/MM/yyyy`, mientras que `ChronoUnit.DAYS.between()` calcula el número de noches de cada reserva.

4. **Comprobación de disponibilidad:** la clase `Vivienda` dispone de métodos que comprueban si caben los huéspedes y si las fechas solicitadas están disponibles. Para ello tiene en cuenta las reservas existentes y el periodo de no disponibilidad establecido por el propietario.

5. **Referencias compartidas en las reservas:** cada reserva se crea como un único objeto y se guarda la misma referencia en el usuario y en la vivienda. De esta forma, ambos perfiles consultan el mismo objeto. Al cancelar una reserva, se elimina de los dos lugares para mantener los datos sincronizados.

6. **Modificación de reservas:** antes de cambiar una reserva, se comprueba la capacidad de la vivienda y la disponibilidad de las nuevas fechas. La reserva que se está modificando se ignora en esa comprobación para no considerarla ocupada por sí misma. Si la modificación se acepta, se recalculan las noches y el precio total.

7. **Duración de los datos:** los perfiles, viviendas y reservas se almacenan en memoria mediante las referencias del programa. Los datos se mantienen mientras la aplicación está abierta, pero se pierden al cerrar y volver a iniciar el programa.

## COLABORADORES 🤝

* David Castillo De Haro / Enlace GitHub: https://github.com/DavidCastillo3008

* Alberto Viveros / Enlace GitHub: https://github.com/AlbertoViveros
