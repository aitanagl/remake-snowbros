package Juego.Nivel;

import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GeneradorNivelClasico extends GeneradorNivel {
  protected final int cellSizePorDefecto=32;

  public GeneradorNivelClasico(ModoDeJuego modo, FabricaEntidades fabrica){
    modoJuego=modo;
    nivelActual=modoJuego.getNumeroNivelActual();
    entidad=fabrica;

  }
  @Override
  public Nivel crearNivel(int nroNivel, ModoDeJuego modo) {
    String ruta=modo.getRutaNivel(nroNivel);
    nivelActual=nroNivel;
    List<String> lineas= leerArchivo(ruta);
    int alto=lineas.size();
    int ancho=obtenerAnchoMaximo(lineas);

    Nivel nivel=new Nivel(ancho, alto, cellSizePorDefecto, nroNivel); 

    // Parsear cada línea y crear entidades
        for (int y = 0; y < lineas.size(); y++) {
            String linea = lineas.get(y);
            String[] valores = linea.trim().split("\\s+");
            
            for (int x = 0; x < valores.length; x++) {
                try {
                    int tipo = Integer.parseInt(valores[x]);
                    // Convertir coordenadas de grid a posición en píxeles
                    //float[] pos = new float[]{x * cellSizePorDefecto, y * cellSizePorDefecto};
                    x = x * cellSizePorDefecto;
                    y = y * cellSizePorDefecto;
                    EntidadJuego entidad = crearEntidad(tipo, x, y);
                    
                    if (entidad != null) {
                        nivel.agregarEntidad(entidad);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Error parseando valor en (" + x + "," + y + "): " + valores[x]);
                }
            }
        }
    return nivel;
  }
  private List<String> leerArchivo(String ruta) {
    List<String> lineas = new ArrayList<>();
        
    try{
      BufferedReader br = new BufferedReader(new FileReader(ruta));
      String linea;
      while ((linea = br.readLine()) != null) {
        if (!linea.trim().isEmpty()) {
          lineas.add(linea);
        }
      }
    }
    catch(IOException e) {
      System.err.println("IOException sucedio");
    }    
    return lineas;
  }

  private int obtenerAnchoMaximo(List<String> lineas){
    int maxAncho = 0;
    for (String linea : lineas) {
      int ancho = linea.trim().split("\\s+").length;
      if (ancho > maxAncho) {
        maxAncho = ancho;
      }
    }
    return maxAncho;
  }
  

  
}
