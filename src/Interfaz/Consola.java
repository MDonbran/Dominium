package Interfaz;

import Dominium.Juego;
import java.util.Scanner;

public class Consola {
    private Juego juego;
    private Scanner scanner;
    private boolean escogido = false;
    private boolean inscrito = false;
    private boolean iniciado = false;

    public Consola(Juego juego) {
        this.juego = juego;
        this.scanner = new Scanner(System.in);
    }

    public void ejecutar() {
        String comando;
        boolean salir = false;

        while (!salir) {
            System.out.print("> ");
            comando = scanner.nextLine().trim().toLowerCase();

            switch (comando) {
                case "salir":
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                case "refrescar":
                    if(validarOrdenComandos()) {
                        refrescarMapa();
                    }
                    break;
                case "generar":
                    if(validarOrdenComandos()) {
                        generarPersonaje();
                    }
                    break;
                case "formar":
                    if(validarOrdenComandos()) {
                        formarGrupo();
                    }
                    break;
                case "disolver":
                    if(validarOrdenComandos()) {
                        disolverGrupo();
                    }
                    break;    
                case "desligar":
                    if(validarOrdenComandos()) {
                        desligarPersonaje();
                    }
                    break;
                case "levantar":
                    if(validarOrdenComandos()) {
                        levantarConstruccion();
                    }
                    break;
                case "reparar":
                    if(validarOrdenComandos()) {
                        repararConstruccion();
                    }
                    break;
                case "mover":
                    if(validarOrdenComandos()) {
                        moverPersonaje();
                    }
                    break;
                case "atacar":
                    if(validarOrdenComandos()) {
                        atacarCelda();
                    }
                    break;
                case "recolectar":
                    if(validarOrdenComandos()) {
                        recolectarRecursos();
                    }
                    break;
                case "cambiar":
                    if(validarOrdenComandos()) {
                        cambiarTurno();
                    }
                    break;
                case "inscribir":
                    if (escogido && !inscrito) {
                        inscribirJugador();
                    } else if (!escogido) {
                        System.out.println("Primero debes escoger el tablero.");
                    } else {
                        System.out.println("Ya se han inscrito los jugadores.");
                    }
                    break;
                case "iniciar":
                    if (escogido && inscrito && !iniciado) {
                        iniciarPartida();
                    } else if (!escogido) {
                        System.out.println("Primero debes escoger el tablero.");
                    } else if (!inscrito) {
                        System.out.println("Debes inscribir los jugadores primero.");
                    } else {
                        System.out.println("El juego ya ha iniciado.");
                    }
                    break;
                case "describir":
                    if(validarOrdenComandos()) {
                        describirElementos();
                    }
                    break;
                case "escoger":
                    if (!escogido) {
                        escogerTablero();
                    } else {
                        System.out.println("Ya se ha escogido el tablero.");
                    }
                    break;               
                case "listar":
                    if(validarOrdenComandos()) {
                        listarElementos();
                    }
                    break;
                default:
                    System.out.println("Comando no reconocido.");
            }
        }
    }

    private boolean validarOrdenComandos() {
        if (!escogido) {
            System.out.println("Debes escoger el tablero primero.");
            return false;
        }
        if (!inscrito) {
            System.out.println("Debes inscribir los jugadores primero.");
            return false;
        }
        if (!iniciado) {
            System.out.println("Debes iniciar la partida primero.");
            return false;
        }
        return true;
    }

    private void refrescarMapa() {
        System.out.println("Refrescando mapa...");
        juego.refrescarMapa();
    }

    private void moverPersonaje() {
        System.out.println("Ingresa el nombre del personaje: ");
        String personaje = scanner.nextLine().trim();
        System.out.println("Ingresa la dirección (norte, sur, este, oeste): ");
        String direccion = scanner.nextLine().trim();

        juego.moverPersonaje(personaje, direccion);
    }

    private void generarPersonaje() {
        System.out.println("Ingresa el nombre del personaje: ");
        String construccion = scanner.nextLine().trim();
        juego.generarPersonaje(construccion);
    }

    private void formarGrupo() {
        System.out.println("Formando grupo...");
        juego.formarGrupo();
    }

    private void disolverGrupo() {
        System.out.println("Disolviendo grupo...");
        juego.disolverGrupo();
    }

    private void desligarPersonaje() {
        System.out.println("Ingresa el nombre del personaje: ");
        String personaje = scanner.nextLine().trim();
        juego.desligarPersonaje(personaje);
    }
    private void levantarConstruccion() {
        System.out.println("Ingresa el nombre del personaje: ");
        String personaje = scanner.nextLine().trim();
        System.out.println("Ingresa la dirección (norte, sur, este, oeste): ");
        String direccion = scanner.nextLine().trim();

        juego.levantarConstruccion(personaje, direccion);
    }

    private void repararConstruccion() {
        System.out.println("Ingresa el nombre de la construcción: ");
        String personaje = scanner.nextLine().trim();
        System.out.println("Ingresa el nombre del personaje: ");
        String direccion = scanner.nextLine().trim();

        juego.repararConstruccion(personaje, direccion);
    }

    private void atacarCelda() {
        System.out.println("Ingresa el nombre del personaje: ");
        String personaje = scanner.nextLine().trim();
        System.out.println("Ingresa la dirección (norte, sur, este, oeste): ");
        String direccion = scanner.nextLine().trim();

        juego.atacarCelda(personaje, direccion);
    }

    private void recolectarRecursos() {
        System.out.println("Ingresa el nombre del personaje: ");
        String personaje = scanner.nextLine().trim();
        System.out.println("Ingresa la dirección (norte, sur, este, oeste): ");
        String direccion = scanner.nextLine().trim();

        juego.recolectarRecursos(personaje, direccion);
    }

    private void cambiarTurno() {
        System.out.println("Cambiando turno...");
        juego.cambiarTurno();
    }

    private void inscribirJugador() {
        System.out.println("Ingresa los nombres de los imperios, uno por línea. Escribe 'fin' para terminar.");

        while (true) {
            String imperio = scanner.nextLine().trim();
            if ("fin".equalsIgnoreCase(imperio)) {
                break;
            }
            if (!imperio.isEmpty()) {
                juego.inscribirJugador(imperio);
            }
        }
        inscrito = true;
    }

    private void iniciarPartida() {
        System.out.println("Iniciando juego...");
        juego.iniciarPartida();
        iniciado = true;
    }

    private void escogerTablero() {
        System.out.println("Escoge el tablero (por defecto, pseudoaleatorio, con información anterior): ");
        
        while (true) {
            String tablero = scanner.nextLine().trim();
            if ("por defecto".equalsIgnoreCase(tablero) || "pseudoaleatorio".equalsIgnoreCase(tablero) || "con información anterior".equalsIgnoreCase(tablero)) {
                juego.escogerMapa(tablero);
                escogido = true;
                break;
            } else {
                System.out.println("Tablero no reconocido. Intenta de nuevo.");
            }
        }
    }

    private void describirElementos() {
        System.out.println("Describiendo elementos...");
        juego.describirElementos();
    }

    private void listarElementos() {
        System.out.println("Listando elementos...");
        juego.listarElementos();
    }
}
