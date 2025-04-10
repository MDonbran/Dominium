package Dominium;

import java.util.ArrayList;

public class Juego {
    private Mapa mapa;
    private ArrayList<Imperio> imperios;
    private int turnoActual;

    // Constructor
    public Juego() {
        this.mapa = new Mapa();
        this.imperios = new ArrayList<>();
        this.turnoActual = 0;
    }

    // Getters y Setters
    public Mapa getMapa() {
        return mapa;
    }
    public void setMapa(Mapa mapa) {
        this.mapa = mapa;
    }
    public ArrayList<Imperio> getImperios() {
        return imperios;
    }
    public void setImperios(ArrayList<Imperio> imperios) {
        this.imperios = imperios;
    }
    public int getTurnoActual() {
        return turnoActual;
    }
    public void setTurnoActual(int turnoActual) {
        this.turnoActual = turnoActual;
    }

    // Métodos
    public void iniciarPartida() {
        for (Imperio imperio : imperios) {
            Celda celdaAldea = mapa.obtenerCeldaAleatoria();
            if(celdaAldea == null) {
                System.out.println("No hay celdas disponibles.");
                return;
            }
            imperio.iniciarPartida(celdaAldea);
            mapa.refrescar();
        }    
    }

    public void escogerMapa(String tablero) {
        switch(tablero) {
            case "por defecto":
                //this.mapa.generarMapaPorDefecto();
                break;
            case "pseudoaleatorio":
                this.mapa.generarMapaPseudoAleatorio();
                break;
            case "con informacion anterior":
                //this.mapa.generarMapaInfoPrevia();
                break;
            default:
                System.out.println("Tablero no reconocido.");
        }
    }

    public void inscribirJugador(String imperio) {
        if(getNumJugadores() == 0) {
            boolean turno = true;
            buscarImperio(imperio, turno);
        } else if (getNumJugadores() > 0 && getNumJugadores() < 4) {
            boolean turno = false;
            buscarImperio(imperio, turno);
        } else {
            System.out.println("No se pueden inscribir más jugadores.");
        }
        if(anhadirJugador(imperio)) {
            System.out.println("Jugador inscrito correctamente.");
        } else {
            System.out.println("Error al inscribir el jugador.");
        } 
    }

    public void moverPersonaje(String personaje, String direccion) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).moverPersonaje(personaje, direccion);
        } 
    }

    public int getNumJugadores() {
        return imperios.size();
    }

    public void buscarImperio(String nombre, boolean turno) {
        Imperio imperio = null;

        switch(nombre) {
            case "Roma":
            case "Mesopotamia":
            case "Egipto":
            case "Grecia":
                imperio = new Imperio(nombre, turno, 100, 100, 100, 10);
                break;
            default:
                System.out.println("Imperio no reconocido.");
                return;
        }

        Construccion aldea = new Construccion("Aldea1", "Aldea", 100, 0, 0, null);
        imperio.getConstrucciones().add(aldea);

        Personaje civil = new Personaje("Civil1", 100, 100, 5, 5, "Civil", 100, 0, null, null, null, imperio);
        imperio.getPersonajes().add(civil);

        this.imperios.add(imperio);
    }

    public boolean anhadirJugador(String imperio) {
        for (Imperio i : this.getImperios()) {
            if (i.getNombre().equals(imperio)) {
                return true;
            }
        }
        return false;        
    }

    public void cambiarTurno() {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).cambiarTurno();
        }
        this.turnoActual++;
    }

    public void refrescarMapa() {
        mapa.refrescar();
    }

    public void recolectarRecursos(String personaje, String direccion) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).recolectarRecursos(personaje, direccion);
        }

    }

    public void generarPersonaje(String construccion) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).generarPersonaje(construccion);        
        } 
    }

    public void atacarCelda(String personaje, String direccion) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).atacarCelda(personaje, direccion);
        }
    }

    public void eliminarJugador() {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).eliminarJugador();
            this.imperios.remove(turnoActual);
        }
    }

    public void levantarConstruccion(String personaje, String direccion) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).levantarConstruccion(personaje, direccion);
        }   
    }

    public void repararConstruccion(String construccion, String personaje) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).repararConstruccion(construccion, personaje);
        }
    }

    public void formarGrupo() {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).formarGrupo();
        }
    }

    public void disolverGrupo() {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).disolverGrupo();
        }
    }

    public void desligarPersonaje(String personaje) {
        if(this.imperios.get(turnoActual) != null) {
            this.imperios.get(turnoActual).desligarPersonaje(personaje);
        }
    }

    public void listarElementos() {

    }

    public void describirElementos() {
        
    }
}