package EntidadesJuego.Proyectil;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import Fabricas.Sprite;

public class BolaDeNieve extends Proyectil {
    
    // ✅ YA NO TIENE HILO PROPIO
    // private HiloProyectil hiloProyectil; // ❌ ELIMINADO
    
    private int actualizacionesVivo; // Contador para tiempo de vida
    private static final int MAX_ACTUALIZACIONES = 200; // ~3.3 segundos a 60 FPS

    public BolaDeNieve(float[] posiciones, Direccion direccionDuenio) {
        super(posiciones);
        spriteActual = fabricasprites.crearBolaDeNieve(direccionDuenio);
        if (spriteActual != null) {
            this.ancho = spriteActual.getWidth();
            this.alto = spriteActual.getHeight();
            actualizarHitbox();
        }
        
        danio = 1;
        velocidad = 5;
        duenio = Jugador.getInstance();
        activo = true;
        this.direccionActual = duenio.getDireccionActual();
        this.actualizacionesVivo = 0;
        
        System.out.println("DEBUG: BolaDeNieve creada en (" + posX + ", " + posY + ") con dirección " + direccionActual);
        notificarObserverGrafico();
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.aumentarNieve(danio);
        desaparecer();
    }

    // ✅ ACTUALIZACIÓN SINCRÓNICA (llamada desde GameLoop)
    @Override
    public void actualizar() {
        if (!activo) return;
        
        actualizacionesVivo++;
        
        // Verificar tiempo de vida
        if (actualizacionesVivo > MAX_ACTUALIZACIONES) {
            desaparecer();
            return;
        }
        
        // Movimiento
        float dx = (direccionActual == Direccion.DERECHA) ? velocidad : -velocidad;
        setPosX(posX + dx);
        actualizarHitbox();
        
        // Notificar cambios
        notificarObserverMovimiento();
        notificarObserverGrafico();
    }

    @Override
    public void desaparecer() {
        if (!activo) return; // Evitar múltiples llamadas
        
        activo = false;
        
        if (mapeoPosiciones != null) {
            mapeoPosiciones.eliminarEntidad(this);
        }
        
        notificarObserverGrafico();
        System.out.println("DEBUG: BolaDeNieve desaparecida");
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    // ==================== COLISIONES ====================
    
    @Override
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Pared p) {
        desaparecer();
    }

    @Override
    public void colisionarCon(Jugador j) {
        // Si el jugador es el dueño, ignorar colisión
        if (duenio == j) {
            System.out.println("DEBUG: BolaDeNieve ignorando colisión con su propietario");
            return;
        }
        System.out.println("DEBUG: BolaDeNieve impactando jugador enemigo");
    }

    // ==================== GETTERS ====================
    
    public int getFuerza() {
        return danio;
    }
    
    public Personaje getDuenio() {
        return duenio;
    }
    
    public int getActualizacionesVivo() {
        return actualizacionesVivo;
    }
}