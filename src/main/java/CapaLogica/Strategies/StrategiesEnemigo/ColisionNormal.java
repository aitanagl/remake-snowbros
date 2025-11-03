package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class ColisionNormal implements ComportamientoColision{

    @Override
    public void manejarColisionPlataforma(Enemigo enemigo, Plataforma p) {
        enemigo.setPosY(p.getPosY() - enemigo.getAlto());
    }
    
    @Override
    public void manejarColisionPared(Enemigo enemigo, Pared p) {
        float ajuste = (enemigo.getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        enemigo.setPosX(enemigo.getPosX() + ajuste);
    }
    
    @Override
    public void manejarColisionParedDestructible(Enemigo enemigo, ParedDestructible p) {
        manejarColisionPared(enemigo, p);
    }
    
    @Override
    public void manejarNoColisiones(Enemigo enemigo) {
        enemigo.setPosY(enemigo.getPosY() + 2); // Gravedad
    }
    
}
