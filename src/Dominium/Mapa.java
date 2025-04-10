package Dominium;

import java.util.ArrayList;
import java.util.Random;

public class Mapa {
    private int filas;
    private int columnas;
    private Celda[][] celdas;

    // Constructor
    public Mapa() {
        this.filas = 20;
        this.columnas = 20;
        this.celdas = new Celda[filas][columnas];
    }

    // Getters y Setters
    public int getFilas() {
        return filas;
    }
    public void setFilas(int filas) {
        this.filas = filas;
    }
    public int getColumnas() {
        return columnas;
    }
    public void setColumnas(int columnas) {
        this.columnas = columnas;
    }
    public Celda[][] getCeldas() {
        return celdas;
    }
    public void setCeldas(Celda[][] celdas) {
        this.celdas = celdas;
    }
    public Celda getCelda(int x, int y) {
        return celdas[x][y];
    }
    public void setCelda(int x, int y, Celda celda) {
        celdas[x][y] = celda;
    }

    // Métodos
    public Celda obtenerDestino(Celda origen, String direccion) {
        int x = origen.getCoordenadaX();
        int y = origen.getCoordenadaY();

        switch (direccion.toLowerCase()) {
            case "norte": x++; break;
            case "sur": x--; break;
            case "este": y++; break;
            case "oeste": y--; break;
            default: return origen; 
        }

        Celda destino = devolverCelda(x, y);
        return (destino != null && destino.isTransitable()) ? destino : origen;
    }

    public Celda devolverCelda(int coordenadaX, int coordenadaY) {
        if (coordenadaX >= 0 && coordenadaX < filas && coordenadaY >= 0 && coordenadaY < columnas) {
            return celdas[coordenadaX][coordenadaY];
        }
        return null;
    }

    public void refrescar() {
        System.out.println(this.toString());
    }

    public ArrayList<Celda> obtenerAdyacentes(int coordenadaX, int coordenadaY) {
        ArrayList<Celda> adyacentes = new ArrayList<>();

        int[][] deltas = { {1,0}, {-1,0}, {0,1}, {0,-1} };

        for (int[] d : deltas) {
            Celda c = devolverCelda(coordenadaX + d[0], coordenadaY + d[1]);
            if (c != null) {
                adyacentes.add(c);
            }
        }

        return adyacentes;
    }

    public Celda obtenerCeldaAleatoria() {
        ArrayList<Celda> praderasLibres = new ArrayList<>();
    
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Celda celda = celdas[i][j];
                if ("Pradera".equalsIgnoreCase(celda.getTipo()) && celda.getConstrucciones().isEmpty()) {
                    praderasLibres.add(celda);
                }
            }
        }
    
        if (praderasLibres.isEmpty()) return null;
    
        Random rand = new Random();
        return praderasLibres.get(rand.nextInt(praderasLibres.size()));
    }

    public void generarMapaPseudoAleatorio() {
        Random rand = new Random();
        for (int x = 0; x < filas; x++) {
            for (int y = 0; y < columnas; y++) {
                String tipo;
                int roll = rand.nextInt(100);
                if (roll < 50) tipo = "pradera";          // 50%
                else if (roll < 65) tipo = "arbusto";     // 15%
                else if (roll < 80) tipo = "bosque";      // 15%
                else if (roll < 90) tipo = "cantera";     // 10%
                else tipo = "yacimiento";                 // 10%

                boolean transitable = tipo.equals("pradera");
                boolean recolectable = !transitable;
                int cantidad = recolectable ? rand.nextInt(50) + 1 : 0;

                celdas[x][y] = new Celda(transitable, recolectable, x, y, tipo, cantidad, this);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        final int ANCHO_CELDA = 8;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                sb.append("+").append("-".repeat(ANCHO_CELDA));
            }
            sb.append("+\n");

            for (int j = 0; j < columnas; j++) {
                Celda celda = celdas[i][j];
                String tipo = (celda != null) ? String.valueOf(Character.toUpperCase(celda.getTipo().charAt(0))) : " ";
                String contenido = String.format(" %-" + (ANCHO_CELDA - 1) + "s", tipo);
                sb.append("|").append(contenido);
            }
            sb.append("|\n");

            for (int j = 0; j < columnas; j++) {
                Celda celda = celdas[i][j];
                String contenido = "";

                if (celda != null && !celda.getPersonajes().isEmpty()) {
                    boolean todosEnMismoGrupo = true;
                    Grupo grupo = celda.getPersonajes().get(0).getGrupo();

                    for (Personaje p : celda.getPersonajes()) {
                        if (p.getGrupo() == null || (grupo != null && !p.getGrupo().equals(grupo))) {
                            todosEnMismoGrupo = false;
                            break;
                        }
                    }

                    if (grupo != null && todosEnMismoGrupo) {
                        contenido += grupo.getNombre().charAt(0);
                    } else {
                        for (Personaje p : celda.getPersonajes()) {
                            contenido += p.getNombre().charAt(0);
                        }
                    }
                }

                if (celda != null && !celda.getConstrucciones().isEmpty()) {
                    String letraConstruccion = String.valueOf(Character.toUpperCase(
                        celda.getConstrucciones().get(0).getTipo().charAt(0)));
                    contenido += "," + letraConstruccion;
                }

                String finalContenido = String.format(" %-" + (ANCHO_CELDA - 1) + "s", contenido);
                sb.append("|").append(finalContenido);
            }
            sb.append("|\n");
        }

        for (int j = 0; j < columnas; j++) {
            sb.append("+").append("-".repeat(ANCHO_CELDA));
        }
        sb.append("+\n");

        return sb.toString();
    }

}
