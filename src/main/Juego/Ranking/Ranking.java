package Juego.Ranking;

import java.io.*;
import java.util.*;

public class Ranking implements Serializable {
    private static final long serialVersionUID = 1L;
    private static Ranking instancia;

    private Map<String, List<PuntajeJugador>> rankingsPorModo;
    private static final int MAX_PUNTAJES = 5;
    private static final String ARCHIVO = "ranking.dat";

    private Ranking() {
        rankingsPorModo = new HashMap<>();
        rankingsPorModo.put("Clasico", new ArrayList<>());
        rankingsPorModo.put("Contrarreloj", new ArrayList<>());
        rankingsPorModo.put("Supervivencia", new ArrayList<>());
    }

    public static Ranking getInstancia() {
        if (instancia == null) {
            instancia = cargarDesdeArchivo();
        }
        return instancia;
    }

    // ✅ Solo verifica si califica
    public boolean calificaParaTop5(String modo, PuntajeJugador nuevo) {
        List<PuntajeJugador> lista = rankingsPorModo.getOrDefault(modo, new ArrayList<>());

        if (lista.size() < MAX_PUNTAJES) return true;

        long menor = lista.get(lista.size() - 1).getPuntaje();
        return nuevo.getPuntaje() > menor;
    }

    // ✅ Agrega y guarda de verdad
    public void agregarPuntaje(String modo, PuntajeJugador nuevo) {
        List<PuntajeJugador> lista = rankingsPorModo.getOrDefault(modo, new ArrayList<>());

        lista.add(nuevo);
        lista.sort((a, b) -> Long.compare(b.getPuntaje(), a.getPuntaje()));

        if (lista.size() > MAX_PUNTAJES)
            lista = lista.subList(0, MAX_PUNTAJES);

        rankingsPorModo.put(modo, lista);
        guardarEnArchivo();
    }

    public List<PuntajeJugador> obtenerRanking(String modo) {
        return rankingsPorModo.getOrDefault(modo, new ArrayList<>());
    }

    private static Ranking cargarDesdeArchivo() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (Ranking) ois.readObject();
        } catch (Exception e) {
            return new Ranking(); // si no hay archivo, crea uno nuevo
        }
    }

    private void guardarEnArchivo() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
