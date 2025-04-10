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
                    for (Personaje miembro : new ArrayList<>(p.getGrupo().getPersonajes())) {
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
}
