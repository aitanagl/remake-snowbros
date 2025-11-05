package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoBola extends EstadoEnemigo {
    private static final int MAX_REBOTES=3;
    private int contadorRebotes;
    private boolean rodando;
    private static final float velocidadRodando=8f;
    private Direccion direccion;
    private static final float velocidadEmpuje=1.5f;
    private boolean jugadorEmpujando;
    private boolean disparoAnterior;

    public EstadoBola(){
        super();
        rodando=false;
        
        jugadorEmpujando=false;
        contadorRebotes=0;
        disparoAnterior=false;
    }
    @Override
    public void entrar() {
        miEnemigo.spriteAutomatico(ClaveSkinEntidad.CONGELADO);
        direccion=miEnemigo.getDireccionActual();
    
    }

    @Override
    public void salir() {
        rodando=false;
        jugadorEmpujando=false;
        disparoAnterior=false;
    }

    @Override
    public void saltar() {}

    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {
        if(rodando){
            if(!j.isInvulnerable()){
                j.perderUnaVida();
            }
        }
    }

    @Override
    public void aumentarNieve(int fuerza) {}


    @Override
    public void actualizar() {
        if (rodando) {
            // Mover la posición directamente mientras rueda
            float desplazamiento = (direccion == Direccion.DERECHA) ? velocidadRodando : -velocidadRodando;
            float nuevaPosX = miEnemigo.getPosX() + desplazamiento;
            miEnemigo.setPosX(nuevaPosX);
            
        } else if (jugadorEmpujando) {
            // Empuje lento: determinar dirección según posición del jugador
            Direccion direccionEmpuje = (Jugador.getInstance().getPosX() < miEnemigo.getPosX()) ? Direccion.DERECHA : Direccion.IZQUIERDA;
            float desplazamiento = (direccionEmpuje == Direccion.DERECHA) ? velocidadEmpuje : -velocidadEmpuje;
            float nuevaPosX = miEnemigo.getPosX() + desplazamiento;
            miEnemigo.setPosX(nuevaPosX);
            
        } else {
            // No hay movimiento horizontal
            Jugador.getInstance().setEmpujandoBola(false);
        }
        miEnemigo.notificarObserverMovimiento();
        jugadorEmpujando=false; //reset para siguiente frame
    }

    private void lanzarBola(Direccion direccion){
        rodando=true;
        this.direccion=direccion;
        //miEnemigo.spriteAutomatico(ClaveSkinEntidad.RODANDO);
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(rodando){
            otroEnemigo.morir();
        }
   
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {}


    @Override
    public void colisionarCon(Plataforma p) {
      miEnemigo.setEnSuelo(true);
      miEnemigo.setPosY(p.getPosY() - miEnemigo.getAlto());
    }

    @Override
    public void colisionarCon(Pared p) {
       if(rodando){
            System.out.println("boing");
            contadorRebotes++;
            if(contadorRebotes>=MAX_REBOTES){
                destruirBola();
                return;
            }
            direccion=(miEnemigo.getDireccionActual()==Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;
           
        }
    }

    @Override
    public void colisionarCon(Jugador j) {
        if(rodando){
            impactarJugador(j);
        }else{
            jugadorEmpujando=true;
            boolean disparo=j.isDisparando();
            if (disparo && !disparoAnterior) {
                // ¡El jugador ACABA de presionar disparo!
                System.out.println("¡Disparo detectado! Lanzando bola..."); // Debug
                lanzarBola(j.getDireccionActual());
            }
            disparoAnterior=disparo;
        }
    
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        if(rodando){
            p.desaparecer();
            contadorRebotes++;
            if(contadorRebotes>=MAX_REBOTES){
                destruirBola();
            }else{
                direccion=(miEnemigo.getDireccionActual()==Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;

            }
        }
    }

    @Override
    public void noHayColisiones() {
        miEnemigo.setEnSuelo(false);
        miEnemigo.setPosY(miEnemigo.getPosY() + 2);
    }
    private void destruirBola(){

    }
    
}
