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
import Grafica.ConstantesVistas;

public class EstadoBolaDisparadaEnemigo extends EstadoEnemigo {
    protected Direccion direccionRodar;
    private volatile boolean derritiendose;
    private static final int MAX_REBOTES=3;
    private static final float DURACION_DERRETIR=3f;
    private float velocidadBola;
    private float contadorRebotes, contadorTiempo;
    private static final float velocidadRodando=0.5f;
    private static final float gravedad=0.8f;
    private float velocidadY;

    public EstadoBolaDisparadaEnemigo(Direccion dir) {
        direccionRodar = dir;
        contadorRebotes=0;
    }

    @Override
    public void entrar() {
        contadorTiempo = 0;
        derritiendose = false;
        setVelocidad(velocidadRodando);
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
        getEnemigo().setEnSuelo(true);
        velocidadY=0;
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {}

    @Override
    public void morir() {
        derritiendose = true;
        setVelocidad(0);
        velocidadY = 0;
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLACHOCA);
        getEnemigo().setEnSuelo(true); // asegura que no caiga
    }

    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {}

    public float getVelocidad() {
        return velocidadBola;
    }

    public void setVelocidad(float valor) {
        velocidadBola = valor;
    }

 @Override
    public void actualizar(float deltaTime) {
        if (contadorRebotes == MAX_REBOTES) {
            morir();
        }
        if(getEnemigo().getPosY()>=ConstantesVistas.PANEL_ALTO-10)
            if(getEnemigo().getPosX()<=0 || getEnemigo().getPosX()>=ConstantesVistas.PANEL_ANCHO)
                if(contadorTiempo==MAX_REBOTES)
                    morir();

        if (derritiendose) {
            getEnemigo().setPosX(getEnemigo().getPosX());

            contadorTiempo+=getEnemigo().getDeltaLimitado(deltaTime);

            if (contadorTiempo>= DURACION_DERRETIR) {
                getEnemigo().setActivo(false);
            }
            return; 
        }
        // comportamiento normal de movimiento y rebote
        else {
            float posX = getEnemigo().getPosX();
            float ancho = getEnemigo().getAncho();
            
            
            //rebote horizontal
            if (posX <= 0) {
                direccionRodar = Direccion.DERECHA;
                contadorRebotes++;
                posX = 0;
            } else if (posX + ancho >= ConstantesVistas.PANEL_ANCHO) {
                direccionRodar = Direccion.IZQUIERDA;
                contadorRebotes++;
                posX = ConstantesVistas.PANEL_ANCHO - ancho;
            }

            float desplazamiento = ((direccionRodar == Direccion.DERECHA) ? 1 : -1) * getVelocidad();
            posX += desplazamiento;
            
            // Movimiento vertical
            float nuevaY = getEnemigo().getPosY() + velocidadY;
            getEnemigo().setPosY(nuevaY);

            // Aplicar gravedad solo si no está en el suelo
            if (!getEnemigo().isEnSuelo()) {
                velocidadY += gravedad;
            } else {
                velocidadY = 0;
            }

            getEnemigo().setPosX(posX);
    
            getEnemigo().notificarObserverGrafico();
            getEnemigo().notificarObserverMovimiento();
        }
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(getEnemigo() != otroEnemigo){
            if(!otroEnemigo.getEstado().getClass().getSimpleName().equals("EstadoMuriendoEnemigo")) {
                otroEnemigo.morir();
            }
        }
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {}

    @Override
    public void colisionarCon(Plataforma p) {
        float posY = getEnemigo().getPosY();
        float alto = getEnemigo().getAlto();
        float posPlataforma = p.getPosY();

        // Si viene cayendo y toca la plataforma desde arriba
        if (velocidadY >= 0 && posY + alto >= posPlataforma && posY + alto - velocidadY <= posPlataforma) {
            getEnemigo().setPosY(posPlataforma - alto);
            getEnemigo().setEnSuelo(true);
            velocidadY = 0;
            //alturaFijaY = posPlataforma - alto;
        }
    }

    @Override
    public void colisionarCon(Pared p) {
        // Evitar cálculos si ya se está derritiendo
        if (derritiendose) return;

        // 1. Determinar de qué lado ocurrió el choque comparando los centros
        // Esto es más seguro que confiar solo en la dirección actual
        float centroEnemigo = getEnemigo().getPosX() + getEnemigo().getAncho() / 2f;
        float centroPared = p.getPosX() + p.getAncho() / 2f;

        // Margen pequeño para asegurar que deje de tocar la pared
        float margenSeguridad = 1.0f; 

        // --- CHOQUE LADO IZQUIERDO DE LA PARED (La bola viene de la izquierda) ---
        if (centroEnemigo < centroPared) {
            // Movemos la bola a la izquierda de la pared
            getEnemigo().setPosX(p.getPosX() - getEnemigo().getAncho() - margenSeguridad);
            direccionRodar = Direccion.IZQUIERDA;
        } 
        // --- CHOQUE LADO DERECHO DE LA PARED (La bola viene de la derecha) ---
        else {
            // Movemos la bola a la derecha de la pared
            getEnemigo().setPosX(p.getPosX() + p.getAncho() + margenSeguridad);
            direccionRodar = Direccion.DERECHA;
        }

        // 2. Lógica de rebotes
        velocidadY = 0;
        contadorRebotes++;

        // Usar >= por seguridad, por si se salta un número
        if(contadorRebotes >= MAX_REBOTES) {
            getEnemigo().morir();
        }
    }

    @Override
    public void colisionarCon(Jugador j) {}

    @Override
    public void colisionarCon(ParedDestructible p) {
        p.desaparecer();
        Jugador jugador = Jugador.getInstance();
        System.out.println("sume 150 ptos");
        jugador.aumentarPuntaje(p.getPuntos());
    }

    @Override
    public void noHayColisiones() {
        if (getEnemigo().isEnSuelo()) {
            getEnemigo().setEnSuelo(false);
        }
    }
    
}