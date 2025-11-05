package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoBola extends EstadoEnemigo {
    public EstadoBola(){
        
    }
    @Override
    public void entrar() {
        miEnemigo.spriteAutomatico(ClaveSkinEntidad.CONGELADO);
    }

    @Override
    public void salir() {
        
    }

    @Override
    public void saltar() {
       
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        
    }

    @Override
    public void impactarJugador(Jugador j) {
 
    }

    @Override
    public void aumentarNieve(int fuerza) {
  
    }


    @Override
    public void actualizar() {
   
    }



    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
       
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {

    }


    @Override
    public void colisionarCon(Plataforma p) {
      
    }

    @Override
    public void colisionarCon(Pared p) {
       
    }

    @Override
    public void colisionarCon(Jugador j) {
    
    }

    @Override
    public void colisionarCon(ParedDestructible p) {

    }

    @Override
    public void noHayColisiones() {
      
    }
    
}
