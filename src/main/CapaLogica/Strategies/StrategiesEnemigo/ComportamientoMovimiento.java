package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Personaje.Enemigo.Enemigo;

public interface ComportamientoMovimiento {
    void ejecutar(Enemigo enemigo);
    default boolean ignoraGravedad(){
        return false;
    }
    default boolean atraviesaPlataformas(){
        return false;
    }
    
}
