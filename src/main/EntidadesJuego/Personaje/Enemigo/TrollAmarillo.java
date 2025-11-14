package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoConSalto;
import Fabricas.Sprite;

public class TrollAmarillo extends Enemigo {
    protected static final int puntosAlCongelar = 300;
    protected static final int puntosAlEmpujar = 500;
    protected Sprite spriteActual;
    private static final float impulsoBajar=100f;
    private static final float impulsoSalto=40f;
    private Thread threadSalto;
    private volatile boolean hiloActivo = false;
    private Thread threadCaida;
    private volatile boolean cayendo = false;
    private float contadorEmpezarACaer;
    private final float MAX_CAIDA_LIBRE = 40;
    private float velocidadVertical = 0f; // Ahora la usamos para la física
    private static final float gravedad = 20f; // Usar esta constante para la gravedad
    private static final float maxCaida = 100f;

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        resistencia = 1;
        posX-=ancho/2;
        posY-=alto/2;
        enSuelo=true;
        contadorEmpezarACaer = 0;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        comportamientoMovimiento=new MovimientoConSalto();
        velocidadMovimiento=20f;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }


//Metodos
    public void aplicarFisica(){
        if(!isEnSuelo()){
            // Aplicar gravedad
            velY += gravedad * 0.016f; // Multiplicar por delta-tiempo (0.016f ~ 60FPS)
            
            // Limitar la velocidad de caída
            if (velY > maxCaida) {
                velY = maxCaida;
            }
            
            // Aplicar el movimiento
            setPosY(getPosY() + velY);
            
            // NOTA: La colisión con plataformas debe ocurrir AQUÍ o en el motor de juego
            // después de llamar a aplicarFisica. La colisión es lo que debe
            // llamar a setEnSuelo(true) y resetear velY = 0.
        } else {
            // Si está en el suelo, asegurar que no haya velocidad residual
            velY = 0f;
            setCayendo(false); // Detener el estado de caída si la colisión lo puso en el suelo
        }
    }

    public void saltar() {
        if (isSaltando() || !isEnSuelo()) return;
        setSaltando(true);
        setEnSuelo(false);
        velY = -impulsoSalto; // Usar la constante impulsoSalto
        // setVelY(-impulsoSalto); // Si es un setter
    }
        
    public void iniciarCaida() {
        if (isCayendo() || !isEnSuelo()) return; // Evitar iniciar caída si ya está cayendo o saltando
        
        System.out.println("Troll inicia caida: Cambiando estado");
        setCayendo(true);
        setEnSuelo(false);
        // NO HACER NADA MÁS AQUÍ. La gravedad en aplicarFisica() hará el resto.
        // velY ya se inicializó a 0 en el else de aplicarFisica.
        // También puedes forzar una pequeña velocidad inicial si quieres que "baje" instantáneamente.
        // velY = 1f;
    }

    public void moverHorizontal(int dir){
        posX+=velocidadMovimiento*dir*0.016f;
    }

}