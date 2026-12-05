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
    static final int IVA = 21;

    // TODO: estructures de dades (HashMap, ArrayList...) per a

    // Iniciamos todas las variables GLOBALES(static) para que se acceda desdes
    // todos los metodos.

    static Scanner sc = new Scanner(System.in);
    static HashMap<String, Integer> preusHabitacions = new HashMap<>();
    static HashMap<String, Integer> preusServeis = new HashMap<>();
    static float preuTotal = 0;

    // - Capacitat inicial:
    static int estandar = 30;
    static int suite = 20;
    static int deluxe = 10;

    // - Disponibilitat per tipus d'habitació
    // - Reserves (clau = codi de reserva de 3 dígits)

    public static void main(String[] args) {
        // TODO: bucle amb el menú de 6 opcions fins que l'usuari triï 6 (Sortir)
        // TODO: implementa el menú i la resta de funcionalitats

        // INICIAMOS VARIABLES

        inicialitzarPreus(); // Llamada a funcion donde iniciamos los precios
        int opcio;

        do {

            opcio = mostrarMenu();// Llamada al menu principal para recuperar respuesta desde el metodo y usarla
                                  // en main.

            gestionarOpcio(opcio); // Llamada al switch de opciones con el valor esperado.

            System.out.println(preuTotal);

        } while (opcio != 6);

    }

    public static void inicialitzarPreus() {

        // - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€

        preusHabitacions.put("Estandar", 50);
        preusHabitacions.put("Suite", 100);
        preusHabitacions.put("Deluxe", 150);

        // - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€

        preusServeis.put("Esmorzar", 10);
        preusServeis.put("Gimnas", 15);
        preusServeis.put("Spa", 20);
        preusServeis.put("Piscina", 25);
    }

    public static int mostrarMenu() {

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

    public static void gestionarOpcio(int opcio) {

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
    public static void reservarHabitacio() {
        int opcioHabitacio;
        preuTotal = 0;

        System.out.println("1 = Estandar + 50€");
        System.out.println("2 = Suite    + 100€");
        System.out.println("3 = Deluxe   + 150€");
        System.out.println("0 = Sortir");
        System.out.print("Introdueix elecció:   ");
        opcioHabitacio = sc.nextInt();
        sc.nextLine();

        switch (opcioHabitacio) {
            case 0:
                break;
            case 1:
                if (estandar > 0) {
                    estandar--;
                    preuTotal += preusHabitacions.get("Estandar");
                    serveis();
                    break;
                }
                System.out.println("Habitació no disponible.");
                break;
            case 2:
                if (suite > 0) {
                    suite--;
                    preuTotal += preusHabitacions.get("Suite");
                    serveis();
                    break;
                }
                System.out.println("Habitació no disponible.");
                break;
            case 3:
                if (deluxe > 0) {
                    deluxe--;
                    preuTotal += preusHabitacions.get("Deluxe");
                    serveis();
                    break;
                }
                System.out.println("Habitació no disponible.");
                break;

        }
        // do {
        // System.out.println("1 = Estandar + 50€");
        // System.out.println("2 = Suite + 100€");
        // System.out.println("3 = Deluxe + 150€");
        // System.out.println("0 = Sortir");
        // System.out.print("Introdueix elecció: ");
        // opcioHabitacio = sc.nextInt();
        // sc.nextLine();

        // switch (opcioHabitacio) {
        // case 0:alliberarHabitacio(),
        // consultarDisponibilitat(),
        // obtindreReserva(),
        // obtindreReservaPerTipus(),
        // calcularPreuTotal(),
        // generarCodiReserva()
        // break;
        // case 1:
        // preuTotal += preusHabitacions.get("Estandar");
        // serveis();
        // break;
        // case 2:
        // preuTotal += preusHabitacions.get("Suite");
        // serveis();
        // break;
        // case 3:
        // preuTotal += preusHabitacions.get("Deluxe");
        // serveis();
        // break;
        // }
        // } while (opcioHabitacio != 0);
    }

    public static void serveis() {
        ArrayList<Integer> llistaServeis = new ArrayList<>();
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
                    if (llistaServeis.contains(eleccioServei)) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    llistaServeis.add(eleccioServei);
                    preuTotal += preusServeis.get("Esmorzar");
                    break;
                case 2:
                    if (llistaServeis.contains(eleccioServei)) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    llistaServeis.add(eleccioServei);
                    preuTotal += preusServeis.get("Gimnas");
                    break;
                case 3:
                    if (llistaServeis.contains(eleccioServei)) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    llistaServeis.add(eleccioServei);
                    preuTotal += preusServeis.get("Spa");
                    break;
                case 4:
                    if (llistaServeis.contains(eleccioServei)) {
                        System.out.println("Servei duplicat, torni a triar");
                        break;
                    }
                    preuTotal += preusServeis.get("Piscina");
                    llistaServeis.add(eleccioServei);
                    break;
            }
        } while (!afegirServei.equalsIgnoreCase("n"));
    }

    // TODO: implementa, com a mínim, aquestes funcions:

    // alliberarHabitacio(),
    // consultarDisponibilitat(),
    // obtindreReserva(),
    // obtindreReservaPerTipus(),
    // calcularPreuTotal(),
    // generarCodiReserva()
}
