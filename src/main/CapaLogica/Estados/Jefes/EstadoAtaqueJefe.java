package CapaLogica.Estados.Jefes;

import java.util.List;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoAtaqueJefe extends EstadoJefe {

    protected float contadorEntreAtaques;
    protected float contadorEntreMovimientos;
    protected Thread hiloMovimiento = null;
    protected volatile boolean mover = false;
    protected int indicePos = 0;  // índice actual en lista de posiciones


    public EstadoAtaqueJefe() {
        contadorEntreMovimientos = 0;
        contadorEntreAtaques = 0;
    }

    @Override
    public void entrar() {
        getJefe().spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    @Override
    public void salir() {
        mover = false;
        if (hiloMovimiento != null && hiloMovimiento.isAlive()) {
            hiloMovimiento.interrupt();
        }
    }


    @Override
    public void saltar() {
        // Un jefe que patrulla normalmente no salta
    }

    @Override
    public void morir() {
        getJefe().cambiarEstado(new EstadoMuriendoJefe());
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarJefe(getJefe());
    }

    @Override
    public void impactarJugador(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        //System.out.println("=== EstadoAtaqueJefe.aumentarNieve LLAMADO ===");
        //System.out.println("jefe nivel nieve inicial: " + getJefe().getCantidadNieveActual());
        
        getJefe().setCantidadNieveActual(getJefe().getCantidadNieveActual() + fuerza);
        
        System.out.println("jefe nivel nieve después: " + getJefe().getCantidadNieveActual());
        System.out.println("jefe resistencia: " + getJefe().getResistencia());
        
        Jugador.getInstance().aumentarPuntaje(getJefe().getPuntosAlCongelar());

        if(getJefe().getCantidadNieveActual() >= getJefe().getResistencia()) {
            System.out.println("¡Jefe alcanzó resistencia máxima! Muriendo...");
            morir();
        }
    }

    @Override
    public void actualizar() {
        getJefe().notificarObserverGrafico();
        getJefe().notificarObserverMovimiento();
        
        contadorEntreAtaques += 0.016f;
        contadorEntreMovimientos += 0.016f;

        if(contadorEntreMovimientos >= getJefe().getTiempoMaxEntreMovimientos()) {
            contadorEntreMovimientos = 0;
            moverASiguientePosicion();
        }
        
        if(contadorEntreAtaques >= getJefe().getTiempoMaxEntreAtaques()) {
            contadorEntreAtaques = 0;
            atacar();
        }
        
    }

    private void moverASiguientePosicion() {

        // Evitar lanzar otro thread si uno ya está corriendo
        if (hiloMovimiento != null && hiloMovimiento.isAlive()) return;

        mover = true;

        hiloMovimiento = new Thread(() -> {

            Jefe jefe = getJefe();

            List<Float> lista = jefe.getListaPosiciones(); // ahora es List<Float>

            if (lista == null || lista.isEmpty()) return;

            // Si pasamos el final → volver al principio
            if (indicePos >= lista.size()) indicePos = 0;

            float yDestino = lista.get(indicePos);
            indicePos++; // preparar siguiente

            float yActual = jefe.getPosY();

            // No tocamos X
            float xConstante = jefe.getPosX();

            // Movimiento suave
            float pasos = 30f;
            float dy = (yDestino - yActual) / pasos;
            
            getJefe().spriteAutomatico(ClaveSkinEntidad.SALTANDO);

            for (int i = 0; i < pasos && mover; i++) {

                jefe.setPosX(xConstante);   // asegurar que NO cambie X
                jefe.setPosY(jefe.getPosY() + dy);

                jefe.notificarObserverMovimiento();
                jefe.notificarObserverGrafico();

                try {
                    Thread.sleep(16); // ~60 FPS
                } catch (InterruptedException e) {
                    break;
                }
            }

            getJefe().spriteAutomatico(ClaveSkinEntidad.QUIETO);

            // Forzar llegada exacta
            jefe.setPosX(xConstante);
            jefe.setPosY(yDestino);
            jefe.notificarObserverMovimiento();
            jefe.notificarObserverGrafico();

        });

        hiloMovimiento.setName("MovimientoVerticalJefe");
        hiloMovimiento.start();
    }

    private void atacar() {
        getJefe().disparar();
        getJefe().notificarObserverGrafico();
        getJefe().notificarObserverMovimiento();
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        if (b.isActivo()) {
            aceptarImpacto(b);
        }
    }


    @Override
    public void colisionarCon(Jefe otroJefe) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void colisionarCon(Proyectil p){
        p.colisionarCon(getJefe());
    }

    @Override
    public void colisionarCon(ParedDestructible p) {}

    @Override
    public void noHayColisiones() {}
}