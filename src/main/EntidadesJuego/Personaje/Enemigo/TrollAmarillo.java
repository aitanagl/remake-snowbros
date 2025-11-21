package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoPatrullandoTroll;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoConSalto;
import Fabricas.Sprite;
import Grafica.ConstantesVistas;

public class TrollAmarillo extends Enemigo {
    protected static final int puntosAlCongelar = 300;
    protected static final int puntosAlEmpujar = 500;
    private float velocidadVertical = 0f;
    private static final float gravedad = 800f;
    private static final float impulsoBajar = 400f;
    private static final float impulsoSalto = 300f;
    private static final float maxCaida = 500f;

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        resistencia = 1;
        this.relevanteEnPasajeDeNivel=true;


        posX-=ancho/2;
        posY-=alto/2;
        enSuelo=true;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        comportamientoMovimiento=new MovimientoConSalto();
        cambiarEstado(new EstadoPatrullandoTroll(this));
        
        velocidadMovimiento = 20f;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

    public void aplicarFisica(float deltaTime){
        if(!isEnSuelo()){
            velocidadVertical+=gravedad*deltaTime;
            if(velocidadVertical>maxCaida){
                velocidadVertical=maxCaida;
            }
        }else{
            if(velocidadVertical>0){
                velocidadVertical=0;
            }
        }
        float nuevaY = getPosY() + (velocidadVertical * deltaTime);
        setPosY(nuevaY);
    }

   
    public void saltar(){
        if(isEnSuelo()){
            spriteAutomatico(ClaveSkinEntidad.SALTANDO);
            velocidadVertical=-impulsoSalto;
            SoundManager.playSound("jump", "jump.wav");
            setEnSuelo(false);
            setSaltando(true);
        }
    }

    
    public void bajar(){
        if (isEnSuelo()) {
            spriteAutomatico(ClaveSkinEntidad.SALTANDO);
            velocidadVertical = impulsoBajar;
            setEnSuelo(false);
        }
    }

    public void moverHorizontal(int dir,float deltaTime){
         float nuevaX = posX + velocidadMovimiento*dir*deltaTime;
         spriteAutomatico(ClaveSkinEntidad.CAMINANDO);

        if (nuevaX <= 0) {
            setPosX(0);
            direccionActual = (this.getDireccionActual() == Direccion.IZQUIERDA) ? Direccion.DERECHA: Direccion.IZQUIERDA;
        } else if (nuevaX + ancho >= ConstantesVistas.PANEL_ANCHO) {
            setPosX(ConstantesVistas.PANEL_ANCHO - ancho);
            direccionActual = (this.getDireccionActual() == Direccion.DERECHA) ? Direccion.IZQUIERDA: Direccion.DERECHA;
        } else {
            setPosX(nuevaX);
        }
    }
    @Override
    public void cambiarEstadoPatrullando(){
        cambiarEstado(new EstadoPatrullandoTroll(this));
    }

    public void setVelocidadVertical(float velocidadVertical) {
        this.velocidadVertical = velocidadVertical;
    }

    public float getVelocidadVertical() {
        return velocidadVertical;
    }

}