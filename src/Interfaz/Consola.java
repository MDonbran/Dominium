package Interfaz;

import Dominium.Juego;
import java.util.Scanner;

public class Consola {
    private Juego juego;
    private Scanner scanner;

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
                    refrescarMapa();
                    break;
                case "generar":
                    generarPersonaje();
                    break;
                case "formar":
                    formarGrupo();
                    break;
                case "disolver":
                    disolverGrupo();
                    break;
                case "desligar":
                    desligarPersonaje();
                    break;
                case "levantar":
                    levantarConstruccion();
                    break;
                case "reparar":
                    repararConstruccion();
                    break;
                case "mover":
                    moverPersonaje();
                    break;
                case "atacar":
                    atacarCelda();
                    break;
                case "recolectar":
                    recolectarRecursos();
                    break;
                case "cambiar turno":
                    cambiarTurno();
                    break;
                case "inscribir":
                    inscribirJugador();
                    break;
                case "iniciar":
                    iniciarPartida();
                    break;
                case "describir":
                    describirElementos();
                    break;
                case "escoger":
                    escogerTablero();
                    break;                
                case "listar":
                    listarElementos();
                    break;
                default:
                    System.out.println("Comando no reconocido.");
            }
        }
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
        System.out.println("Elige el nombre del imperio:");
        String imperio = scanner.nextLine().trim();
        juego.inscribirJugador(imperio);
    }

    private void iniciarPartida() {
        System.out.println("Iniciando juego...");
        juego.iniciarPartida();
    }

    private void escogerTablero() {
        System.out.println("Escoge el tablero (por defecto, pseudoaleatorio, con información anterior): ");
        String tablero = scanner.nextLine().trim();
        juego.escogerMapa(tablero);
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
