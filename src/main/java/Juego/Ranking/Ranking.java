package Juego.Ranking;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import Juego.ModoDeJuego;

public class Ranking {
  protected List<PuntajeJugador> top5;
  private static final String ARCHIVO_RANKING = "ranking.json";
  private static Ranking instancia;

  public Ranking(){
    this.top5 = new ArrayList<>();
    cargarRanking();
  }

  public static Ranking getInstance() {
    if (instancia == null) {
      instancia = new Ranking();
    }
    return instancia;
  }

  public void agregarPuntaje(long puntaje, ModoDeJuego modoDeJuego, String nombreJugador){
    if(top5.size() < 5 || puntaje > top5.getLast().getPuntaje()){
      PuntajeJugador nuevoPuntaje = new PuntajeJugador(modoDeJuego, puntaje);
      nuevoPuntaje.setNombre(nombreJugador);
      agregarNuevoPuntaje(nuevoPuntaje);
      guardarRanking();
    }
  }

  private void agregarNuevoPuntaje(PuntajeJugador nuevoPuntaje){
    top5.add(nuevoPuntaje);
    top5.sort((p1, p2) -> Long.compare(p2.getPuntaje(), p1.getPuntaje()));
    if(top5.size() > 5){
      top5.remove(top5.getLast());
    }
    actualizarPosiciones();
  }

  private void actualizarPosiciones() {
    for(int i = 0; i < top5.size(); i++){
      top5.get(i).setPosicion(i + 1);
    }
  }

  public List<PuntajeJugador> getTop5() {
    return new ArrayList<>(top5);
  }

  // PERSISTENCIA
  private void guardarRanking() {
    try {
      Gson gson = new Gson();
      String json = gson.toJson(top5);
      FileWriter writer = new FileWriter(ARCHIVO_RANKING);
      writer.write(json);
      writer.close();
    } catch (IOException e) {
      System.err.println("Error al guardar ranking: " + e.getMessage());
    }
  }

  private void cargarRanking() {
    File archivo = new File(ARCHIVO_RANKING);
    if (archivo.exists()) {
      try {
        Gson gson = new Gson();
        FileReader reader = new FileReader(ARCHIVO_RANKING);
        top5 = gson.fromJson(reader, new TypeToken<List<PuntajeJugador>>(){}.getType());
        reader.close();
        if (top5 == null) {
          top5 = new ArrayList<>();
        }
        actualizarPosiciones();
      } catch (IOException e) {
        System.err.println("Error al cargar ranking: " + e.getMessage());
        top5 = new ArrayList<>();
      }
    } else {
      top5 = new ArrayList<>();
    }
  }
}