package Juego.Nivel;

import Fabricas.FabricaEntidades;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import EntidadesJuego.Estructura.Plataforma;

public class GeneradorNivelClasico extends GeneradorNivel {
    protected final int cellSizePorDefecto=32;

    public GeneradorNivelClasico(){
    nivelActual=1;
    }
    @Override
    public Nivel crearNivel(int nroNivel, ModoDeJuego modo) {
        fabricaEntidades=FabricaEntidades.getfabricaentidades();
        System.out.println("Creando nivel " + nroNivel + " en GeneradorNivelClasico...");
        String ruta = modo.getRutaNivel(nroNivel);

        List<String> lineas = leerArchivo(ruta);
        System.out.println("Lineas leídas: " + lineas.size());
        if (lineas.isEmpty()) {
            System.err.println("No se pudieron leer las líneas del archivo: " + ruta);
        }

        int alto = lineas.size();
        int ancho = obtenerAnchoMaximo(lineas);
        System.out.println("Dimensiones: ancho=" + ancho + ", alto=" + alto);
        int anchoPantalla=ConstantesVistas.PANEL_ANCHO;
        int altoPantalla=ConstantesVistas.PANEL_ALTO;
        List<EntidadJuego> plataformaEntera = new ArrayList<>();

        int cellSize = Math.min(anchoPantalla /ancho,altoPantalla /alto);

        Nivel nivel = new Nivel(ancho, alto, cellSize, nroNivel);

        for (int y = 0; y < lineas.size(); y++) {
            String linea = lineas.get(y);
            String[] valores = linea.trim().split("\\s+");
            for (int x = 0; x < valores.length; x++) {
                try {
                    int tipo = Integer.parseInt(valores[x]);
                    float posX = x * cellSize;
                    float posY = y * cellSize;
                    
                    EntidadJuego entidad = null;
                    if(tipo!=0) {
                        entidad = crearEntidad(tipo, posX, posY);
                        if(tipo==2 || tipo==25) {
                            plataformaEntera = new ArrayList<>();
                        }
                        if(tipo==2 || tipo==3 || tipo==4 ||
                            tipo==25 || tipo==26 || tipo==27) {
                            plataformaEntera.add(entidad);
                            //System.out.println("contador largo plataforma: " + contLargoPlataforma);
                        }

                        if(tipo==4 || tipo==27) {
                            plataformaEntera.add(entidad);
                            for(EntidadJuego ent : plataformaEntera) {
                                Plataforma plataforma = (Plataforma) ent;
                                plataforma.setPlataformaEntera(plataformaEntera);
                            }
                        }
                    }
                    if (entidad != null) {
                        System.out.println("Entidad creada tipo " + tipo + " en (" + posX + ", " + posY + ")"+"ancho= "+entidad.getAncho() +"alto= "+entidad.getAlto());
                        List<EntidadJuego> existentes = nivel.obtenerMapeo().obtenerTodasLasEntidades();
                        if (!existentes.contains(entidad)) {
                            nivel.agregarEntidad(entidad);
                            entidad.agregarObserverMovimiento(nivel);
                        }
                        
                    }
                } catch (Exception e) {
                    System.err.println("Error parseando valor (" + x + "," + y + "): " + valores[x]);
                    e.printStackTrace();
                }
            }
        }

        System.out.println("Nivel creado: " + nivel);
        return nivel;
        }


        private List<String> leerArchivo(String ruta) {
        List<String> lineas = new ArrayList<>();

        try (InputStream is = getClass().getClassLoader().getResourceAsStream(ruta)) {
            if (is == null) {
                System.err.println("No se encontró el archivo en classpath: " + ruta);
                return lineas;
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (!linea.trim().isEmpty()) {
                        lineas.add(linea);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo: " + ruta);
            e.printStackTrace();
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
