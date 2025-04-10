package Dominium;

import java.util.ArrayList;

public class Personaje {
    private String nombre;
    private int salud;
    private int energia;
    private int capacidadOfensiva;
    private int nivelDefensivo;
    private String tipo;
    private int limiteRecursos;
    private int cantidad;
    private String tipoRecurso;
    private Grupo grupo;
    private Celda ubicacion;
    private Imperio duenho;

    // Constructor
    public Personaje(String nombre, int salud, int energia, int capacidadOfensiva, int nivelDefensivo, String tipo, int limiteRecursos, int cantidad, String tipoRecurso, Grupo grupo, Celda ubicacion, Imperio duenho) {
        this.nombre = nombre;
        this.salud = salud;
        this.energia = energia;
        this.capacidadOfensiva = capacidadOfensiva;
        this.nivelDefensivo = nivelDefensivo;
        this.tipo = tipo;
        this.limiteRecursos = limiteRecursos;
        this.cantidad = cantidad;
        this.tipoRecurso = tipoRecurso;
        this.grupo = grupo;
        this.ubicacion = ubicacion;
        this.duenho = duenho;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getSalud() {
        return salud;
    }
    public void setSalud(int salud) {
        this.salud = salud;
    }   
    public int getEnergia() {
        return energia;
    }
    public void setEnergia(int energia) {
        this.energia = energia;
    }
    public int getCapacidadOfensiva() {
        return capacidadOfensiva;
    }
    public void setCapacidadOfensiva(int capacidadOfensiva) {
        this.capacidadOfensiva = capacidadOfensiva;
    }
    public int getNivelDefensivo() {
        return nivelDefensivo;
    }
    public void setNivelDefensivo(int nivelDefensivo) {
        this.nivelDefensivo = nivelDefensivo;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public int getLimiteRecursos() {
        return limiteRecursos;
    }
    public void setLimiteRecursos(int limiteRecursos) {
        this.limiteRecursos = limiteRecursos;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public String getTipoRecurso() {
        return tipoRecurso;
    }
    public void setTipoRecurso(String tipoRecurso) {
        this.tipoRecurso = tipoRecurso;
    }
    public Grupo getGrupo() {
        return grupo;
    }
    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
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

    // Métodos
    public void mover(String direccion) {
        if (grupo != null) {
            grupo.mover(direccion);
            return;
        }
    
        Celda destino = this.getUbicacion().obtenerDestino(direccion);
        if (destino != null && destino.esTransitable() && destino.getPersonajes().isEmpty()) {
            this.getUbicacion().quitarPersonaje(this);
            destino.anhadirPersonaje(this);
            this.setUbicacion(destino);
            System.out.println(nombre + " se ha movido a la celda.");
        } else {
            System.out.println(nombre + " no puede moverse. La celda no es válida, no es transitable o está ocupada.");
        }
    }

    public void atacarCelda(String direccion) {
        Celda objetivo = this.ubicacion.obtenerDestino(direccion);

        if (objetivo == null) {
            System.out.println("Dirección inválida.");
            return;
        }

        int danho = (grupo != null) ? grupo.getCapacidadOfensivaTotal() : capacidadOfensiva;

        Object atacante = (grupo != null) ? grupo : this;

        objetivo.atacar(danho, this.duenho, atacante);
    }

    public int transferirDanhoPersonaje(int danho) {
        int danhoReal = Math.max(0, danho - this.nivelDefensivo);
        this.salud -= danhoReal;

        if (this.salud <= 0) {
            System.out.println(this.nombre + " ha muerto.");
        }

        return danho - danhoReal;
    }

    public void elegirPersonaje(Celda celda, Imperio imperio) {
        this.ubicacion = celda;
        this.duenho = imperio;
        celda.anhadirPersonaje(this);   
    }

    public void recolectarRecursos(String direccion) {
        if (grupo != null) {
            grupo.recolectarRecursos(direccion);
            return;
        }
    
        Celda celdaDestino = this.getUbicacion().obtenerDestino(direccion);
        if (celdaDestino != null && celdaDestino.tieneRecursos()) {
            int capacidadDisponible = this.limiteRecursos - this.cantidad;
            int cantidadDisponible = celdaDestino.getCantidad();
    
            if (capacidadDisponible > 0 && cantidadDisponible > 0) {
                int cantidadARecolectar = Math.min(capacidadDisponible, cantidadDisponible);
                this.cantidad += cantidadARecolectar;
                celdaDestino.refrescarCelda(cantidadARecolectar);
    
                System.out.println(nombre + " ha recolectado " + cantidadARecolectar + " unidades de recurso.");
            } else {
                System.out.println(nombre + " no puede recolectar recursos. Límite alcanzado o celda vacía.");
            }
        } else {
            System.out.println(nombre + " no puede recolectar recursos. La celda no tiene recursos o no es válida.");
        }
    }
    
    public void levantarConstruccion(String direccion, Imperio imperio) {
        if(grupo != null) {
            grupo.levantarConstruccion(direccion, imperio);
            return;
        }

        if(!"civil".equalsIgnoreCase(tipo)) {
            System.out.println(nombre + " no puede levantar una construcción. Solo los civiles pueden hacerlo.");
            return;
        }

        Celda celdaDestino = this.getUbicacion().obtenerDestino(direccion);
        if (celdaDestino != null && celdaDestino.esTransitable() && celdaDestino.getConstrucciones().isEmpty()) {
            celdaDestino.crearConstruccion(imperio);
            System.out.println(nombre + " ha levantado una nueva construcción en la celda.");
        } else {
            System.out.println(nombre + " no puede levantar una construcción. La celda no es válida o ya tiene una construcción.");
        }
    }

    public void contraatacar(Imperio imperioAtacante) {
        System.out.println(nombre + " lanza un contraataque...");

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
