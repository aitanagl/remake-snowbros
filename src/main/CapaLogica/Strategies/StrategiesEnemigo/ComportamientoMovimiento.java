package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaLimite;
import EntidadesJuego.Estructura.PlataformaMovilLimite;
import EntidadesJuego.Estructura.PlataformaQuebradizaLimite;
import EntidadesJuego.Estructura.PlataformaResbaladizaLimite;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public interface ComportamientoMovimiento {
    public void ejecutar(Enemigo e,float deltaTime);

    public void colisionarCon(Plataforma plataforma, Enemigo enemigo);
    
    public void colisionarCon(PlataformaLimite p, Enemigo enemigo);

    public void colisionarCon(PlataformaMovilLimite p, Enemigo enemigo);

    public void colisionarCon(PlataformaQuebradizaLimite p, Enemigo enemigo);

    public void colisionarCon(PlataformaResbaladizaLimite p, Enemigo enemigo);
}
