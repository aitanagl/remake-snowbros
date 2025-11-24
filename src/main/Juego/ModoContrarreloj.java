package Juego;

import java.util.HashMap;
import java.util.List;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;

public class ModoContrarreloj extends ModoDeJuego {
    protected int tiempoLimite;
    protected boolean tiempoAgotadoNotificado = false;

    public ModoContrarreloj(){
        tiempoLimite = 150; //2 min y medio
        fabrica = FabricaEntidades.getfabricaentidades();
        generadorNivel = new GeneradorNivelGeneral();
        nivelActual = 1;
        rutaNiveles = new HashMap<>();
        rutaNiveles.put(1, "resources/Niveles/NivelClasico1.txt");
        rutaNiveles.put(2, "resources/Niveles/NivelClasicoMoghera.txt");

        rutaNiveles.put(3, "resources/Niveles/NivelClasico2.txt");
        rutaNiveles.put(4, "resources/Niveles/NivelClasicoKamakichi.txt");

    }
    
    @Override
    public boolean debeAvanzarNivel() {
        return nivelActualRef != null &&  nivelActualRef.getEntidadesRestantes() == 0;
    }
    
    @Override
    public boolean debeTerminarPartida() {
        return Jugador.getInstance().getVidas() <= 0;
    }
    
    @Override
    public void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes) {
        if(entidadesRestantes == 0) {
            nivelActual++;
            notificarAvanceNivel();
        }
    }
    
    @Override
    public void onTiempoActualizado(int segundosTranscurridos) {
      // Verificar si el tiempo se agotó (solo una vez)
      if (segundosTranscurridos <= 0 && !tiempoAgotadoNotificado) {
          tiempoAgotadoNotificado = true;
          System.out.println("Tiempo agotado en ModoContrarreloj");
          if (Jugador.getInstance() != null) {
            Jugador.getInstance().morir();
          }
      }
    }
    
    @Override
    public void onPuntajeActualizado(int puntaje) {
        // No usa puntaje
    }
    
    @Override
    public Nivel cargarNivel(int i) {
        if(i != 0){
            Nivel nivel = generadorNivel.crearNivel(i, this);
            nivel.setGestorCondiciones(this);
            setNivelActual(nivel);
            return nivel;
        } else {
            throw new IllegalArgumentException("El numero de nivel no puede ser 0");
        }
    }
    
    public int getTiempoLimite() {
        return tiempoLimite;
    }
    
    public void reiniciarFlags() {
        tiempoAgotadoNotificado = false;
    }
  
    @Override
    public boolean verificarFin() {
        return debeTerminarPartida();
    }

    @Override
    public void iniciar(Nivel nivel) {}

    @Override
    public List<Enemigo> obtenerEnemigosNivelActual() {
        throw new UnsupportedOperationException("Unimplemented method 'obtenerEnemigosNivelActual'");
    }

    @Override
    public int getNivelInterno() {
        throw new UnsupportedOperationException("Unimplemented method 'getNivelInterno'");
    }
}