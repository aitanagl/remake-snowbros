package CapaLogica.Estados.Jugador;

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
        caminarStrategy=new CaminarNormalStrategy(jugador.getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
    }

    @Override
    public void caminar(Direccion dire) {
        jugador.setDireccionActual(dire);
        jugador.spriteAutomatico(ClaveSkinsEntidad.CAMINANDO);
        jugador.notificarObserverMovimiento();
        if(jugador.getPosX()<ConstantesVistas.PANEL_ANCHO && jugador.getPosX()>0) {caminarStrategy.ejecutar(jugador,jugador.getDireccionActual());}
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        System.out.println("DEBUG: Método disparar() ejecutado");
        System.out.println("DEBUG: disparoListener es null? " + (disparoListener == null));

        // Calcular posición inicial del proyectil frente al jugador usando getters
        float offsetX = (jugador.getDireccionActual() == Direccion.DERECHA) ? jugador.getAncho() : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = jugador.getAlto() / 2; // Centrar verticalmente

        float[] posProyectil = {jugador.getPosX() + offsetX, jugador.getPosY() + offsetY};

        System.out.println("DEBUG: Creando proyectil en (" + posProyectil[0] + ", " + posProyectil[1] + ")");

        //BolaDeNieve proyectil = new BolaDeNieve(posProyectil, jugador.getDireccionActual());
        BolaDeNieve proyectil= dispararStrategy.ejecutar(jugador);
        if(disparoListener != null) {
            System.out.println("DEBUG: Notificando creación de proyectil");
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }

        // Asegurar que el jugador vuelve a estado normal después de disparar
        if (jugador.getSkinActual() != ClaveSkinsEntidad.SALTANDO && jugador.getSkinActual() != ClaveSkinsEntidad.CAYENDO) {
            jugador.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
        }
    }

    @Override
    public void entrar() {
        jugador.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {
        jugador.spriteAutomatico(ClaveSkinsEntidad.SALTANDO);
        saltarStrategy.ejecutar(jugador);
        jugador.cambiarEstadoJugador(new EstadoCayendoJugador());
    }

    @Override
    public void actualizar() {}

    @Override
    public void recibirDaño() {
            int vidas= jugador.getVidas();
            jugador.spriteAutomatico(ClaveSkinsEntidad.MURIENDO);
            if(vidas>0) {
                jugador.setVidas(vidas-1);
                
                if(jugador.getObserverEstadoJugador() != null) {
                    jugador.notificarCambioVidas();
                }
            // Activar invulnerabilidad temporal
            System.out.println("antes del thread");
            Thread threadInvulnerabilidad= new Thread(()->{
                try {
                    Thread.sleep(2000);
                    javax.swing.SwingUtilities.invokeLater(()->{
                    if(vidas==0){
                        jugador.notificarMuerte();
                    }else{
                        jugador.cambiarEstadoJugador(new EstadoRespawnJugador());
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
                jugador.spriteAutomatico(ClaveSkinsEntidad.BAILANDO);
                SoundManager.playSound("jetset", "jetSetEmote.wav");
                System.out.println("sprite gif emote");

                Thread threadEmote= new Thread(()->{
                    try {
                        Thread.sleep(2000);

                        javax.swing.SwingUtilities.invokeLater(()->{
                            jugador.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
                        });
                    } catch (InterruptedException e) {
                        System.out.println("Thread emote interrumpido");
                    }
                });
                threadEmote.setName("Thread-Emote");
                threadEmote.start();
            }

            case "Guiño": {
                jugador.spriteAutomatico(ClaveSkinsEntidad.GUIÑANDO);
                SoundManager.playSound("wink", "wink.wav");
                System.out.println("wink wink");

                Thread threadWink = new Thread(() -> {
                    try {
                        Thread.sleep(850); // 850ms
                        
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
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
         e.impactarJugador(jugador);
    }
    @Override
    public void colisionarCon(PowerUp p){
        jugador.recogerPowerUp(p);
    }
    @Override
    public void colisionarCon(Pared p){
        float multiplicadorDireccion = (jugador.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        jugador.setPosX(jugador.getPosX() - (multiplicadorDireccion));
    }
    @Override
    public void colisionarCon(Plataforma p){
        System.out.println("jugador: colisionarcon plataforma ejecutado");
        jugador.setEnSuelo(true);
        p.aplicarEfecto(jugador);
    }
    @Override
    public void colisionarCon(Proyectil p){
        jugador.aceptarImpacto(p);
    }
}
