package Juego.Nivel;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import EntidadesJuego.Estructura.Plataforma;
import Fabricas.FabricaEntidades;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;

public class GeneradorNivelGeneral extends GeneradorNivel {
    protected final int cellSizePorDefecto=32;
    protected List<Integer> mapeoSwitchExtremosDerecho;
    protected List<Integer> mapeoSwitchPlataforma;
    protected List<Integer> mapeoSwitchExtremosIzquierda;

    public GeneradorNivelGeneral(){
        inicializarMapeosSwitchParaAgruparPlataformas();
        nivelActual=1;
    }

    @Override
    public Nivel crearNivel(int nroNivel, ModoDeJuego modo) {
        fabricaEntidades=FabricaEntidades.getfabricaentidades();
        System.out.println("Creando nivel " + nroNivel + " en GeneradorNivel... ");
        String ruta = modo.getRutaNivel(nroNivel);

        List<String> lineas = leerArchivo(ruta);
        System.out.println("Lineas leídas: " + lineas.size());
        if (lineas.isEmpty()) {
            System.err.println("No se pudieron leer las líneas del archivo: " + ruta);
        }

        int alto = lineas.size();
        int ancho = obtenerAnchoMaximo(lineas);
        System.out.println("Dimensiones: ancho = " + ancho + ", alto = " + alto);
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
                        if(mapeoSwitchExtremosIzquierda.contains(tipo)) {
                            plataformaEntera = new ArrayList<>();
                        }
                        if(mapeoSwitchPlataforma.contains(tipo)) {
                            plataformaEntera.add(entidad);
                        }

                        if(mapeoSwitchExtremosDerecho.contains(tipo)) {
                            plataformaEntera.add(entidad);
                            for(EntidadJuego ent : plataformaEntera) {
                                Plataforma plataforma = (Plataforma) ent;
                                plataforma.setPlataformaEntera(plataformaEntera);
                            }
                        }
                    }
                    if (entidad != null) {
                        List<EntidadJuego> existentes = nivel.obtenerMapeo().obtenerTodasLasEntidades();
                        if (!existentes.contains(entidad)) {
                            nivel.agregarEntidad(entidad);
                            entidad.setEntornoMovimiento(nivel);
                            entidad.setDisparoListener(nivel); //solo afecta a enemigos que disparan
                            entidad.agregarObserverMovimiento(nivel);
                        }
                        
                    }
                } catch (Exception e) {
                    System.err.println("Error parseando valor (" + x + "," + y + "): " + valores[x]);
                    e.printStackTrace();
                }
            }
        }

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
  

    private void inicializarMapeosSwitchParaAgruparPlataformas() {
        mapeoSwitchExtremosIzquierda = new ArrayList<>();
        mapeoSwitchPlataforma = new ArrayList<>();
        mapeoSwitchExtremosDerecho = new ArrayList<>();

        mapeoSwitchExtremosIzquierda.add(2);
        mapeoSwitchExtremosIzquierda.add(25);
        mapeoSwitchExtremosIzquierda.add(38);
        mapeoSwitchExtremosIzquierda.add(40);

        mapeoSwitchExtremosDerecho.add(4);
        mapeoSwitchExtremosDerecho.add(39);
        mapeoSwitchExtremosDerecho.add(27);
        mapeoSwitchExtremosDerecho.add(42);
        
        mapeoSwitchPlataforma.add(2);
        mapeoSwitchPlataforma.add(3);
        mapeoSwitchPlataforma.add(4);
        mapeoSwitchPlataforma.add(25);
        mapeoSwitchPlataforma.add(26);
        mapeoSwitchPlataforma.add(27);
        mapeoSwitchPlataforma.add(28);
        mapeoSwitchPlataforma.add(29);
        mapeoSwitchPlataforma.add(30);
        mapeoSwitchPlataforma.add(31);
        mapeoSwitchPlataforma.add(32);
        mapeoSwitchPlataforma.add(33);
        mapeoSwitchPlataforma.add(34);
        mapeoSwitchPlataforma.add(35);
        mapeoSwitchPlataforma.add(36);
        mapeoSwitchPlataforma.add(37);
        mapeoSwitchPlataforma.add(38);
        mapeoSwitchPlataforma.add(39);
        mapeoSwitchPlataforma.add(40);
        mapeoSwitchPlataforma.add(41);
        mapeoSwitchPlataforma.add(42);
    }
}
