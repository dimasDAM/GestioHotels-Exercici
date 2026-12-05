package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Scanner;
import java.nio.channels.Pipe.SourceChannel;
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
    static HashMap<String, Float> preusHabitacions = new HashMap<>();
    static HashMap<String, Float> preusServeis = new HashMap<>();
    static HashMap<String, Integer> disponibilitatHabitacions = new HashMap<>();
    static HashMap<Integer, ArrayList<String>> datosReserva = new HashMap<>();// Codi -
    static float preuTotal = 0;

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
            System.out.println(preuTotal);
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

        System.out.println("==== Gestió de Reserves d'Hotel ====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consutar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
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
                // alliberarHabitacio();
                break;
            case 3:
                // consultarDisponibilitat();
                break;
            case 4:
                // obtindreReserva();
                break;
            case 5:
                // obtindreReservaPerTipus();
                break;
            case 6:
                System.out.println("Sortint del programa... Adeu!");
                break;
            default:
                // Todo lo que sean entradas erroneas aqui
                break;
        }

    }

    // reservarHabitacio(),
    static void reservarHabitacio() {
        ArrayList<String> tipusReserva = new ArrayList<>();// Creamos la lista de la reserva
        int opcioHabitacio;
        preuTotal = 0;

        System.out.println("Tipus d'habitació disponibles:");
        System.out.println("1- Estandar (" + preusHabitacions.get("Estandar") + "€" + " per nit");
        System.out.println("2 = Suite    + 100€");
        System.out.println("3 = Deluxe   + 150€");
        System.out.println("0 = Sortir");
        System.out.print("Introdueix elecció:   ");
        opcioHabitacio = sc.nextInt();
        sc.nextLine();

        switch (opcioHabitacio) {
            // Consulto la disponibilida. Si hay:
            // -Le resto 1 habitacion a la disponibilidad.
            // -Le sumo el precio al total de la reserva
            // -Llamo al menu de Sevicios
            // -Creo codi de reserva
            case 0:
                break;
            case 1:
                if (disponibilitatHabitacions.get("Estandar") > 0) {
                    disponibilitatHabitacions.put(("Estandar"), disponibilitatHabitacions.get("Estandar") - 1);
                    preuTotal += preusHabitacions.get("Estandar");
                    tipusReserva.add("Estandar");
                    afegirServeis(tipusReserva);
                    int codiGenerat = generarCodiReserva(tipusReserva);
                    System.out.println("Reserva feta amb codi: " + codiGenerat);
                    System.out.println("Habitacion tipus:  Estandar");
                    System.out.println("Amb el seguents serveis: ");
                    for (int i = 1; i < tipusReserva.size(); i++) {
                        System.out.println(tipusReserva.get(i));
                    }
                    break;
                }
                System.out.println("Habitació no disponible.");
                break;
            case 2:
                if (disponibilitatHabitacions.get("Suite") > 0) {
                    disponibilitatHabitacions.put("Suite", disponibilitatHabitacions.get("Suite") - 1);
                    preuTotal += preusHabitacions.get("Suite");
                    tipusReserva.add("Suite");
                    afegirServeis(tipusReserva);
                    int codiGenerat = generarCodiReserva(tipusReserva);
                    break;
                }
                System.out.println("Habitació no disponible.");
                break;
            case 3:
                if (disponibilitatHabitacions.get("Deluxe") > 0) {
                    disponibilitatHabitacions.put("Deluxe", disponibilitatHabitacions.get("Deluxe") - 1);
                    preuTotal += preusHabitacions.get("Deluxe");
                    tipusReserva.add("Deluxe");
                    afegirServeis(tipusReserva);
                    int codiGenerat = generarCodiReserva(tipusReserva);
                    break;
                }
                System.out.println("Habitació no disponible.");
                break;
        }
    }

    static void afegirServeis(ArrayList<String> tipusReserva) {// Le añadiremos al lista de la reserva los servicios
        // ArrayList<Integer> tipusReserva = new ArrayList<>();
        String afegirServei = "";

        do {
            System.out.print("Vol afegir un servei? (s/n)");
            afegirServei = sc.nextLine();

            if (afegirServei.equalsIgnoreCase("n")) {
                break;
            }
            System.out.println("1: Esmorzar +10€");
            System.out.println("2: Gimnas   +15€");
            System.out.println("3: Spa      +20€");
            System.out.println("4: Piscina  +25€");
            System.out.println("0: Sortir");
            System.out.print("Introdueix elecció:   ");
            int eleccioServei = sc.nextInt();
            sc.nextLine();

            switch (eleccioServei) {
                case 0:
                    break;
                case 1:
                    if (tipusReserva.contains("Esmorzar")) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Esmorzar");
                    preuTotal += preusServeis.get("Esmorzar");
                    break;
                case 2:
                    if (tipusReserva.contains("Gimnas")) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Gimnas");
                    preuTotal += preusServeis.get("Gimnas");
                    break;
                case 3:
                    if (tipusReserva.contains("Spa")) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Spa");
                    preuTotal += preusServeis.get("Spa");
                    break;
                case 4:
                    if (tipusReserva.contains("Piscina")) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    tipusReserva.add("Piscina");
                    preuTotal += preusServeis.get("Piscina");
                    break;
            }
        } while (!afegirServei.equalsIgnoreCase("n"));
    }

    // generarCodiReserva()
    static int generarCodiReserva(ArrayList<String> tipusReserva) {// le pasamos la lista con tipo y servicios para
                                                                   // añadir codigo
        // Creo un codigo, lo busco en la lista de reserva
        // Si existe vuelvo a genera otro codigo y lo añado a reserva.
        int codi;
        do {
            codi = (int) (Math.random() * 900) + 100;// Sumem per

        } while (datosReserva.containsKey(codi));
        datosReserva.put(codi, tipusReserva); // Le metemos toda la informacion al Hashmap relacionando todos los datos.
        return codi;
    }

    // TODO: implementa, com a mínim, aquestes funcions:
    // alliberarHabitacio(),
    // consultarDisponibilitat(),
    // obtindreReserva(),
    // obtindreReservaPerTipus(),
    // calcularPreuTotal(),

}
