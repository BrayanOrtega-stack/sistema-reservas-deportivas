import java.util.Scanner; // Importa Scanner para leer datos desde teclado

public class AlquilerCampos { // Clase principal del programa

    public static void main(String[] args) { // Método principal donde inicia el programa
        Scanner teclado = new Scanner(System.in); // Crea objeto para leer datos

        String[] centrosdeportivos = { // Arreglo con nombres de centros deportivos
            "Centro Deportivo Norte", //nombre centro deportivo 1
            "Parque La Estrella", //nombre centro deportivo 2
            "Club San Miguel", //nombre centro deportivo 3
            "Complejo Villa Verde", //nombre centro deportivo 4
            "Polideportivo Las Palmas" //nombre centro deportivo5
        };//cierro arrays con los centros

        String[] campos = { // Arreglo con todas las canchas concatenadas de todos los centros
            "Fútbol 5", "Microfútbol", "Fútbol 5", "Tenis", "Tenis", //campos que tiene el centro 1
            "Tenis", "Basketball", "Microfútbol", "Voleibol Sala", //campos que tiene el centro 2
            "Fútbol 7", "Tenis", "Futbol 11", "Futsal", //campos que tiene el centro 3
            "Tenis", "Basketball", "Fútbol 7", "voleibol Playa", "Futsal", //campos que tiene el centro 4
            "Microfútbol", "Futbol 11", "Fútbol 5", "Voleibol Sala", "Basketball" //campos que tiene el centro 5
        }; //cierro arrays con los campos 

        int[] canchasPorCentro = {5, 4, 4, 5, 5}; // Número de campos/canchas por cada centro deportivo

        boolean[] ocupados = { // Estado de ocupación de todas las canchas concatenadas
        //libre = false / ocupado = true
            false, true, false, true, false,  //campos libres ordenados del centro 1
            true, false, false, true, //campos libres ordenados del centro 2
            false, true, false, true, //campos libres ordenados del centro 3
            false, true, false, false, false, //campos libres ordenados del centro 4
            true, false, false, true, false //campos libres ordenados del centro 5
        };//cierro arrays boolean con los estados de ocupacion de los campos

        System.out.println("=== Bienvenid@ al sistema de reservas de canchas ===");  
        // Mensaje de bienvenida

        System.out.println("Para continuar deberá registrarse");  
        // Indica que hay que registrarse para seguir

        System.out.println("----------------------------------");  
        // Línea separadora visual

        System.out.print("Por favor, ingrese un nombre de usuario: ");  
        // Pido al usuario que ingrese un nombre

        String usuario = teclado.next();  
        // Guardo el nombre de usuario ingresado

        System.out.print("Por favor, ingrese una contraseña: ");  
        // Pido al usuario que ingrese una contraseña

        String contrasena = teclado.next();  
        // Guardo la contraseña ingresada

        System.out.println("¡Usuario registrado exitosamente!");  
        // Confirmo que el registro fue exitoso

        String userIngresado, passIngresada;  
        // Variables para el login

        System.out.println("----------------------------------");  
        // Línea separadora

        System.out.print("Ingrese su usuario: ");  
        // Pido al usuario que ingrese su nombre para iniciar sesión

        userIngresado = teclado.next();  
        // Guardo el nombre ingresado en login

        System.out.print("Ingrese su contraseña: ");  
        // Pido contraseña para iniciar sesión

        passIngresada = teclado.next();  
        // Guardo la contraseña ingresada en login

        if (userIngresado.equals(usuario) && passIngresada.equals(contrasena)) {  
        // Verifico que usuario y contraseña coincidan
        //Si la contraseña coincide se inicia el programa 
        //Si no coincide el usuario debera usar el programa de nuevo

            System.out.println("----------------------------------");  
            // Línea separadora

            System.out.println("Bienvenid@ " + usuario + " al sistema de reservas.");  
            // Mensaje de bienvenida personalizado

            boolean seguir = true;  
            // Controlo si el usuario quiere seguir usando el sistema

            while (seguir) {  
            // Ciclo repetitivo y principal para hacer reservas repetidas

                System.out.println("Seleccione un centro deportivo para reservar un campo: ");  
                // le pido a el usuario elegir un centro deportivo

                for (int i = 0; i < centrosdeportivos.length; i++) {  
                // Ciclo repetitivo for que recorre todos los centros disponibles y los muestra

                    System.out.println((i + 1) + ". " + centrosdeportivos[i]);  
                    // Muestra cada centro con número para que el usuario elegir
                }//cierro ciclo for 

                System.out.println("6. Salir");  
                // Opción para salir del sistema

                int opcionLoc = teclado.nextInt();  
                // Leo la opción elegida por el usuario

                if (opcionLoc == 6) {  
                // ciclo condicional por si el usuario eligió salir

                    System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");  
                    // Mensaje de despedida

                    break;  
                    // Sale del ciclo y termina programa
                    
                }//cierro condicional if

                if (opcionLoc < 1 || opcionLoc > 5) {  
                // Valido que la opción esté dentro de rango

                    System.out.println("Opción inválida. Intente nuevamente.");  
                    // le muestro un mensaje de error

                    continue;  
                    // Reinicio ciclo para elegir centro otra vez
                }//cierro condicional if

                // Calculo la posición inicial en arreglos para el centro seleccionado
                int acumulado = 0;  
                // Inicializa contador para sumar canchas anteriores

                for (int k = 0; k < opcionLoc - 1; k++) {  
                // Recorro los centros anteriores al elegido

                    acumulado += canchasPorCentro[k];  
                    // Sumo canchas de centros previos para hallar índice base
                }//cierro ciclo for

                int indexLoc = opcionLoc - 1;  
                // Índice del centro elegido (0 basado)

                System.out.println("Canchas disponibles en " + centrosdeportivos[indexLoc] + ":");  
                // Muestro un título con el nombre del centro

                for (int i = acumulado; i < acumulado + canchasPorCentro[indexLoc]; i++) {  
                // Recorre las canchas del centro seleccionado

                    String estado;                      // Declaro variable estado para guardar texto
                      if (ocupados[i]) {                  // Si la cancha está ocupada (true)
                        estado = "Ocupada";             // Asigno texto "Ocupada"
                      } else {                           // Si no está ocupada (false)
                        estado = "Libre";               // Asigno texto "Libre"
                        }

                     System.out.println((i - acumulado + 1) + ". " + campos[i] + " - " + estado);  
                      // Muestro número relativo de cancha, nombre y su estado (ocupada o libre)

                    
                }//cierro ciclo for 

                System.out.print("Seleccione la cancha que desea reservar: ");  
                // Pide seleccionar cancha

                int opcionCampo = teclado.nextInt();  
                // Guardo la opción de cancha

                if (opcionCampo < 1 || opcionCampo > canchasPorCentro[indexLoc]) {  
                // Valido si la opción de cancha dentro del rango del centro

                    System.out.println("Opción inválida. Regresando al menú principal.");  
                    // Mensaje de error

                    continue;  
                    // Regresa al menú de selección centro
                }//cierro condicional if

                int indexCampo = acumulado + opcionCampo - 1;  
                // Índice absoluto de la cancha en los arrays

                if (ocupados[indexCampo]) {  
                // Verifico si la cancha está ocupada

                    System.out.println("Lo sentimos, esa cancha está ocupada. Intente con otra.");  
                    // Mensaje de cancha ocupada

                    continue;  
                    // Regreso a selección de centro
                }//cierro condicional if

                System.out.print("Ingrese la fecha actual (dd-mm): ");  
                // Pide al usuario la fecha actual

                String fechaActual = teclado.next();  
                // Guardo fecha actual

                System.out.print("Ingrese la fecha de la reserva (dd-mm): ");  
                // Pide fecha para la reserva

                String fechaReserva = teclado.next();  
                // Guardo fecha de reserva

                System.out.print("Ingrese hora de inicio (6-20): ");  
                // Pido la hora de inicio de la reserva

                int horaInicio = teclado.nextInt();  
                // Guardo hora de inicio

                if (horaInicio < 6 || horaInicio > 20) {  
                // Valido que hora sea válida

                    System.out.println("Hora inválida. Regresando al menú.");  
                    // Mensaje de error

                    continue;  
                    // Regreso a menú principal
                    
                } //cierro condicional if 
                
                System.out.println("----------------------------------");  
                // Pide duración de la reserva en horas
                System.out.println("Reservación");  
                // Reservación
                
                System.out.println("==Recuerde que no puede superar las 3 horas de reserva==");  
                // aviso sobre la cantidad de horas a reservar 
                
                System.out.print("Ingrese cantidad de horas para reservar: ");  
                // Pide duración de la reserva en horas
                
                int horas = teclado.nextInt();  
                // Guarda cantidad de horas
                
                if (horas <= 0 || horas>3 || horaInicio + horas > 23) {  
                // Valido la duración válida y que no se pase del día

                    System.out.println("Cantidad de horas inválida o supera el día. Regresando al menú.");  
                    // Mensaje error
                    
                     System.out.println("----------------------------------");  
                        // separador

                    continue;  
                    // Regreso al menú principal
                } //cierro condicional if

                System.out.println("IMPORTANTE: Las reservas deben realizarse con al menos 24 horas de anticipación.");  
                // Mensaje de aviso sobre anticipación

                System.out.print("¿Confirma que su fecha cumple con ese requisito? (1=Sí / 2=No): ");  
                // Pide confirmación al usuario

                int confirmacion = teclado.nextInt();  
                // Guardo respuesta de confirmación

                switch (confirmacion) {  
                // Evalúa la respuesta

                    case 1:  
                    // Si confirma que cumple requisito

                        System.out.println("------ TICKET DE RESERVA -------");  
                        // Encabezado/titulo ticket

                        System.out.println("Centro: " + centrosdeportivos[indexLoc]);  
                        // Muestro centro reservado

                        System.out.println("Cancha: " + campos[indexCampo]);  
                        // Muestro cancha reservada
                        
                        System.out.println("Fecha de la reservación: " + fechaActual);  
                        // Muestro fecha reserva

                        System.out.println("Fecha de uso: " + fechaReserva);  
                        // Muestro fecha reserva

                        System.out.println("Hora de inicio: " + horaInicio);  
                        // Muestro hora inicio

                        System.out.println("Duración: " + horas + " horas");  
                        // Muestro duración
                        
                        System.out.println("----------------------------------");  
                        // Mensaje separador
                        
                        System.out.println("¡Gracias por reservar!");  
                        // Mensaje de agradecimiento

                        ocupados[indexCampo] = true;  
                        // Marca la cancha como ocupada

                        break;

                    case 2:  
                    // Si no confirma la anticipación requerida

                        System.out.println("No puede reservar con menos de 24 horas de anticipación.");  
                        // Mensaje de restricción

                        break;

                    default:  
                    // Si ingresa opción inválida

                        System.out.println("Opción inválida. Regresando al menú.");  
                        // Mensaje error

                        break;
                } //cierro estructura switch // linea 258

                System.out.print("¿Desea realizar otra reserva? (1=Sí / 2=No):");  
                // Pregunta si quiere reservar otra vez

                int respsino = teclado.nextInt();  
                // Guarda respuesta

                if (respsino != 1) {  
                // Si no quiere continuar

                    seguir = false;  
                    // Cambia flag para salir del ciclo
                    
                    System.out.println("¡Gracias por usar nuestro sistema!");  
                        // Mensaje de despedida
                }//cierro condicional if
            }//cierro ciclo while // linea 24
            
        } else {
            System.out.println("Usuario o contraseña incorrectos.");  
            // Mensaje de error login
        }//cierro else

    } //ciero ciclo main //linea 5
} //fin de mi clase // linea 3
