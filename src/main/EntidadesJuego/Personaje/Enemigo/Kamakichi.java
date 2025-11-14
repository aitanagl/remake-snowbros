package EntidadesJuego.Personaje.Enemigo;

import Fabricas.FabricaEntidades;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Juego.Nivel.DisparoListener;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoJefeEnemigo;
import EntidadesJuego.Proyectil.Bomba;

public class Kamakichi extends Jefe {
    protected Sprite spriteActual;
    protected boolean disparando;
    protected FabricaEntidades fabricaEntidades;
    protected static final int fuerzaBomba = 2;
    protected DisparoListener disparoListener;
    protected static final float coolDownDisparo = 7; // 7 segundos entre disparos
    protected float tiempoDesdeQueDisparo;
    
    // Control de flotación
    private float velocidadFlotacion = 1.5f;
    private float rangoFlotacion = 100f;
    private float posYInicial;
    private boolean subiendo = true;
    
    // Control de derrota/descenso
    private boolean derrotado = false;
    private float velocidadDescenso = 3.0f;
    private static final int HITS_PARA_DERROTA = 30;

    public Kamakichi(float[] posiciones) {
        super(posiciones);
        System.out.println("new kamakichi");

        fabricaEntidades=FabricaEntidades.getfabricaentidades();
        this.estado = new EstadoJefeEnemigo();
        spriteActual = fabricasprites.crearKamakichi();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho/2;
        posY -= alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);

        tiempoDesdeQueDisparo = 0;
        disparando = false;

        notificarObserverGrafico();

        System.out.println("Sprite Kamakichi cargado: " + spriteActual.toString());
        System.out.println("W=" + ancho + " H=" + alto);

    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoKamakichi(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);

        notificarObserverGrafico();
    }

    public void disparar(){
        if(!disparando){
            spriteAutomatico(ClaveSkinEntidad.DISPARANDO);
            Bomba proyectil = dispararBomba();
            float ajuste = getDireccionActual() == Direccion.DERECHA ? getAncho() : -proyectil.getAncho();
            // Posicionar bomba en el centro del Kamakichi
            proyectil.setPosX(getPosX() + getAncho()/2 - proyectil.getAncho()/2);
            proyectil.setPosY(getPosY() + getAlto()/2);
            
            if (disparoListener != null) {
                disparoListener.onDisparoCreado(proyectil);
            }
            notificarObserverGrafico();
        }
    }

    private Bomba dispararBomba(){
        disparando=true;
        Bomba bomba = fabricaEntidades.crearBomba(posX, posY, direccionActual, fuerzaBomba);
        return bomba;
    }

    //estoy casi segura q esto esta mal pensado y encima no tengo lo sprites ups
   /*  public void actualizar(){
        if(contadorNieve >= resistencia && claveSkinActual != ClaveSkinEntidad.CONGELADO){
            System.out.println("Kamakichi congelado");
            contadorNieve = 0;
            claveSkinActual = ClaveSkinEntidad.CONGELADO;
            spriteActual = fabricasprites.roperoKamakichi(direccionActual, claveSkinActual);
            ancho = spriteActual.getWidth();
            alto = spriteActual.getHeight();
            posX -= ancho/2;
            posY -= alto/2;
            hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        }
        if(contadorNieve >= resistenciaFase2 && claveSkinActual == ClaveSkinEntidad.CONGELADO){
            System.out.println("Kamakichi se va");
            claveSkinActual = ClaveSkinEntidad.APARECIENDO;
            spriteActual = fabricasprites.roperoKamakichi(direccionActual, claveSkinActual);
            ancho = spriteActual.getWidth();
            alto = spriteActual.getHeight();
            posX -= ancho/2;
            posY -= alto/2;
            hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        }
    }*/

    public void actualizar(){
    // Verificar estados de congelamiento
        verificarEstadoCongelado();
        
        if (contadorNieve <= HITS_PARA_DERROTA && !derrotado) {
            return;
        }
        
        // Actualizar movimiento de flotación
        actualizarFlotacion();
        
        // Actualizar estado y cooldown de disparo
        estado.actualizar();
        
        if (disparando) {
            tiempoDesdeQueDisparo += 0.016f;
        }
        
        if (tiempoDesdeQueDisparo >= coolDownDisparo) {
            tiempoDesdeQueDisparo = 0;
            disparando = false;
            spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
        
        // Actualizar hitbox
        this.actualizarHitbox();
    }
    
    private void verificarEstadoCongelado() {
        if (contadorNieve >= resistencia && claveSkinActual != ClaveSkinEntidad.CONGELADO) {
            System.out.println("Kamakichi congelado");
            contadorNieve = 0;
            claveSkinActual = ClaveSkinEntidad.CONGELADO;
            spriteAutomatico(claveSkinActual);
            notificarObserverGrafico();
        }
        
        if (contadorNieve >= resistenciaFase2 && claveSkinActual == ClaveSkinEntidad.CONGELADO) {
            System.out.println("Kamakichi se va");
            posYInicial = posY; // Reiniciar posición de flotación
            claveSkinActual = ClaveSkinEntidad.APARECIENDO;
            spriteAutomatico(claveSkinActual);
            notificarObserverGrafico();
        }
    }
    
    private void actualizarFlotacion() {
        if (subiendo) {
            posY -= velocidadFlotacion;
            
            if (posY <= posYInicial - rangoFlotacion) {
                subiendo = false;
            }
        } else {
            posY += velocidadFlotacion;
            
            if (posY >= posYInicial + rangoFlotacion) {
                subiendo = true;
            }
        }
    }

    @Override
    public boolean disparando() {
        return disparando;
    }

    @Override
    public void setDisparando(boolean disparando) {
        this.disparando = disparando;
    }

    @Override
    public float getCoolDownDisparo() {
        return coolDownDisparo;
    }

    @Override
    public float getTiempoDesdeQueDisparo() {
        return tiempoDesdeQueDisparo;
    }

    @Override
    public void setTiempoDesdeQueDisparo(float tiempoDesdeQueDisparo) {
        this.tiempoDesdeQueDisparo = tiempoDesdeQueDisparo;
    }
    
    // Getters/setters para ajustar flotación
    public void setVelocidadFlotacion(float velocidad) {
        this.velocidadFlotacion = velocidad;
    }
    
    public void setRangoFlotacion(float rango) {
        this.rangoFlotacion = rango;
    }
}
