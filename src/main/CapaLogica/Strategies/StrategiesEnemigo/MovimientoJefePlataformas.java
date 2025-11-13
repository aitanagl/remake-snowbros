package CapaLogica.Strategies.StrategiesEnemigo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoJefePlataformas implements ComportamientoMovimiento {
    private List<Plataforma> plataformasDisponibles;
    private Plataforma plataformaActual;
    private Plataforma plataformaObjetivo;
    private int indicePlataformaActual;
    private boolean moviendoArriba;
    
    // Parámetros de movimiento
    private float velocidadSalto;
    private float velocidadHorizontal;
    private boolean enTransicion;
    private float tiempoEnPlataforma;
    private float tiempoEsperaEnPlataforma;
    
    public MovimientoJefePlataformas() {
        this.plataformasDisponibles = new ArrayList<>();
        this.indicePlataformaActual = 0;
        this.moviendoArriba = true;
        this.velocidadSalto = 3.0f;
        this.velocidadHorizontal = 1.5f;
        this.enTransicion = false;
        this.tiempoEnPlataforma = 0;
        this.tiempoEsperaEnPlataforma = 60; // 60 frames (~1 segundo)
    }
    
    /**
     * Configura las plataformas disponibles para el salto
     * IMPORTANTE: Llamar este método al inicio del nivel
     */
    public void configurarPlataformas(List<Plataforma> plataformas) {
        if (plataformas == null || plataformas.isEmpty()) {
            System.err.println("No hay plataformas para configurar");
            return;
        }
        
        // Ordenar plataformas de arriba hacia abajo (menor Y = más arriba)
        plataformasDisponibles.clear();
        plataformasDisponibles.addAll(plataformas);
        Collections.sort(plataformasDisponibles, new Comparator<Plataforma>() {
            @Override
            public int compare(Plataforma p1, Plataforma p2) {
                return Float.compare(p1.getPosY(), p2.getPosY());
            }
        });
        
        System.out.println("Configuradas" + plataformasDisponibles.size() + " plataformas");
        for (int i = 0; i < plataformasDisponibles.size(); i++) {
            Plataforma p = plataformasDisponibles.get(i);
            System.out.println("   Plataforma " + i + ": Y=" + p.getPosY());
        }
    }
    
    @Override
    public void ejecutar(Enemigo enemigo) {
        if (plataformasDisponibles.isEmpty()) {
            return;
        }
        
        // Primera vez: posicionar en la plataforma más cercana
        if (plataformaActual == null) {
            inicializarPosicion(enemigo);
            return;
        }
        
        // Si está en transición (saltando)
        if (enTransicion) {
            ejecutarSalto(enemigo);
        } else {
            // Esperando en la plataforma
            tiempoEnPlataforma++;
            
            if (tiempoEnPlataforma >= tiempoEsperaEnPlataforma) {
                iniciarSalto();
            } else {
                // Movimiento horizontal suave mientras espera
                moverHorizontalmente(enemigo);
            }
        }
    }
    
    /**
     * Posiciona al enemigo en la plataforma más cercana
     */
    private void inicializarPosicion(Enemigo enemigo) {
        // Encontrar la plataforma más cercana
        Plataforma masCercana = plataformasDisponibles.get(0);
        float distanciaMinima = Math.abs(enemigo.getPosY() - masCercana.getPosY());
        indicePlataformaActual = 0;
        
        for (int i = 1; i < plataformasDisponibles.size(); i++) {
            Plataforma p = plataformasDisponibles.get(i);
            float distancia = Math.abs(enemigo.getPosY() - p.getPosY());
            if (distancia < distanciaMinima) {
                distanciaMinima = distancia;
                masCercana = p;
                indicePlataformaActual = i;
            }
        }
        
        plataformaActual = masCercana;
        posicionarEnPlataforma(enemigo, plataformaActual);
        
        System.out.println("Jefe inicializado en plataforma" + indicePlataformaActual);
    }
    
    /**
     * Posiciona al enemigo encima de una plataforma
     */
    private void posicionarEnPlataforma(Enemigo enemigo, Plataforma plataforma) {
        // Centrar horizontalmente en la plataforma
        float centroX = plataforma.getPosX() + (plataforma.getAncho() / 2) - (enemigo.getAncho() / 2);
        
        // Posicionar justo encima de la plataforma
        float posY = plataforma.getPosY() - enemigo.getAlto();
        
        enemigo.setPosX(centroX);
        enemigo.setPosY(posY);
        enemigo.setEnSuelo(true);
        enemigo.actualizarHitbox();
    }
    
    /**
     * Inicia el salto hacia la siguiente plataforma
     */
    private void iniciarSalto() {
        // Determinar siguiente plataforma
        if (moviendoArriba) {
            indicePlataformaActual--;
            if (indicePlataformaActual < 0) {
                indicePlataformaActual = 1;
                moviendoArriba = false;
            }
        } else {
            indicePlataformaActual++;
            if (indicePlataformaActual >= plataformasDisponibles.size()) {
                indicePlataformaActual = plataformasDisponibles.size() - 2;
                moviendoArriba = true;
            }
        }
        
        plataformaObjetivo = plataformasDisponibles.get(indicePlataformaActual);
        enTransicion = true;
        tiempoEnPlataforma = 0;
        
        System.out.println("Saltando a plataforma" + indicePlataformaActual);
    }
    
    /**
     * Ejecuta el movimiento de salto
     */
    private void ejecutarSalto(Enemigo enemigo) {
        if (plataformaObjetivo == null) {
            enTransicion = false;
            return;
        }
        
        float targetY = plataformaObjetivo.getPosY() - enemigo.getAlto();
        float targetX = plataformaObjetivo.getPosX() + (plataformaObjetivo.getAncho() / 2) - (enemigo.getAncho() / 2);
        
        float currentY = enemigo.getPosY();
        float currentX = enemigo.getPosX();
        
        // Movimiento vertical
        float diffY = targetY - currentY;
        if (Math.abs(diffY) > velocidadSalto) {
            if (diffY < 0) {
                enemigo.setPosY(currentY - velocidadSalto);  // Subir
            } else {
                enemigo.setPosY(currentY + velocidadSalto);  // Bajar
            }
        } else {
            enemigo.setPosY(targetY);
        }
        
        // Movimiento horizontal
        float diffX = targetX - currentX;
        if (Math.abs(diffX) > velocidadHorizontal) {
            if (diffX < 0) {
                enemigo.setPosX(currentX - velocidadHorizontal);
                enemigo.setDireccionActual(Direccion.IZQUIERDA);
            } else {
                enemigo.setPosX(currentX + velocidadHorizontal);
                enemigo.setDireccionActual(Direccion.DERECHA);
            }
        } else {
            enemigo.setPosX(targetX);
        }
        
        // Verificar si llegó a la plataforma objetivo
        if (Math.abs(diffY) <= velocidadSalto && Math.abs(diffX) <= velocidadHorizontal) {
            plataformaActual = plataformaObjetivo;
            plataformaObjetivo = null;
            enTransicion = false;
            enemigo.setEnSuelo(true);
            System.out.println("Llegó a plataforma" + indicePlataformaActual);
        }
        
        enemigo.actualizarHitbox();
        enemigo.notificarObserverMovimiento();
    }
    
    /**
     * Movimiento horizontal suave mientras espera en la plataforma
     */
    private void moverHorizontalmente(Enemigo enemigo) {
        if (plataformaActual == null) return;
        
        float limiteIzq = plataformaActual.getPosX();
        float limiteDer = plataformaActual.getPosX() + plataformaActual.getAncho() - enemigo.getAncho();
        
        float nuevaX = enemigo.getPosX();
        
        if (enemigo.getDireccionActual() == Direccion.DERECHA) {
            nuevaX += velocidadHorizontal * 0.5f;
            if (nuevaX >= limiteDer) {
                nuevaX = limiteDer;
                enemigo.setDireccionActual(Direccion.IZQUIERDA);
            }
        } else {
            nuevaX -= velocidadHorizontal * 0.5f;
            if (nuevaX <= limiteIzq) {
                nuevaX = limiteIzq;
                enemigo.setDireccionActual(Direccion.DERECHA);
            }
        }
        
        enemigo.setPosX(nuevaX);
        enemigo.actualizarHitbox();
        enemigo.notificarObserverMovimiento();
    }
    
    // Getters y Setters
    public void setVelocidadSalto(float velocidad) {
        this.velocidadSalto = velocidad;
    }
    
    public void setVelocidadHorizontal(float velocidad) {
        this.velocidadHorizontal = velocidad;
    }
    
    public void setTiempoEsperaEnPlataforma(float frames) {
        this.tiempoEsperaEnPlataforma = frames;
    }
    
    public List<Plataforma> getPlataformasDisponibles() {
        return plataformasDisponibles;
    }
    
    public Plataforma getPlataformaActual() {
        return plataformaActual;
    }
    
    public boolean isEnTransicion() {
        return enTransicion;
    }
}
