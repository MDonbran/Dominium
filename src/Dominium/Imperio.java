package Dominium;

import java.util.ArrayList;
import java.util.Scanner;

public class Imperio {
    private String nombre;
    private ArrayList<Personaje> personajes;
    private ArrayList<Grupo> grupos;
    private ArrayList<Construccion> construcciones;
    private boolean turno;
    private int accionesRealizadas;
    private int madera;
    private int piedra;
    private int comida;
    private int metal;

    // Constructor
    public Imperio(String nombre, boolean turno, int madera, int piedra, int comida, int metal) {   
        this.nombre = nombre;
        this.personajes = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.construcciones = new ArrayList<>();
        this.turno = turno;
        this.accionesRealizadas = 0;
        this.madera = madera;
        this.piedra = piedra;
        this.comida = comida;
        this.metal = metal;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public ArrayList<Personaje> getPersonajes() {
        return personajes;
    }
    public void setPersonajes(ArrayList<Personaje> personajes) {
        this.personajes = personajes;
    }
    public ArrayList<Grupo> getGrupos() {
        return grupos;
    }
    public void setGrupos(ArrayList<Grupo> grupos) {
        this.grupos = grupos;
    }
    public ArrayList<Construccion> getConstrucciones() {
        return construcciones;
    }
    public void setConstrucciones(ArrayList<Construccion> construcciones) {
        this.construcciones = construcciones;
    }
    public boolean isTurno() {
        return turno;
    }
    public void setTurno(boolean turno) {
        this.turno = turno;
    }
    public int getAccionesRealizadas() {
        return accionesRealizadas;
    }
    public void setAccionesRealizadas(int accionesRealizadas) {
        this.accionesRealizadas = accionesRealizadas;
    }
    public int getMadera() {
        return madera;
    }
    public void setMadera(int madera) {
        this.madera = madera;
    }
    public int getPiedra() {
        return piedra;
    }
    public void setPiedra(int piedra) {
        this.piedra = piedra;
    }
    public int getComida() {
        return comida;
    }   
    public void setComida(int comida) {
        this.comida = comida;
    }
    public int getMetal() {
        return metal;
    }
    public void setMetal(int metal) {
        this.metal = metal;
    }

    // Métodos
    public void moverPersonaje(String personaje, String direccion) {
        for (Personaje p : personajes) {
            if (p.getNombre().equals(personaje)) {
                p.mover(direccion);
                accionesRealizadas++;
                break;
            }
        }
    }

    public void anhadirConstruccion() {
        System.out.println("Construcción añadida.");
    }

    public void anhadirPersonaje() {

    }

    public void cambiarTurno() {
        this.turno = false;
    }

    public void verificarCondiciones() {
        if(this.accionesRealizadas >= 3) {
            cambiarTurno();
            resetearAcciones();
        }
    }

    public void resetearAcciones() {
        this.accionesRealizadas = 0;
    }

    public void iniciarPartida(Celda celdaAldea) {
        Construccion aldea = this.getConstrucciones().get(0);
        Personaje civil = this.getPersonajes().get(0);

        aldea.elegirAldea(celdaAldea, this);
        civil.elegirPersonaje(celdaAldea, this);
    }

    public Personaje buscarPersonaje(String personaje) {
        for (Personaje p : personajes) {
            if (p.getNombre().equals(personaje)) {
                System.out.println("Personaje encontrado: " + p.getNombre());
                return p;
            }
        }
        System.out.println("Personaje no encontrado.");
        return null;
    }

    public void recolectarRecursos(String personaje, String direccion) {
        for (Personaje p : personajes) {
            if (p.getNombre().equals(personaje)) {
                p.recolectarRecursos(direccion);
                accionesRealizadas++;
                break;
            }
        }
    }

    public void generarPersonaje(String construccion) {
        try (Scanner scanner = new Scanner(System.in)) {

            for (Construccion c : construcciones) {
                if (c.getNombre().equals(construccion)) {
                    String tipoConstruccion = c.getTipo();

                    System.out.println("¿Qué tipo de personaje deseas crear? (civil, arquero, caballero, legionario)");
                    String tipo = scanner.nextLine().toLowerCase();

                    boolean puedeCrear = false;
                    int costeComida = 0;

                    switch (tipo) {
                        case "civil":
                            if (tipoConstruccion.equalsIgnoreCase("Aldea")) {
                                puedeCrear = true;
                                costeComida = 10;
                            } else {
                                System.out.println("Los civiles solo pueden ser creados en una Aldea.");
                            }
                            break;
                        case "arquero":
                        case "caballero":
                        case "legionario":
                            if (tipoConstruccion.equalsIgnoreCase("Barracon")) {
                                puedeCrear = true;
                                costeComida = 20;
                            } else {
                                System.out.println("Los personajes militares solo pueden ser creados en un Barracón.");
                            }
                            break;
                        default:
                            System.out.println("Tipo de personaje no válido.");
                    }

                    if (puedeCrear) {
                        if (this.comida >= costeComida) {
                            System.out.println("Ingresa el nombre del personaje:");
                            String nombre = scanner.nextLine();

                            this.comida -= costeComida;

                            Celda ubicacion = c.getUbicacion();
                            Personaje nuevo = new Personaje(nombre, 100, 100, 10, 5, tipo, 100, 0, null, null, ubicacion, this);
                            personajes.add(nuevo);
                            ubicacion.anhadirPersonaje(nuevo);

                            accionesRealizadas++;
                            System.out.println(tipo + " creado con éxito.");
                        } else {
                            System.out.println("No tienes recursos suficientes para crear un " + tipo + ".");
                        }
                    }
                }
            }

            System.out.println("Construcción no encontrada.");
        }
    }

    public boolean buscarConstruccion(String construccion) {
        for (Construccion c : construcciones) {
            if (c.getNombre().equals(construccion)) {
                System.out.println("Construcción encontrada: " + c.getNombre());
                return true;
            }
        }
        System.out.println("Construcción no encontrada.");
        return false;
    }

    public void atacarCelda(String personaje, String direccion) {
        for (Personaje p : personajes) {
            if (p.getNombre().equals(personaje)) {
                p.atacarCelda(direccion);
                accionesRealizadas++;
                break;
            }
        }

    }

    public void eliminarJugador() {
        boolean tieneAldea = false;

        for (Construccion c : construcciones) {
            if (c.getTipo().equalsIgnoreCase("Aldea")) {
                tieneAldea = true;
                break;
            }
        }

        if (!tieneAldea) {
            eliminarPersonaje();
            abandonarConstruccion();
            eliminar(this);
        }
    }

    public void eliminarPersonaje() {
        for (Personaje p : personajes) {
            if (p.getUbicacion() != null) {
                p.getUbicacion().getPersonajes().remove(p);
            }
        }
        personajes.clear();
    }

    public void abandonarConstruccion() {
        for (Construccion c : construcciones) {
            c.setDuenho(null);
        }
    }

    public void eliminar(Imperio imperio) {
        System.out.println("Imperio eliminado: " + this.nombre);
    }

    public void levantarConstruccion(String personaje, String direccion) {
        for (Personaje p : personajes) {
            if (p.getNombre().equals(personaje)) {
                if(esCivil(p)) {
                    p.levantarConstruccion(direccion, this);
                    accionesRealizadas++;
                    anhadirConstruccion();
                    break;
                }
            }
        }
        
    }

    public boolean esCivil(Personaje personaje) {
        return personaje.getTipo().equalsIgnoreCase("Civil");
    }

    public void repararConstruccion(String construccion, String personaje) {
        for (Construccion c : construcciones) {
            if (c.getNombre().equals(construccion)) {
                for (Personaje p : personajes) {
                    if (p.getNombre().equals(personaje)) {
                        int salud = c.getSalud();
                        if(tienesRecursos(salud)) {
                            c.reparar(this);
                            accionesRealizadas++;
                        }
                        break;
                    }
                }
            }
        }
    }
    
    public boolean tienesRecursos(int cantidad) {
        return (this.madera + this.piedra + this.comida + this.metal) >= cantidad;
    }

    public void formarGrupo() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Ingrese el nombre del grupo:");
            String nombreGrupo = scanner.nextLine();
    
            if (existeGrupo(nombreGrupo)) {
                System.out.println("Ya existe un grupo con ese nombre.");
                return;
            }
        
            ArrayList<Personaje> seleccionados = new ArrayList<>();
        
            while (true) {
                System.out.println("Ingrese el nombre del personaje a añadir (o 'fin' para terminar):");
                String nombrePersonaje = scanner.nextLine();
        
                if (nombrePersonaje.equalsIgnoreCase("fin")) break;
        
                Personaje personaje = buscarPersonaje(nombrePersonaje);
                if (personaje == null) {
                    System.out.println("No se encontró al personaje.");
                    continue;
                }
        
                if (personaje.getGrupo() != null) {
                    System.out.println("Este personaje ya pertenece a un grupo.");
                    continue;
                }
        
                if (!seleccionados.isEmpty()) {
                    Celda celdaBase = seleccionados.get(0).getUbicacion();
                    if (!celdaBase.equals(personaje.getUbicacion())) {
                        System.out.println("El personaje no está en la misma celda que los anteriores.");
                        continue;
                    }
                }
        
                seleccionados.add(personaje);
            }
        
            if (seleccionados.size() < 2) {
                System.out.println("Se necesitan al menos 2 personajes para formar un grupo.");
                return;
            }
    
            Grupo nuevoGrupo = new Grupo(nombreGrupo);
            nuevoGrupo.formar(seleccionados);
            grupos.add(nuevoGrupo);
            System.out.println("Grupo creado con éxito: " + nombreGrupo);
        }
    }
    

    public void disolverGrupo() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Ingrese el nombre del grupo a disolver:");
            String nombreGrupo = scanner.nextLine();
    
            Grupo grupo = null;
            if(existeGrupo(nombreGrupo)) {
                grupo = buscarGrupo(nombreGrupo);
            } 
    
            if (grupo == null) {
                System.out.println("Grupo no encontrado.");
                return;
            }
    
            grupo.disolver();
            grupos.remove(grupo);
            System.out.println("Grupo disuelto con éxito: " + nombreGrupo);
        }
    }

    public boolean existeGrupo(String nombreGrupo) {
        for (Grupo grupo : grupos) {
            if (grupo.getNombre().equals(nombreGrupo)) {
                return true;
            }
        }
        return false;
    }

    public void desligarPersonaje(String nombrePersonaje) {
        Personaje personaje = buscarPersonaje(nombrePersonaje);
        for (Grupo grupo : grupos) {
            if (grupo.getPersonajes().contains(personaje)) {
                grupo.desligarPersonaje(personaje);
                break;
            }
        }
    }

    public Grupo buscarGrupo(String nombreGrupo) {
        for (Grupo grupo : grupos) {
            if (grupo.getNombre().equals(nombreGrupo)) {
                System.out.println("Grupo encontrado: " + grupo.getNombre());
                return grupo;
            }
        }
        System.out.println("Grupo no encontrado.");
        return null;
    }

    public void listarElementos() {

    }

    public void describirElementos() {

    }

    public void atacarConTorre() {
        for (Construccion c : construcciones) {
            if (c.getTipo().equalsIgnoreCase("Torre")) {
                c.atacarConTorre();
                break;
            }
        }
    }
}
