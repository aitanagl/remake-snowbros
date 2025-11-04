package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;

public class MovimientoLibre implements ComportamientoMovimiento {

    @Override
    public void ejecutar(Enemigo enemigo) {
        Jugador jugador = Jugador.getInstance();
        if (jugador == null) return;
        
        // Moverse directamente hacia el jugador (ignora obstáculos)
        float velocidad = enemigo.getVelocidadMovimiento();
        float dx = jugador.getPosX() - enemigo.getPosX();
        float dy = jugador.getPosY() - enemigo.getPosY();
        float distancia = (float) Math.sqrt(dx * dx + dy * dy);
        
        if (distancia > 0) {
            enemigo.setPosX(enemigo.getPosX() + (dx / distancia) * velocidad);
            enemigo.setPosY(enemigo.getPosY() + (dy / distancia) * velocidad);
        }
    }
    public boolean ignoraGravedad(){
        return true;
    }
    public boolean atraviesaPlataformas(){
        return true;
    }
}
