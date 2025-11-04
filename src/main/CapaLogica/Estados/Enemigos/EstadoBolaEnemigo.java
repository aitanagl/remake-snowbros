package CapaLogica.Estados.Enemigos;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;
import CapaLogica.ClaveSkinEntidad;

public class EstadoBolaEnemigo extends EstadoEnemigo {
    private float velocidadRodando;
    private Direccion direccionRodando;
    private boolean enMovimiento;
    private int contadorEnemigosDestruidos;
    private boolean tocoPiso; // Para detectar cuando deja de caer
    public EstadoBolaEnemigo(){
        super();
    }

    @Override
    public void entrar() {
        miEnemigo.setClave(ClaveSkinEntidad.CONGELADO);
        //revisar
        miEnemigo.setSpriteActual(miEnemigo.getFabricaSprites().roperoBolaDeNieve(miEnemigo.getDireccionActual(), miEnemigo.getClaveSkinActual()));
        velocidadRodando = 0;
        enMovimiento = false;
        contadorEnemigosDestruidos = 0;
        tocoPiso = false;
    }

    @Override
    public void salir() {
        miEnemigo.morir();
    }
    @Override
    public void actualizar() {
        if (enMovimiento) {
            mover();
            aplicarFriccion();
            
            // Si se detuvo completamente después de tocar el piso, morir
            if (tocoPiso && velocidadRodando < 0.5f) {
                miEnemigo.morir();
            }
        }      
    }
    @Override
    public void saltar() {}
    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {}

  

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(miEnemigo);
    }

    @Override
    public void noHayColisiones() {
        miEnemigo.setPosY(miEnemigo.getPosY() + 5); // Cae más rápido
        tocoPiso = false; // Está en el aire
    }

    @Override
    public void patrullar() {}

    @Override
    public void perseguir() {}

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        otroEnemigo.colisionarCon(miEnemigo); //enemigo verifica si estoy en estado bola para morir
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        b.desaparecer();
    }

   
    @Override
    public void colisionarCon(Plataforma p) {
       // Aterrizó en una plataforma
        miEnemigo.setPosY(p.getPosY() - miEnemigo.getAlto());
        tocoPiso = true;
        
        // Si no está en movimiento y ya tocó el piso, morir
        if (!enMovimiento) {
            System.out.println("Bola aterrizó sin movimiento - destruyendo");
            miEnemigo.morir();
        }
    }

    @Override
    public void colisionarCon(Pared p) {
        if (enMovimiento) {
            // Rebotar en la pared (cambiar dirección)
            direccionRodando = (direccionRodando == Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;
            velocidadRodando *= 0.7f;
        }
    }

    @Override
    public void colisionarCon(Jugador j) {
         if (!enMovimiento) {
            // Determinar dirección del empuje según posición del jugador
            Direccion direccionEmpuje;
            if (j.getPosX() < miEnemigo.getPosX()) {
                direccionEmpuje = Direccion.DERECHA;
            } else {
                direccionEmpuje = Direccion.IZQUIERDA;
            }
            
            // Empujar con velocidad inicial alta
            recibirEmpuje(8.0f, direccionEmpuje);
        }
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        p.desaparecer();
    }
    private void mover(){
        float dx = (direccionRodando == Direccion.DERECHA) ? velocidadRodando : -velocidadRodando;
        miEnemigo.setPosX(miEnemigo.getPosX() + dx);
        miEnemigo.notificarObserverMovimiento();
    }
    private void aplicarFriccion(){
        // Reducir velocidad gradualmente
        velocidadRodando *= 0.98f;
        
        if (velocidadRodando < 0.1f) {
            velocidadRodando = 0;
            enMovimiento = false;
        }
    }
    //lo llama jugador cuando dispara
    public void recibirEmpuje(float velocidad, Direccion direccion) {
        this.velocidadRodando = velocidad;
        this.direccionRodando = direccion;
        this.enMovimiento = true;
        
        miEnemigo.setClave(ClaveSkinEntidad.RODANDO);
    }
    
}
