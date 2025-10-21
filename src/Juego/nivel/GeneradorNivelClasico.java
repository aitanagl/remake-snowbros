package Juego.Nivel;

import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GeneradorNivelClasico extends GeneradorNivel {
  protected final int cellSizePorDefecto=32;

  public GeneradorNivelClasico(){
    nivelActual=1;

  }
  @Override
  public Nivel crearNivel(int nroNivel, ModoDeJuego modo) {
    String ruta="Niveles/PrimerNivelClasico.txt"; //modo.getRuta()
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
            
            for (int x = 0; x < valores.length; x++) {
                try {
                    int tipo = Integer.parseInt(valores[x]);
                    // Convertir coordenadas de grid a posición en píxeles
                    //float[] pos = new float[]{x * cellSizePorDefecto, y * cellSizePorDefecto};
                    int px = x * cellSizePorDefecto;
                    int py = y * cellSizePorDefecto;
                    EntidadJuego entidad = crearEntidad(tipo, px, py);
                    
                    if (entidad != null) {
                        nivel.agregarEntidad(entidad);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Error parseando valor en (" + x + "," + y + "): " + valores[x]);
                }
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
      try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
        String linea;
        while ((linea = br.readLine()) != null) {
          if (!linea.trim().isEmpty()) {
            lineas.add(linea);
          }
        }
      }
    }
    catch(IOException e) {
      System.err.println("IOException sucedio");
    }    
    return lineas;
  }

/*public List<EntidadLogica> leerArchivo(String rutaArchivo) {
    FabricaEntidades fabricaEntidades = FabricaEntidades.getfabricaentidades();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                String tipo = partes[0];

                switch (tipo) {
                    case "Plataforma":
                        // Plataforma,x,y,ancho,alto
                        float x = Float.parseFloat(partes[1]);
                        float y = Float.parseFloat(partes[2]);
                        float ancho = Float.parseFloat(partes[3]);
                        float alto = Float.parseFloat(partes[4]);
                        Plataforma plataforma = fabricaEntidades.crearPlataforma(x, y, ancho, alto);
                        fabricaEntidades.agregar(plataforma);
                        break;

                    case "DemonioRojo":
                        x = Float.parseFloat(partes[1]);
                        y = Float.parseFloat(partes[2]);
                        DemonioRojo demonio = fabricaEntidades.crearDemonioRojo(x, y);
                        entidades.add(demonio);
                        break;

                    case "TrollAmarillo":
                        x = Float.parseFloat(partes[1]);
                        y = Float.parseFloat(partes[2]);
                        TrollAmarillo troll = fabricaEntidades.crearTrollAmarillo(x, y);
                        entidades.add(troll);
                        break;

                    case "Jugador":
                        x = Float.parseFloat(partes[1]);
                        y = Float.parseFloat(partes[2]);
                        Jugador jugador = fabricaEntidades.crearJugador(x, y);
                        entidades.add(jugador);
                        break;

                    default:
                        System.out.println("Tipo desconocido: " + tipo);
                        break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return entidades;
    }
*/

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
