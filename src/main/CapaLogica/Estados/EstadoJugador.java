package CapaLogica.Estados;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Juego.Nivel.DisparoListener;

public abstract class EstadoJugador{
    protected final Jugador jugador=Jugador.getInstance();
    
    public abstract void caminar(Direccion dire);
    public abstract void disparar(DisparoListener disparoListener);
    public abstract void entrar(); //seteos de cambio de estado
    public abstract void salir();
    public abstract void saltar();
    public abstract void actualizar();
    public abstract void recibirDaño();
    public abstract void bailar();
}