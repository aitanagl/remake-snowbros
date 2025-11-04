package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class ColisionAtravesable implements ComportamientoColision {
    @Override
    public void manejarColisionPlataforma(Enemigo enemigo, Plataforma p) {
        // No hace nada, atraviesa plataformas
    }
    
    @Override
    public void manejarColisionPared(Enemigo enemigo, Pared p) {
        // No hace nada, atraviesa paredes
    }
    
    @Override
    public void manejarColisionParedDestructible(Enemigo enemigo, ParedDestructible p) {
        // No hace nada
    }
    
    @Override
    public void manejarNoColisiones(Enemigo enemigo) {
        // No aplica gravedad (vuela)
    }
}
