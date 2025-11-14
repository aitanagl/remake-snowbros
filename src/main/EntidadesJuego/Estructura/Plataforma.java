package EntidadesJuego.Estructura;

import java.util.List;

import CapaLogica.ClaveSkinEntidad;

import java.awt.Rectangle;
import java.util.ArrayList;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Juego.EntidadJuego;

public class Plataforma extends Estructura {
    protected List<EntidadJuego> listaPlataformaEntera;

    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();

        listaPlataformaEntera = new ArrayList<>();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void actualizar() {
    }

    public boolean esResbaladiza() {
        return false;
    }

    public void aplicarEfecto(Jugador j) {
        j.setEnSuelo(true);
        j.setEnPlataformaResbaladiza(false);
        j.setVelocidadMovimiento(j.getVelocidadMovimientoBase());
        
        if(j.getClaveSkinActual().equals(ClaveSkinEntidad.CAYENDO))
        j.spriteAutomatico(ClaveSkinEntidad.QUIETO);
        soportaEntidades = true;
    }

    public float getLargoReal() {
        EntidadJuego primero, ultimo;
        primero = listaPlataformaEntera.getFirst();
        ultimo = listaPlataformaEntera.getLast();

        float resultado = ((ultimo.getPosX() + ultimo.getSpriteActual().getWidth()) - primero.getPosX());
        
        return resultado;
    }

    public void setPlataformaEntera(List<EntidadJuego> lista) {
        listaPlataformaEntera = lista;
    }

    public List<EntidadJuego> getPlataformaEntera() {
        return listaPlataformaEntera;
    }
    
    public float getLimiteRealDerecha() {
       // System.out.println("me piden el lim real derecha.. " + listaPlataformaEntera.getFirst().getPosX());
        return (listaPlataformaEntera.getLast().getPosX() + listaPlataformaEntera.getLast().getSpriteActual().getWidth());
    }

    public float getLimiteRealIzquierda() {
        //System.out.println("me piden el lim real derecha.. " + listaPlataformaEntera.getLast().getPosX() + listaPlataformaEntera.getLast().getSpriteActual().getWidth());
        return (listaPlataformaEntera.getFirst().getPosX());
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
}