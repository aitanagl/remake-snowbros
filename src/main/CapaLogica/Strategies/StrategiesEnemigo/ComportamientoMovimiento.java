package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Personaje.Enemigo.Enemigo;

public interface ComportamientoMovimiento {
    public void ejecutar(Enemigo e,float deltaTime);
}
