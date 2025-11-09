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

/**
 * Generador de niveles para el modo Contrarreloj.
 * Esta clase es estructuralmente idéntica al GeneradorNivelClasico,
 * pero permite separar la lógica de generación si se necesita en el futuro.
 */
public class GeneradorNivelContrarreloj extends GeneradorNivel {
    protected final int cellSizePorDefecto=32;

    public GeneradorNivelContrarreloj(){
        nivelActual=1;
    }
    
    @Override
    public Nivel crearNivel(int nroNivel, ModoDeJuego modo) {
        fabricaEntidades=FabricaEntidades.getfabricaentidades();
        // Mensaje actualizado para reflejar esta clase
        System.out.println("Creando nivel " + nroNivel + " en GeneradorNivelContrarreloj...");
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
                        // crearEntidad está heredado de GeneradorNivel
                        entidad = crearEntidad(tipo, posX, posY); 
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