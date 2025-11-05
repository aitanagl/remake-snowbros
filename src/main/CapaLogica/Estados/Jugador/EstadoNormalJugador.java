package CapaLogica.Estados.Jugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarStrategy;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;

public class EstadoNormalJugador extends EstadoJugador {
    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;

    public EstadoNormalJugador(){
    }
    @Override
    public void caminar(Direccion dire) {
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarNormalStrategy(getJugador().getDireccionActual());
        }
        
        getJugador().setDireccionActual(dire);
        getJugador().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
        getJugador().notificarObserverMovimiento();
        caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        if(dispararStrategy == null) {
            dispararStrategy = new DispararNormalStrategy();
        }
        System.out.println("DEBUG: Método disparar() ejecutado");
        System.out.println("DEBUG: disparoListener es null? " + (disparoListener == null));

        // Calcular posición inicial del proyectil frente al jugador usando getters
        float offsetX = (getJugador().getDireccionActual() == Direccion.DERECHA) ? getJugador().getAncho() : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = getJugador().getAlto() / 2; // Centrar verticalmente

        float[] posProyectil = {getJugador().getPosX() + offsetX, getJugador().getPosY() + offsetY};

        System.out.println("DEBUG: Creando proyectil en (" + posProyectil[0] + ", " + posProyectil[1] + ")");

        //BolaDeNieve proyectil = new BolaDeNieve(posProyectil, getJugador().getDireccionActual());
        BolaDeNieve proyectil= dispararStrategy.ejecutar(getJugador());
        if(disparoListener != null) {
            System.out.println("DEBUG: Notificando creación de proyectil");
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }

        // Asegurar que el jugador vuelve a estado normal después de disparar
        if (getJugador().getClaveJugador() != ClaveSkinEntidad.SALTANDO && getJugador().getClaveJugador() != ClaveSkinEntidad.CAYENDO) {
            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
    }

    @Override
    public void entrar() {
        caminarStrategy=new CaminarNormalStrategy(getJugador().getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {
        if(saltarStrategy == null) {
            saltarStrategy = new SaltarNormalStrategy();
        }
        getJugador().spriteAutomatico(ClaveSkinEntidad.SALTANDO);
        saltarStrategy.ejecutar(getJugador());
    }

    @Override
    public void actualizar() {}

    @Override
    public void recibirDaño() {
            int vidas= getJugador().getVidas();
            getJugador().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
            if(vidas>0) {
                getJugador().setVidas(vidas-1);
                
                if(getJugador().getObserverEstadoJugador() != null) {
                    getJugador().notificarCambioVidas();
                }
            // Activar invulnerabilidad temporal
            System.out.println("antes del thread");
            Thread threadInvulnerabilidad= new Thread(()->{
                try {
                    Thread.sleep(2000);
                    javax.swing.SwingUtilities.invokeLater(()->{
                    if(vidas==0){
                        getJugador().notificarMuerte();
                    }else{
                        getJugador().setEstadoActual(new EstadoInvulnerableJugador());
                    }
                });
                } catch (InterruptedException e) {
                    System.out.println("Thread invulnerabilidad interrumpidp");
                }
                
            });  
            threadInvulnerabilidad.setName("Thread-Invulnerabilidad");
            threadInvulnerabilidad.start(); 
            
            }
            System.out.println("DEBUG: Vidas DESPUÉS: " + vidas);
        
    }

    @Override
    public void bailar(String codigo) {
        switch (codigo) {
            case "Emote1": {
                getJugador().spriteAutomatico(ClaveSkinEntidad.BAILANDO);
                SoundManager.playSound("jetset", "jetSetEmote.wav");

                Thread threadEmote= new Thread(()->{
                    try {
                        Thread.sleep(2000);

                        javax.swing.SwingUtilities.invokeLater(()->{
                            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
                        });
                    } catch (InterruptedException e) {
                        System.out.println("Thread emote interrumpido");
                    }
                });
                threadEmote.setName("Thread-Emote");
                threadEmote.start();
            }

            case "Guiño": {
                getJugador().spriteAutomatico(ClaveSkinEntidad.GUIÑANDO);
                SoundManager.playSound("wink", "wink.wav");

                Thread threadWink = new Thread(() -> {
                    try {
                        Thread.sleep(850); // 850ms
                        
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
                        });
                    } catch (InterruptedException e) {
                        System.out.println("Thread wink interrumpido");
                    }
                });
                
                threadWink.setName("Thread-Wink");
                threadWink.start();
                break;
            }
        
            default:
                break;
        }    
    }

    @Override
    public void colisionarCon(Enemigo e){
         e.impactarJugador(getJugador());
    }

    @Override
    public void colisionarCon(PowerUp p){
        getJugador().recogerPowerUp(p);
    }

    @Override
    public void colisionarCon(Pared p){
    }
    
    @Override
    public void colisionarCon(Plataforma p) {
        // El jugador ya está en suelo, no hace nada
        // Esto previene comportamientos raros
    }
    
    @Override
    public void colisionarCon(Proyectil p){
        getJugador().aceptarImpacto(p);
    }

    @Override
    public void noHayColisiones() {
        getJugador().cambiarEstadoJugador(new EstadoCayendoJugador());
    }
}
