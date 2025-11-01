package CapaLogica.Estados.Jugador;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.Direccion;
import CapaLogica.SoundManager;
import CapaLogica.Estados.ClaveSkinsEntidad;
import CapaLogica.Strategies.CaminarNormalStrategy;
import CapaLogica.Strategies.CaminarStrategy;
import CapaLogica.Strategies.DispararNormalStrategy;
import CapaLogica.Strategies.DispararStrategy;
import CapaLogica.Strategies.SaltarNormalStrategy;
import CapaLogica.Strategies.SaltarStrategy;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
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
        System.out.println("caminar en direccion: " + dire);
        System.out.println("estado actual: " + getJugador().getEstadoActual());
        getJugador().spriteAutomatico(ClaveSkinsEntidad.CAMINANDO);
        caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
        System.out.println("termine de caminar");
        getJugador().notificarObserverMovimiento();
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        if(dispararStrategy == null) {
            dispararStrategy = new DispararNormalStrategy();
        }

        // Calcular posición inicial del proyectil frente al jugador usando getters
        float offsetX = (getJugador().getDireccionActual() == Direccion.DERECHA) ? getJugador().getAncho() : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = getJugador().getAlto() / 2; // Centrar verticalmente

        float[] posProyectil = {getJugador().getPosX() + offsetX, getJugador().getPosY() + offsetY};

        //BolaDeNieve proyectil = new BolaDeNieve(posProyectil, getJugador().getDireccionActual());
        BolaDeNieve proyectil= dispararStrategy.ejecutar(getJugador());
        if(disparoListener != null) {
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }

        // Asegurar que el jugador vuelve a estado normal después de disparar
        if (getJugador().getEstadoActual() != ClaveSkinsEntidad.SALTANDO && getJugador().getEstadoActual() != ClaveSkinsEntidad.CAYENDO) {
            getJugador().spriteAutomatico(ClaveSkinsEntidad.QUIETO);
        }
    }

    @Override
    public void entrar() {
        caminarStrategy=new CaminarNormalStrategy(getJugador().getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
        getJugador().spriteAutomatico(ClaveSkinsEntidad.QUIETO);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {
        if(saltarStrategy == null) {
            saltarStrategy = new SaltarNormalStrategy();
        }
        getJugador().spriteAutomatico(ClaveSkinsEntidad.SALTANDO);
        saltarStrategy.ejecutar(getJugador());
    }

    @Override
    public void actualizar() {}

    @Override
    public void recibirDaño() {
        int vidas= getJugador().getVidas();
        getJugador().spriteAutomatico(ClaveSkinsEntidad.MURIENDO);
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
                    getJugador().cambiarEstadoJugador(new EstadoRespawnJugador());
                }
            });
            } catch (InterruptedException e) {
                System.out.println("Thread invulnerabilidad interrumpidp");
            }
            
            });  
            threadInvulnerabilidad.setName("Thread-Invulnerabilidad");
            threadInvulnerabilidad.start(); 
        
        }
        
    }

    @Override
    public void bailar(String codigo) {
        switch (codigo) {
            case "Emote1": {
                getJugador().spriteAutomatico(ClaveSkinsEntidad.BAILANDO);
                SoundManager.playSound("jetset", "jetSetEmote.wav");

                Thread threadEmote= new Thread(()->{
                    try {
                        Thread.sleep(2000);

                        javax.swing.SwingUtilities.invokeLater(()->{
                            getJugador().spriteAutomatico(ClaveSkinsEntidad.QUIETO);
                        });
                    } catch (InterruptedException e) {
                        System.out.println("Thread emote interrumpido");
                    }
                });
                threadEmote.setName("Thread-Emote");
                threadEmote.start();
            }

            case "Guiño": {
                getJugador().spriteAutomatico(ClaveSkinsEntidad.GUIÑANDO);
                SoundManager.playSound("wink", "wink.wav");

                Thread threadWink = new Thread(() -> {
                    try {
                        Thread.sleep(850); // 850ms
                        
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            getJugador().spriteAutomatico(ClaveSkinsEntidad.QUIETO);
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
    public void colisionarCon(Plataforma p){
    }
    
    @Override
    public void colisionarCon(Proyectil p){
        getJugador().aceptarImpacto(p);
    }
    @Override
    public void noHayColisiones() {
        System.out.println("estoy cayendoo");
            getJugador().cambiarEstadoJugador(new EstadoCayendoJugador());
    }
}
