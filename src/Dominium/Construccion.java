package Dominium;

import java.util.ArrayList;

public class Construccion {
    private String nombre;
    private String tipo;
    private int salud;
    private int costeReparaciónP;
    private int costeReparaciónM;
    private int saludMax;
    private Celda ubicacion;
    private Imperio duenho;
    private ArrayList<Personaje> personajes;
    
    //Constructor chctdytdhdhgdyhdht
    public Construccion(String nombre, String tipo, int salud, int costeReparaciónP, int costeReparaciónM, Celda ubicacion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.salud = salud;
        this.costeReparaciónP = costeReparaciónP;
        this.costeReparaciónM = costeReparaciónM;
        this.saludMax = salud;
        this.ubicacion = ubicacion;
        this.duenho = null;
        this.personajes = new ArrayList<>();
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public int getSalud() {
        return salud;
    }
    public void setSalud(int salud) {
        this.salud = salud;
    }
    public int getCosteReparaciónP() {
        return costeReparaciónP;
    }
    public void setCosteReparaciónP(int costeReparaciónP) {
        this.costeReparaciónP = costeReparaciónP;
    }
    public int getCosteReparaciónM() {
        return costeReparaciónM;
    }
    public void setCosteReparaciónM(int costeReparaciónM) {
        this.costeReparaciónM = costeReparaciónM;
    }
    public int getSaludMax() {
        return saludMax;
    }
    public void setSaludMax(int saludMax) {
        this.saludMax = saludMax;
    }
    public Celda getUbicacion() {
        return ubicacion;
    }
    public void setUbicacion(Celda ubicacion) {
        this.ubicacion = ubicacion;
    }
    public Imperio getDuenho() {
        return duenho;
    }
    public void setDuenho(Imperio duenho) {
        this.duenho = duenho;
    }
    public ArrayList<Personaje> getPersonajes() {
        return personajes;
    }
    public void setPersonajes(ArrayList<Personaje> personajes) {
        this.personajes = personajes;
    }
    public void setPersonaje(Personaje personaje) {
        this.personajes.add(personaje);
    }
    
    // Métodos
    public void reparar(Imperio imperio) {
        int saludActual = this.getSalud();
        int saludMax = this.getSaludMax();
    
        if (saludActual >= saludMax) {
            System.out.println("La construcción ya está completamente reparada.");
            return;
        }
    
        int saludFaltante = saludMax - saludActual;
    
        int madera = imperio.getMadera();
        int piedra = imperio.getPiedra();
        int metal = imperio.getMetal();
    
        int reparado = 0;
    
        int usarMadera = Math.min(saludFaltante, madera);
        saludFaltante -= usarMadera;
        reparado += usarMadera;
        imperio.setMadera(madera - usarMadera);
    
        int usarPiedra = Math.min(saludFaltante, piedra);
        saludFaltante -= usarPiedra;
        reparado += usarPiedra;
        imperio.setPiedra(piedra - usarPiedra);
    
        int usarMetal = Math.min(saludFaltante, metal);
        saludFaltante -= usarMetal;
        reparado += usarMetal;
        imperio.setMetal(metal - usarMetal);
    
        this.setSalud(saludActual + reparado);
    
        System.out.println("Construcción reparada en " + reparado + " puntos. Salud actual: " + this.getSalud() + "/" + saludMax);
    }    

    public void entrar(Personaje personaje) {
        this.personajes.add(personaje);    
    }

    public void setCelda(Celda celda) {
        this.ubicacion = celda;
    }

    public void transferirDanhoConstruccion(int danho) {
        this.salud -= danho;

        if (this.salud <= 0) {
            System.out.println("La construcción " + nombre + " ha sido destruida.");
            ubicacion.getConstrucciones().remove(this);
            duenho.getConstrucciones().remove(this);
        }
    }

    public void atacarConTorre() {
        ArrayList<Celda> adyacentes = ubicacion.obtenerAdyacentes();
        for (Celda celda : adyacentes) {
            if(celda.vigilarAdyacentes(this.duenho)) {
                celda.atacarConTorre(100);
            }
        }
    }

    public void setImperio(Imperio imperio) {
        this.duenho = imperio;
    }

    public void elegirAldea(Celda celda, Imperio imperio) {
        this.ubicacion = celda;
        this.duenho = imperio;
        celda.setDuenho(imperio);
        celda.anhadirConstruccion(this);
    }
}
