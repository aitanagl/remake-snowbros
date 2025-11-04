package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoConSalto implements ComportamientoMovimiento{
    private int contadorFrames=0;
    private int framesEntreSaltos;
    private float fuerzaSalto;
    public MovimientoConSalto(int framesEntreSaltos, float fuerzaSalto){
        this.framesEntreSaltos=framesEntreSaltos;
        this.fuerzaSalto=fuerzaSalto;
    }
    @Override
    public void ejecutar(Enemigo enemigo) {
        float velocidad=enemigo.getVelocidadMovimiento();
        float dx=(enemigo.getDireccionActual()==Direccion.DERECHA)?velocidad:-velocidad;
        enemigo.setPosX(enemigo.getPosX()+dx);

        contadorFrames++;
        if(contadorFrames>=framesEntreSaltos){
            enemigo.setPosY(enemigo.getPosY()-fuerzaSalto);
            contadorFrames=0;
        }
    }
    
}
