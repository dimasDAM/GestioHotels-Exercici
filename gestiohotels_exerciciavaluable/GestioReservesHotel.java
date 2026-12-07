package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {

    // Constants del sistema
    static final double IVA = 1.21;
    // - Capacitat inicial:
    static final int ESTANDAR = 30;
    static final int SUITE = 20;
    static final int DELUXE = 10;

    // TODO: estructures de dades (HashMap, ArrayList...) per a

    // Iniciamos todas las variables GLOBALES(static) para que se acceda desde
    // todos los metodos.

    static Scanner sc = new Scanner(System.in);
    static HashMap<String, Float> preusHabitacions = new HashMap<>();// tipusHabitacio - Preus
    static HashMap<String, Float> preusServeis = new HashMap<>();// tipusServeis - Preus
    static HashMap<String, Integer> disponibilitatHabitacions = new HashMap<>();// tipusHabitacio - Disponibles
    static HashMap<Integer, ArrayList<String>> datosReserva = new HashMap<>();// Codi - tipus habitacio- Serveis

    // - Inicialitzar disponibilitat per tipus d'habitació
    static void inicialitzarDisponibilitat() {
        disponibilitatHabitacions.put("Estandar", ESTANDAR);
        disponibilitatHabitacions.put("Suite", SUITE);
        disponibilitatHabitacions.put("Deluxe", DELUXE);
    }

    // - Reserves (clau = codi de reserva de 3 dígits)

    public static void main(String[] args) {
        // TODO: implementa el menú i la resta de funcionalitats

        // INICIAMOS VARIABLES

        inicialitzarPreus(); // Llamada a funcion donde iniciamos los precios
        inicialitzarDisponibilitat();// LLamada a funcion para iniciar disponibilidad
        int opcio;

        /// Bucle menú
        do {
            opcio = mostrarMenu();// Llamada al menu principal para recuperar respuesta desde el metodo y usarla
                                  // en main.
            gestionarOpcio(opcio); // Llamada al switch de opciones con el valor esperado.

        } while (opcio != 6);

    }

    static void inicialitzarPreus() {

        // - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€

        preusHabitacions.put("Estandar", 50f);
        preusHabitacions.put("Suite", 100f);
        preusHabitacions.put("Deluxe", 150f);

        // - Preus afegirServeis();Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€

        preusServeis.put("Esmorzar", 10f);
        preusServeis.put("Gimnas", 15f);
        preusServeis.put("Spa", 20f);
        preusServeis.put("Piscina", 25f);

        //
    }

    // Menú de 6 opcions fins que l'usuari triï 6 (Sortir)
    static int mostrarMenu() {

        System.out.println("\n==== Gestió de Reserves d'Hotel ====\n");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consutar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir\n");
        System.out.print("Selecciona una opció:    ");
        int respostaMenu = sc.nextInt();
        sc.nextLine();
        return respostaMenu;
    }

    static void gestionarOpcio(int opcio) {

        switch (opcio) {
            case 1:
                reservarHabitacio();
                break;
            case 2:
                alliberarHabitacio();
                break;
            case 3:
                consultarDisponibilitat();
                break;
            case 4:
                obtindreReserva();
                break;
            case 5:
                obtindreReservaPerTipus();
                break;
            case 6:
                System.out.println("Sortint del programa... Adeu!");
                break;
            default:
                // Todo lo que sean entradas erroneas aqui
                break;
        }
    }

    static void reservarHabitacio() {
        ArrayList<String> tipusReserva = new ArrayList<>();// Creamos la lista de la reserva
        int opcioHabitacio;

        System.out.println("\nTipus d'habitació disponibles:\n");
        /// Creamos los argumentos de la estructura del formato de salida:
        /// Alineamos a la izquierda y reservamos 15 caracteres
        /// Alineamos a derecha 2 caracteres reservados para un entero
        /// Alineamos a derecha 6 carateres reservados y formateamos dos decimales para
        /// un float
        /// Le pasamos las variables.
        System.out.printf("%-15s (%2d disponibles a %6.2f € per nit)%n",
                "1 = Estandar", disponibilitatHabitacions.get("Estandar"), preusHabitacions.get("Estandar"));
        System.out.printf("%-15s (%2d disponibles a %6.2f € per nit)%n",
                "2 = Suite", disponibilitatHabitacions.get("Suite"), preusHabitacions.get("Suite"));
        System.out.printf("%-15s (%2d disponibles a %6.2f € per nit)%n",
                "3 = Deluxe", disponibilitatHabitacions.get("Deluxe"), preusHabitacions.get("Deluxe"));
        System.out.println("0 = Sortir\n");
        System.out.print("Introdueix elecció:   ");
        opcioHabitacio = sc.nextInt();
        sc.nextLine();

        switch (opcioHabitacio) {
            // Consulto la disponibilida. Si hay:
            // -Le resto 1 habitacion a la disponibilidad.
            // -Le sumo el precio al total de la reserva
            // -Llamo al menu de Sevicios
            // -Calculo el precio con IVA
            // -Creo codi de reserva y genero codigo
            // -Mostre resum de la reserva
            case 0:
                break;

            case 1:
                if (disponibilitatHabitacions.get("Estandar") > 0) {
                    disponibilitatHabitacions.put(("Estandar"), disponibilitatHabitacions.get("Estandar") - 1);
                    tipusReserva.add("Estandar");
                    afegirServeis(tipusReserva);
                    int codiGenerat = generarCodiReserva(tipusReserva);
                    System.out.printf("%-20s %-3d%n", "Codi de reserva:", codiGenerat);
                    System.out.printf("%-20s %s%n", "Habitacion tipus: ", "Estandar\n");
                    System.out.println("Amb el seguents serveis: ");
                    for (int i = 1; i < tipusReserva.size(); i++) { // a partir de 1 son los servicios
                        System.out.println(tipusReserva.get(i));
                    }
                    System.out.printf("%n%-20s %.2f%n", "Preu total ", calcularPreuTotal(tipusReserva));
                    break;
                }
                System.out.println("No queden habitacions disponibles\n");
                break;

            case 2:
                if (disponibilitatHabitacions.get("Suite") > 0) {
                    disponibilitatHabitacions.put("Suite", disponibilitatHabitacions.get("Suite") - 1);
                    tipusReserva.add("Suite");
                    afegirServeis(tipusReserva);
                    int codiGenerat = generarCodiReserva(tipusReserva);
                    System.out.printf("%-20s %-3d%n", "Codi de reserva:", codiGenerat);
                    System.out.printf("%-20s %s%n", "Habitacion tipus:", "Suite\n");

                    if (tipusReserva.size() > 1) {
                        System.out.println("Amb el seguents serveis: ");
                        for (int i = 1; i < tipusReserva.size(); i++) {
                            System.out.println(tipusReserva.get(i));
                        }
                    }

                    System.out.printf("%n%-20s %.2f%n", "Preu total ", calcularPreuTotal(tipusReserva));
                    break;
                }
                System.out.println("No queden habitacions disponibles\n");
                break;

            case 3:
                if (disponibilitatHabitacions.get("Deluxe") > 0) {
                    disponibilitatHabitacions.put("Deluxe", disponibilitatHabitacions.get("Deluxe") - 1);
                    tipusReserva.add("Deluxe");
                    afegirServeis(tipusReserva);
                    int codiGenerat = generarCodiReserva(tipusReserva);
                    System.out.printf("%-20s %-3d%n", "Codi de reserva:", codiGenerat);
                    System.out.printf("%-20s %s%n", "Habitacion tipus:", "Deluxe\n");
                    System.out.println("Amb el seguents serveis: ");
                    for (int i = 1; i < tipusReserva.size(); i++) {
                        System.out.println(tipusReserva.get(i));
                    }
                    System.out.printf("%n%-20s %.2f%n", "Preu total ", calcularPreuTotal(tipusReserva));
                    break;
                }
                System.out.println("No queden habitacions disponibles\n");
                break;
        }
    }

    static void afegirServeis(ArrayList<String> tipusReserva) {// Le añadiremos a la lista de la reserva los servicios

        int eleccioServei;
        do {
            System.out.println("\n1: Esmorzar +10€");
            System.out.println("2: Gimnas   +15€");
            System.out.println("3: Spa      +20€");
            System.out.println("4: Piscina  +25€");
            System.out.println("0: Sortir\n");
            System.out.print("Introdueix elecció:  ");
            eleccioServei = sc.nextInt();
            sc.nextLine();

            switch (eleccioServei) {
                case 0:
                    System.out.println("Reserva creada");

                    break;
                case 1:
                    if (tipusReserva.contains("Esmorzar")) {
                        System.out.println("\nServei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Esmorzar");
                    break;
                case 2:
                    if (tipusReserva.contains("Gimnas")) {
                        System.out.println("\nServei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Gimnas");
                    break;
                case 3:
                    if (tipusReserva.contains("Spa")) {
                        System.out.println("\nServei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Spa");
                    break;
                case 4:
                    if (tipusReserva.contains("Piscina")) {
                        System.out.println("\nServei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Piscina");
                    break;
            }
        } while (eleccioServei != 0);

    }

    static int generarCodiReserva(ArrayList<String> tipusReserva) {
        // Pasamos la lista con tipus y servicios para añadir codigo.
        // Creamos un codigo, buscamos en la lista de reserva
        // Si existe volvemos a generar otro codigo y lo añado a reserva hasta que no
        // coincida.
        int codi;
        do {
            codi = (int) (Math.random() * 900) + 100;// Sumem per cumplir 100-999

        } while (datosReserva.containsKey(codi));
        datosReserva.put(codi, tipusReserva); // Metemos toda la informacion al Hashmap relacionando todos los datos.
        return codi; //
    }

    static void consultarDisponibilitat() {
        // Opció 3 — Consultar disponibilitat
        // Mostra per a cada tipus quantes habitacions hi ha lliures i quantes ocupades
        // (per exemple: Estàndard: 29
        // lliures, 1 ocupades ).
        // 0= Sortir

        // Calculamos ocupadas
        int ocupadesEstandar = ESTANDAR - disponibilitatHabitacions.get("Estandar");
        int ocupadesSuite = SUITE - disponibilitatHabitacions.get("Suite");
        int ocupadesDeluxe = DELUXE - disponibilitatHabitacions.get("Deluxe");
        // Comprobamos que haya disponibilidad >0 y si la hay mostramos mensaje con
        // cantidad
        // Preguntamos si quiere fer reserva para saltar directamente al menu de
        // reservas.
        // Si no la hay, mostramos mensaje de NO disponibilidad

        if (disponibilitatHabitacions.get("Estandar") > 0) {
            System.out.println(
                    "Estandar: " + disponibilitatHabitacions.get("Estandar") + " lliures, " + ocupadesEstandar
                            + " ocupades");
        } else
            System.out.println("- No existen habitacions disponibles del tipus Estandar");

        if (disponibilitatHabitacions.get("Suite") > 0) {
            System.out.println(
                    "Suite: " + disponibilitatHabitacions.get("Suite") + " lliures, " + ocupadesSuite + " ocupades");
        } else
            System.out.println("- No existen habitacions disponibles del tipus  Suite");

        if (disponibilitatHabitacions.get("Deluxe") > 0) {
            System.out.println(
                    "Deluxe: " + disponibilitatHabitacions.get("Deluxe") + " lliures, " + ocupadesDeluxe
                            + " ocupades");
        } else

            System.out.println("- No existen habitacions disponibles del tipus Deluxe");
    }

    static void alliberarHabitacio() {
        // Demana el codi de reserva. Si existeix, elimina la reserva, torna a sumar 1 a
        // la disponibilitat del seu tipus i
        // mostra alliberada . Si no existeix: Codi de reserva no trobat.
        // 0 = Sortir.

        int nomReserva;
        System.out.print("Introduixca nombre de reserva (0 per sortir): ");
        nomReserva = sc.nextInt();
        sc.nextLine();

        if (nomReserva == 0) {
            return;
        }

        if ((datosReserva.containsKey(nomReserva))) {
            // Accedemos a la info y la almacenos localmente
            // Accedemos al tipus de habitacion
            /// Sumamos 1 a la disponibilidad del tipus de habitacion
            /// Eliminamos la reserva
            ArrayList<String> infoReserva = datosReserva.get(nomReserva);
            String tipusHabitacio = infoReserva.get(0);
            disponibilitatHabitacions.put(tipusHabitacio, disponibilitatHabitacions.get(tipusHabitacio) + 1);
            datosReserva.remove(nomReserva);
            System.out.println("Reserva " + nomReserva + " eliminada");
            System.out.println("Habitació " + tipusHabitacio + " alliberada");
        } else {
            System.out.println("Codi de reserva no trobat.");
        }
    }

    static void obtindreReserva() {
        // Opció 4 — Consultar dades d'una reserva
        // Demana el codi i mostra el codi, el tipus d'habitació, el preu total i la
        // llista de serveis. Si no existeix: Codi de
        // reserva no trobat.
        // 0 = Sortir

        int nomReserva;
        System.out.print("Introduixca nombre de reserva (0 per sortir): ");
        nomReserva = sc.nextInt();
        sc.nextLine();

        if (nomReserva == 0) {
            return;
        }
        if ((datosReserva.containsKey(nomReserva))) {
            ArrayList<String> infoReserva = datosReserva.get(nomReserva);
            String tipusHabitacio = infoReserva.get(0);

            // Texto de salida formateado
            System.out.printf("%-26s %d%n", "Codi de reserva:  ", nomReserva);
            System.out.printf("%-26s %s%n", "Tipus d'habitacio:  ", tipusHabitacio);
            System.out.println("Amb el seguents serveis: ");
            for (int i = 1; i < infoReserva.size(); i++) {
                System.out.printf("    - %s%n", infoReserva.get(i));
            }
            System.out.printf("%-26s %.2f€%n", "Preu total:", calcularPreuTotal(infoReserva));
        } else {
            System.out.println("Codi de reserva no trobat.");
        }
    }

    static void obtindreReservaPerTipus() {
        // Opció 5 — Consultar reserves per tipus
        // Demana el tipus ( 1 / 2 / 3 ) i llista totes les reserves d'aquest tipus amb
        // els seus detalls (codi, preu i serveis).
        // 0 = Sortir
        System.out.println("===== Consulta Reserves =====\n");
        System.out.println("1 = Estandar");
        System.out.println("2 = Suite");
        System.out.println("3 = Deluxe");
        System.out.println("0 = Sortir\n");
        System.out.println("Introduixca seleccio: ");
        int respostaMenu = sc.nextInt();
        sc.nextLine();
        String tipusBuscat = "";

        // tipusHabitacio es String, traducimos seleccion(int) a palabras a buscar.
        switch (respostaMenu) {
            case 0:
                return;
            case 1:
                tipusBuscat = "Estandar";
                break;
            case 2:
                tipusBuscat = "Suite";
                break;
            case 3:
                tipusBuscat = "Deluxe";
                break;

        }
        // Por cada Entero que voy a llamar "codi", de los que encuentres en las
        // claves(codigo 3 cifras) del hashmap
        // almacena en otro Array los datos de ese codigo para luego acceder a ellos.
        for (Integer codi : datosReserva.keySet()) {
            ArrayList<String> infoReserva = datosReserva.get(codi);
            // Si te coincide el tipoBuscado con la posicion 0 de Array(Tipos habitacion)
            // Muestra toda la informacion que tenemos (codigo, tipo E itera buscando
            // servicios)
            if (tipusBuscat.equals(infoReserva.get(0))) {
                System.out.printf("%-20s %d%n", "Codi de reserva: ", codi);
                System.out.printf("%-20s %s%n", "Tipus habitacio: ", infoReserva.get(0));
                System.out.println("Servicis: ");
                for (int i = 1; i < infoReserva.size(); i++) {
                    System.out.printf("    - %s%n", infoReserva.get(i));
                }
                System.out.printf("%-20s %.2f€%n", "Preu total: ", calcularPreuTotal(infoReserva));
                System.out.println("\n----------------------------------\n");
            }
        }
    }

    static double calcularPreuTotal(ArrayList<String> tipusReserva) {
        double totalPreu = 0;
        totalPreu += preusHabitacions.get(tipusReserva.get(0)); // Sumem l'habitació
        for (int i = 1; i < tipusReserva.size(); i++) {
            totalPreu += preusServeis.get(tipusReserva.get(i));// Busquem els serveis i els sumem
        }
        return totalPreu * IVA; // Retornem el preu total amb IVA inclos.
    }
}
