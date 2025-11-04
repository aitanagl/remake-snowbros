package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public interface ComportamientoColision {
    void manejarColisionPlataforma(Enemigo enemigo, Plataforma p);
    void manejarColisionPared(Enemigo enemigo, Pared pared);
    void manejarColisionParedDestructible(Enemigo enemigo, ParedDestructible pared);
    void manejarNoColisiones(Enemigo enemigo);
}
