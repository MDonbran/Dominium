package Dominium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Celda {
    private boolean transitable;
    private boolean recolectable;
    private int coordenadaX;
    private int coordenadaY;
    private String tipo;
    private int cantidad;
    private ArrayList<Personaje> personajes;
    private ArrayList<Construccion> construcciones;
    private Imperio duenho;
    private Mapa mapa;

    // Constructor vdbjidngfis
    public Celda(boolean esTransitable, boolean esRecolectable, int coordenadaX, int coordenadaY, String tipo, int cantidad, Mapa mapa) {
        this.transitable = esTransitable;
        this.recolectable = esRecolectable;
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.personajes = new ArrayList<>();
        this.construcciones = new ArrayList<>();
        this.duenho = null;
        this.mapa = mapa;
    }

    // Getters y Setters irgijorhghh
    public boolean isTransitable() {
        return transitable;
    }
    public void setTransitable(boolean esTransitable) {
        this.transitable = esTransitable;
    }
    public boolean isRecolectable() {
        return recolectable;
    }
    public void setRecolectable(boolean esRecolectable) {
        this.recolectable = esRecolectable;
    }           
    public int getCoordenadaX() {
        return coordenadaX;
    }
    public void setCoordenadaX(int coordenadaX) {
        this.coordenadaX = coordenadaX;
    }
    public int getCoordenadaY() {
        return coordenadaY;
    }
    public void setCoordenadaY(int coordenadaY) {
        this.coordenadaY = coordenadaY;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public ArrayList<Personaje> getPersonajes() {
        return personajes;
    }
    public void setPersonajes(ArrayList<Personaje> personajes) {
        this.personajes = personajes;
    }
    public ArrayList<Construccion> getConstrucciones() {
        return construcciones;
    }
    public void setConstrucciones(ArrayList<Construccion> construcciones) {
        this.construcciones = construcciones;
    }
    public Imperio getDuenho() {
        return duenho;
    }
    public void setDuenho(Imperio duenho) {
        this.duenho = duenho;
    }
    public void setPersonaje(Personaje personaje) {
        this.personajes.add(personaje);
    }
    public void setConstruccion(Construccion construccion) {
        this.construcciones.add(construccion);
    }
    public Mapa getMapa() {
        return mapa;
    }
    public void setMapa(Mapa mapa) {
        this.mapa = mapa;
    }

    // Métodos
    public Celda obtenerDestino(String direccion) {
        return this.mapa.obtenerDestino(this, direccion);
    }

    public boolean esTransitable() {
        return this.transitable;
    }

    public void quitarPersonaje(Personaje personaje) {
        this.personajes.remove(personaje);
    }

    public void anhadirPersonaje(Personaje personaje) {
        this.personajes.add(personaje);
    }

    public void anhadirConstruccion(Construccion construccion) {
        this.construcciones.add(construccion);
    }

    public boolean tieneRecursos() {
        return this.recolectable && this.cantidad > 0;
    }

    public void recolectar() {
        if(tieneRecursos()) this.cantidad--;
    }

    public void refrescarCelda(int cantidadARecolectar) {
        this.setCantidad(this.cantidad - cantidadARecolectar);
    }

    public void atacar(int danho, Imperio atacante, Object atacanteEntidad) {
        List<Object> objetivos = detectarObjetivo(atacante);
        int danhoRestante = danho;
    
        for (Object obj : objetivos) {
            if (obj instanceof Personaje personaje) {
                danhoRestante = personaje.transferirDanhoPersonaje(danhoRestante);
                if (personaje.getSalud() <= 0) {
                    personajes.remove(personaje);
                    personaje.getDuenho().getPersonajes().remove(personaje);
                } else {
                    if (atacanteEntidad instanceof Personaje a)
                        personaje.contraatacar(a.getDuenho());
                    else if (atacanteEntidad instanceof Grupo g)
                        personaje.contraatacar(g.getPersonajes().get(0).getDuenho());
                }
                if (danhoRestante <= 0) break;
            }
    
            else if (obj instanceof Construccion construccion) {
                construccion.transferirDanhoConstruccion(danhoRestante);
                break; 
            }
        }
    }
    
    public List<Object> detectarObjetivo(Imperio atacante) {
        List<Object> objetivos = new ArrayList<>();

        for (Personaje p : personajes) {
            if (p.getDuenho() != atacante) {
                objetivos.add(p);
            }
        }

        if (objetivos.isEmpty() && !construcciones.isEmpty()) {
            Construccion c = construcciones.get(0);
            if (c.getDuenho() != atacante) {
                objetivos.add(c);
            }
        }

        return objetivos;
    }

    public boolean hayConstrucciones() {
        return !this.construcciones.isEmpty();
    }

    public void crearConstruccion(Imperio imperio) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Introduce el nombre de la construcción: ");
            String nombre = scanner.nextLine();

            System.out.print("Introduce el tipo de construcción (Aldea, Torre, Barracon): ");
            String tipo = scanner.nextLine().trim().toLowerCase();

            Map<String, int[]> costos = new HashMap<>();
            //                      Madera, Piedra, Comida, Metal
            costos.put("Aldea",     new int[]{20, 10,  0,  0});
            costos.put("Torre",     new int[]{30, 25,  0, 10});
            costos.put("Barracon",  new int[]{25, 20,  0, 15});

            if (!costos.containsKey(tipo)) {
                System.out.println("Tipo de construcción no válido.");
                return;
            }

            int[] recursoNecesario = costos.get(tipo);
            int maderaNecesaria = recursoNecesario[0];
            int piedraNecesaria = recursoNecesario[1];
            int comidaNecesaria = recursoNecesario[2];
            int metalNecesaria = recursoNecesario[3];

            if (imperio.getMadera() < maderaNecesaria || imperio.getPiedra() < piedraNecesaria ||
                imperio.getComida() < comidaNecesaria || imperio.getMetal() < metalNecesaria) {
                System.out.println("No tienes suficientes recursos para construir un " + tipo + ".");
                return;
            }

            imperio.setMadera(imperio.getMadera() - maderaNecesaria);
            imperio.setPiedra(imperio.getPiedra() - piedraNecesaria);
            imperio.setComida(imperio.getComida() - comidaNecesaria);
            imperio.setMetal(imperio.getMetal() - metalNecesaria);

            Construccion nuevaConstruccion = new Construccion(nombre, tipo, 100, 0, 0, this); 
            nuevaConstruccion.setDuenho(imperio);

            this.anhadirConstruccion(nuevaConstruccion);
            imperio.getConstrucciones().add(nuevaConstruccion);

            if (this.getDuenho() == null) {
                this.setDuenho(imperio);
            }

            System.out.println("Construcción de tipo " + tipo + " creada exitosamente.");
        }
    }

    public ArrayList<Celda> obtenerAdyacentes() {
        return this.mapa.obtenerAdyacentes(this.coordenadaX, this.coordenadaY);
    }

    public boolean vigilarAdyacentes(Imperio imperioObservador) {
        for (Personaje personaje : personajes) {
            if (personaje.getDuenho() != imperioObservador) {
                return true; 
                }
            }

        return false;
    }

    public void atacarConTorre(int danho) {
        int danhoRestante = danho;

        List<Personaje> personajesObjetivo = new ArrayList<>(this.personajes);
        for (Personaje personaje : personajesObjetivo) {
            if (personaje.getGrupo() != null) {
                Grupo grupo = personaje.getGrupo();
                for (Personaje miembro : new ArrayList<>(grupo.getPersonajes())) {
                    danhoRestante = miembro.transferirDanhoPersonaje(danhoRestante);
                    if (miembro.getSalud() <= 0) {
                        this.personajes.remove(miembro);
                        miembro.getDuenho().getPersonajes().remove(miembro);
                        grupo.getPersonajes().remove(miembro);
                    }
                    if (danhoRestante <= 0) break;
                }
            } else {
                danhoRestante = personaje.transferirDanhoPersonaje(danhoRestante);
                if (personaje.getSalud() <= 0) {
                    this.personajes.remove(personaje);
                    personaje.getDuenho().getPersonajes().remove(personaje);
                }
            }
            if (danhoRestante <= 0) break;
        }
    }
}

