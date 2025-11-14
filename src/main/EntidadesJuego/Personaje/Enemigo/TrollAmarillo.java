package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoConSalto;
import Fabricas.Sprite;
import Grafica.ConstantesVistas;

public class TrollAmarillo extends Enemigo {
    protected static final int puntosAlCongelar = 300;
    protected static final int puntosAlEmpujar = 500;
    protected Sprite spriteActual;
    private float velocidadVertical = 0f;
    private static final float gravedad = 800f; // px/s²
    private static final float impulsoBajar = 400f; // Velocidad para bajar rápido
    private static final float impulsoSalto = 300f; // Velocidad para saltar
    private static final float maxCaida = 500f; // Velocidad máxima de caída

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        resistencia = 1;

        System.out.println("=== CREANDO TROLL AMARILLO ===");
        System.out.println("Posición recibida: X=" + posiciones[0] + ", Y=" + posiciones[1]);
        System.out.println("Tamaño sprite: ancho=" + ancho + ", alto=" + alto);

        posX-=ancho/2;
        posY-=alto/2;
        enSuelo=true;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        comportamientoMovimiento=new MovimientoConSalto();
        velocidadMovimiento = 3f;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

    public void aplicarFisica(){
        if(!isEnSuelo()){
            setPosY(getPosY()+gravedad);
        }
    }

    /*public void saltar(){
        if (isEnSuelo()) {
                hiloActivo = true;
                setEnSuelo(false);
                setSaltando(true);
                SoundManager.playSound("jump", "jump.wav");

                threadSalto = new Thread(() -> {
                    try {
                        final int alturaMax = 30;
                        int paso = 0;

                        while (hiloActivo && paso<alturaMax) {
                            Thread.sleep(10);

                            javax.swing.SwingUtilities.invokeLater(() -> {
                                setPosY(getPosY() - impulsoBajar * 0.016f);
                                actualizarHitbox();
                                notificarObserverMovimiento();
                                notificarObserverGrafico();
                            });

                            paso++;
                        }

                    } catch (InterruptedException e) {
                        System.out.println("Thread de salto interrumpido");
                    } finally {
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            setSaltando(false);
                            hiloActivo = false;
                        });
                    }
                });

                threadSalto.setName("Thread-SaltoJugador");
                threadSalto.start();
            }
    }*/

    public void saltar(){
        if(isEnSuelo()){
            spriteAutomatico(ClaveSkinEntidad.SALTANDO);
            velocidadVertical=-impulsoSalto;
            SoundManager.playSound("jump", "jump.wav");
            setEnSuelo(false);
            setSaltando(true);
        }
    }

    @Override
    public void actualizar() {
        float deltaTime = 0.016f; // Idealmente esto debería venir del game loop
        
        if (!isEnSuelo()) {
            velocidadVertical += gravedad * deltaTime;
            
            if (velocidadVertical > maxCaida) {
                velocidadVertical = maxCaida;
            }
            
            setPosY(getPosY() + velocidadVertical * deltaTime);
        } else {
            velocidadVertical = 0;
        }
        
        if (comportamientoMovimiento != null) {
            comportamientoMovimiento.ejecutar(this);
        }
        
        actualizarHitbox();
        
        notificarObserverMovimiento();
        notificarObserverGrafico();
    }
    
    public void bajar(){
        if (isEnSuelo()) {
            spriteAutomatico(ClaveSkinEntidad.CAYENDO);
            velocidadVertical = impulsoBajar;
            setEnSuelo(false);
        }
    }

    public void moverHorizontal(int dir){
         float nuevaX = posX + velocidadMovimiento*dir*0.016f; //deltatime

        if (nuevaX <= 0) {
            posX = 0;
            direccionActual = (this.getDireccionActual() == Direccion.IZQUIERDA) ? Direccion.DERECHA: Direccion.IZQUIERDA;
            System.out.println("¡Troll tocó borde IZQUIERDO! Cambiando dirección");
        } else if (nuevaX + ancho >= ConstantesVistas.PANEL_ANCHO) { // Ajusta 800 al ancho de tu pantalla
            posX = ConstantesVistas.PANEL_ANCHO - ancho;
            direccionActual = (this.getDireccionActual() == Direccion.DERECHA) ? Direccion.IZQUIERDA: Direccion.DERECHA;
            System.out.println("¡Troll tocó borde DERECHO! Cambiando dirección");
        } else {
            posX = nuevaX;
        }
    }

}