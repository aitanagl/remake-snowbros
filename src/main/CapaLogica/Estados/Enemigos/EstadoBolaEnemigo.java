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

public class EstadoBolaEnemigo extends EstadoEnemigo {
    private static final int MAX_REBOTES=3;
    private int contadorRebotes;
    private boolean rodando;
    private static final float velocidadRodando=8f;
    private Direccion direccion;
    private static final float velocidadEmpuje=2f;
    private boolean jugadorEmpujando;
    private boolean disparoAnterior;
    private boolean movible;

    //atributos para que se descongele
    private int cantidadNieveActual;
    private int tiempoCongelado;
    private static final int FRAMES_POR_FASE_DESCONGELAMIENTO = 40;
    private boolean descongelando;
    

    public EstadoBolaEnemigo(){
        super();
        rodando=false;
        cantidadNieveActual = 3;
        jugadorEmpujando=false;
        contadorRebotes=0;
        disparoAnterior=false;
        tiempoCongelado=0;
        descongelando = false;
        movible = true;
    }
    
    @Override
    public void entrar() {
        miEnemigo.spriteAutomatico(ClaveSkinEntidad.CONGELADO);
        direccion=miEnemigo.getDireccionActual();
        tiempoCongelado = 0;
        jugadorEmpujando = false;
        rodando = false;
        contadorRebotes=0;
        disparoAnterior=false;
        movible = true;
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
    
    }

    @Override
    public void aumentarNieve(int fuerza) {}


    @Override
    public void actualizar() {
        tiempoCongelado++;
        getEnemigo().notificarObserverMovimiento();
        
        if (rodando) {
            descongelando = false;
            tiempoCongelado = 0;
            // Mover la posición directamente mientras rueda
            float desplazamiento = (direccion == Direccion.DERECHA) ? velocidadRodando : -velocidadRodando;
            float nuevaPosX = miEnemigo.getPosX() + desplazamiento;
            miEnemigo.setPosX(nuevaPosX);
            
        } else if (jugadorEmpujando) {
            descongelando = false;
            tiempoCongelado = 0;
            if(movible) {
                // Empuje lento: determinar dirección según posición del jugador
                Direccion direccionEmpuje = (Jugador.getInstance().getPosX() < miEnemigo.getPosX()) ? Direccion.DERECHA : Direccion.IZQUIERDA;
                float desplazamiento = (direccionEmpuje == Direccion.DERECHA) ? velocidadEmpuje : -velocidadEmpuje;
                float nuevaPosX = miEnemigo.getPosX() + desplazamiento;
                miEnemigo.setPosX(nuevaPosX);
            }
            
        } else {
            Jugador.getInstance().setEmpujandoBola(false);
            
            if (!descongelando) {
                descongelando = true;
                tiempoCongelado = 0;
                // CORRECCIÓN: Asegurar que el sprite vuelva a CONGELADO
                miEnemigo.spriteAutomatico(ClaveSkinEntidad.CONGELADO);
            }
            
            tiempoCongelado++;
            
            // CORRECCIÓN: Verificar descongelamiento
            if (tiempoCongelado >= FRAMES_POR_FASE_DESCONGELAMIENTO) {
                System.out.println("me estoy descongelamdo estadoBola");
                iniciarDescongelamiento();
            }
        }
        miEnemigo.notificarObserverMovimiento();
        jugadorEmpujando=false;
    }

    private void iniciarDescongelamiento(){
        tiempoCongelado = 0;
        System.out.println("iniciarDescongelamiento desde estadoBola");
        miEnemigo.cambiarEstado(new EstadoCongeladoEnemigo(cantidadNieveActual));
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
        System.out.println("colisione con pared..");
       if(rodando){
            System.out.println("boing");
            contadorRebotes++;
            if(contadorRebotes>=MAX_REBOTES){
                destruirBola();
                return;
            }
            direccion=(miEnemigo.getDireccionActual()==Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;
           
        }
        if(jugadorEmpujando) {
            movible = false;
        }
    }

    @Override
    public void colisionarCon(Jugador j) {
        if(!rodando) {
            if(!jugadorEmpujando) {
                System.out.println("me empezo a empujar el jugador");
                miEnemigo.spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
                jugadorEmpujando=true;
                j.setEmpujandoBola(true);
            }
            else {
                if(j.isDisparando()) {
                    System.out.println("me disparo el jugador!");
                    lanzarBola(j.getDireccionActual());
                }
            }
        }
        else {
            rodando = true;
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
