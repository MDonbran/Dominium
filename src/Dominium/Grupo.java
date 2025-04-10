package Dominium;

import java.util.ArrayList;

public class Grupo {
    private String nombre;
    private ArrayList<Personaje> personajes;

    //Contructor
    public Grupo(String nombre) {
        this.nombre = nombre;
        this.personajes = new ArrayList<>();
    }

    //Getters y Setters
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

    // Métodos
    public void formar(ArrayList<Personaje> personajes) {
        for (Personaje personaje : personajes) {
            if (!this.personajes.contains(personaje)) {
                this.personajes.add(personaje);
                personaje.setGrupo(this);
            }
        }
    }

    public void anhadirPersonaje(Personaje personaje) {
        if (!personajes.contains(personaje)) {
            personajes.add(personaje);
            personaje.setGrupo(this);
        }
    }

    public void desligarPersonaje(Personaje personaje) {
        if (personajes.contains(personaje)) {
            personaje.setGrupo(null);
            personajes.remove(personaje);
        }
    }

    public void disolver() {
        for (Personaje personaje : personajes) {
            personaje.setGrupo(null);
        }
        personajes.clear();
    }

    public int getCapacidadOfensivaTotal() {
        int total = 0;
        for (Personaje p : personajes) {
            total += p.getCapacidadOfensiva();
        }
        return total;
    }
    
    public void recibirDanho(int danho) {
        for (Personaje p : personajes) {
            if (danho <= 0) break;
            danho = p.transferirDanhoPersonaje(danho);
            if (p.getSalud() <= 0) {
                personajes.remove(p);
                p.getUbicacion().getPersonajes().remove(p); 
                p.getDuenho().getPersonajes().remove(p);    
            }
        }
    }

    public boolean estaVacio() {
        return personajes.isEmpty();
    }

    public void contraatacar(Imperio imperioAtacante) {
        System.out.println(nombre + " lanza un contraataque...");

        Celda ubicacion = personajes.get(0).getUbicacion();
        
        for (Personaje p : ubicacion.getPersonajes()) {
            if (p.getDuenho() == imperioAtacante) {
                if (p.getGrupo() != null) {
                    for (Personaje miembro : p.getGrupo().getPersonajes()) {
                        int danho = (int)(miembro.getSalud() * 0.1);
                        miembro.setSalud(miembro.getSalud() - danho);
                        System.out.println("Contraataque: " + miembro.getNombre() + " recibió " + danho + " de daño.");

                        if (miembro.getSalud() <= 0) {
                            System.out.println(miembro.getNombre() + " ha muerto en el contraataque.");
                            p.getGrupo().getPersonajes().remove(miembro);
                            miembro.getUbicacion().getPersonajes().remove(miembro);
                            imperioAtacante.getPersonajes().remove(miembro);
                        }
                    }
                } else {
                    int danho = (int)(p.getSalud() * 0.1);
                    p.setSalud(p.getSalud() - danho);
                    System.out.println("Contraataque: " + p.getNombre() + " recibió " + danho + " de daño.");

                    if (p.getSalud() <= 0) {
                        System.out.println(p.getNombre() + " ha muerto en el contraataque.");
                        ubicacion.getPersonajes().remove(p);
                        imperioAtacante.getPersonajes().remove(p);
                    }
                }
                break;
            }
        }
    }

    public void recolectarRecursos(String direccion) {
        if (personajes.isEmpty()) return;
    
        Celda celdaDestino = personajes.get(0).getUbicacion().obtenerDestino(direccion);
        if (celdaDestino == null || !celdaDestino.tieneRecursos()) {
            System.out.println("Grupo " + nombre + " no puede recolectar. Celda inválida o sin recursos.");
            return;
        }
    
        int totalCapacidad = 0;
        ArrayList<Personaje> civiles = new ArrayList<>();
    
        for (Personaje p : personajes) {
            if ("civil".equalsIgnoreCase(p.getTipo())) {
                int capacidad = p.getLimiteRecursos() - p.getCantidad();
                if (capacidad > 0) {
                    civiles.add(p);
                    totalCapacidad += capacidad;
                }
            }
        }
    
        if (civiles.isEmpty()) {
            System.out.println("El grupo " + nombre + " no tiene civiles para recolectar.");
            return;
        }
    
        int cantidadDisponible = celdaDestino.getCantidad();
        int cantidadARecolectar = Math.min(totalCapacidad, cantidadDisponible);
        int restante = cantidadARecolectar;
    
        for (Personaje p : civiles) {
            int capacidad = p.getLimiteRecursos() - p.getCantidad();
            int recolectado = Math.min(capacidad, restante);
            p.setCantidad(p.getCantidad() + recolectado);
            restante -= recolectado;
            System.out.println(p.getNombre() + " ha recolectado " + recolectado + " unidades.");
            if (restante <= 0) break;
        }
    
        celdaDestino.refrescarCelda(cantidadARecolectar);
        System.out.println("El grupo " + nombre + " ha recolectado " + cantidadARecolectar + " unidades de recurso en total.");
    }    

    public void mover(String direccion) {
        if (personajes.isEmpty()) return;
    
        Celda origen = personajes.get(0).getUbicacion();
        Celda destino = origen.obtenerDestino(direccion);
    
        if (destino == null || !destino.esTransitable() || !destino.getPersonajes().isEmpty()) {
            System.out.println("El grupo " + nombre + " no puede moverse a esa celda.");
            return;
        }
    
        for (Personaje p : personajes) {
            origen.quitarPersonaje(p);
            destino.anhadirPersonaje(p);
            p.setUbicacion(destino);
        }
    
        System.out.println("El grupo " + nombre + " se ha movido a la celda.");
    }

    public void levantarConstruccion(String direccion, Imperio imperio) {
        if (personajes.isEmpty()) return;
    
        int civiles = 0;
        for (Personaje p : personajes) {
            if ("civil".equalsIgnoreCase(p.getTipo())) {
                civiles++;
            }
        }
    
        if (civiles == 0) {
            System.out.println("El grupo " + nombre + " no puede construir. No hay personajes de tipo civil.");
            return;
        }
    
        Celda origen = personajes.get(0).getUbicacion();
        Celda celdaDestino = origen.obtenerDestino(direccion);
    
        if (celdaDestino != null && celdaDestino.esTransitable() && celdaDestino.getConstrucciones().isEmpty()) {
            celdaDestino.crearConstruccion(imperio);
            System.out.println(nombre + " ha levantado una nueva construcción en la celda.");
        } else {
            System.out.println(nombre + " no puede levantar una construcción. La celda no es válida o ya tiene una construcción.");
        }
    }
}
