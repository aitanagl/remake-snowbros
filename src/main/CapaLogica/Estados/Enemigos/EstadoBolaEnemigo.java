package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;

public class EstadoBolaEnemigo extends EstadoEnemigo {
    private static final float velocidadEmpuje=2f;
    private boolean jugadorEmpujando;

    //atributos para que se descongele
    private int cantidadNieveActual;
    private int tiempoCongelado;
    private static final int FRAMES_POR_FASE_DESCONGELAMIENTO = 30; //es mas chico porque por algun motivo tarda mas
    private boolean descongelando;
    

    public EstadoBolaEnemigo() {
        super();
        cantidadNieveActual = 3;
        jugadorEmpujando=false;
        tiempoCongelado=0;
        descongelando = false;
    }
    
    @Override
    public void entrar() {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CONGELADO);
        tiempoCongelado = 0;
        jugadorEmpujando = false;
    }
    

    @Override
    public void salir() {
        jugadorEmpujando=false;
    }

    @Override
    public void saltar() {}

    @Override
    public void morir() {
        getEnemigo().cambiarEstado(new EstadoMuriendoEnemigo());
    }

    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {}


    @Override
    public void actualizar() {
        tiempoCongelado++;
        getEnemigo().notificarObserverMovimiento();
        
        if (jugadorEmpujando) {
            descongelando = false;
            tiempoCongelado = 0;
            // Empuje lento: determinar dirección según posición del jugador
            Direccion direccionEmpuje = (Jugador.getInstance().getPosX() < getEnemigo().getPosX()) ? Direccion.DERECHA : Direccion.IZQUIERDA;
            float desplazamiento = (direccionEmpuje == Direccion.DERECHA) ? velocidadEmpuje : -velocidadEmpuje;
            float nuevaPosX = getEnemigo().getPosX() + desplazamiento;

            int multiplicadorDireccion = (direccionEmpuje == Direccion.IZQUIERDA) ? -1 : 1;

            float resultado = nuevaPosX + ((getEnemigo().getSpriteActual().getWidth())*multiplicadorDireccion);
            
            if(resultado > 0 && resultado < ConstantesVistas.PANEL_ANCHO)
                getEnemigo().setPosX(nuevaPosX); 
           
        }
        else {
            Jugador.getInstance().setEmpujandoBola(false);
            Jugador.getInstance().spriteAutomatico(ClaveSkinEntidad.QUIETO);
            Jugador.getInstance().setEnemigoQueEmpujo(null);
            
            if (!descongelando) {
                descongelando = true;
                tiempoCongelado = 0;
                // CORRECCIÓN: Asegurar que el sprite vuelva a CONGELADO
                getEnemigo().spriteAutomatico(ClaveSkinEntidad.CONGELADO);
            }
            // CORRECCIÓN: Verificar descongelamiento
            if (tiempoCongelado >= FRAMES_POR_FASE_DESCONGELAMIENTO) {
                System.out.println("me estoy descongelamdo estadoBola");
                iniciarDescongelamiento();
            }
        }
        getEnemigo().notificarObserverMovimiento();
        jugadorEmpujando=false;
    }

    private void iniciarDescongelamiento(){
        tiempoCongelado = 0;
        System.out.println("iniciarDescongelamiento desde estadoBola");
        getEnemigo().cambiarEstado(new EstadoCongeladoEnemigo(cantidadNieveActual));
    }

    private void lanzarBola(Direccion direccion) {
        getEnemigo().cambiarEstado(new EstadoBolaDisparadaEnemigo(getEnemigo().getDireccionActual()));
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {}


    @Override
    public void colisionarCon(Plataforma p) {
      getEnemigo().setEnSuelo(true);
      getEnemigo().setPosY(p.getPosY() - getEnemigo().getAlto());
    }

    @Override
    public void colisionarCon(Pared p) {
        System.out.println("bolita colisione con pared..");
        miEnemigo.setPosX(p.getPosX()-miEnemigo.getAncho());
      
    }

    @Override
    public void colisionarCon(Jugador j) {
        tiempoCongelado = 0;
        if(!jugadorEmpujando) {
            //System.out.println("me empezo a empujar el jugador");
            getEnemigo().setDireccionActual(j.getDireccionActual());
            getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
            jugadorEmpujando=true;
            j.setEmpujandoBola(true);
            j.spriteAutomatico(ClaveSkinEntidad.EMPUJANDO);
            j.setEnemigoQueEmpujo(getEnemigo());
        }
        else {
            if(j.isDisparando()) {
                System.out.println("me disparo el jugador!");
                DispararStrategy dispararStrategy = new DispararNormalStrategy();
                dispararStrategy.ejecutar(j); //creo que esta mal

                j.aumentarPuntaje(getEnemigo().getPuntosAlEmpujar());
            }
        }
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        p.desaparecer();
        /*contadorRebotes++;
        if(contadorRebotes>=MAX_REBOTES){
            destruirBola();
        }*/
    }

    @Override
    public void noHayColisiones() {
        getEnemigo().setEnSuelo(false);
        getEnemigo().setPosY(getEnemigo().getPosY() + 2);
        System.out.println("DEBUG noHayColisiones llamado en " + this.getClass().getSimpleName());
       
    }
    
}
