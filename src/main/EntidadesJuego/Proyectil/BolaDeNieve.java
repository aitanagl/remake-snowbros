package EntidadesJuego.Proyectil;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Juego.EntidadJuego;
 

public class BolaDeNieve extends Proyectil {

    public BolaDeNieve(float[] posiciones, Direccion direccionDuenio) {
        super(posiciones);
        spriteActual = fabricasprites.crearBolaDeNieve(direccionDuenio);
        if (spriteActual != null) {
            this.ancho = spriteActual.getWidth();
            this.alto = spriteActual.getHeight();
            actualizarHitbox();
        }
        
        danio=1;
        velocidad=5;
        duenio=Jugador.getInstance();
        activo=true;
        this.direccionActual = duenio.getDireccionActual();
        System.out.println("DEBUG: BolaDeNieve creada en (" + posX + ", " + posY + 
                         ") con dirección " + direccionActual);
        notificarObserverGrafico();
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.aumentarNieve(danio);
        desaparecer();
    }

    @Override
    public void actualizar() {
        System.out.println("DEBUG: BolaDeNieve.actualizar() - activo: " + activo + ", pos: " + posX);
        
        if (activo) {
            float dx = (direccionActual == Direccion.DERECHA) ? velocidad : -velocidad;
            System.out.println("DEBUG: Moviendo proyectil - dx: " + dx + ", direccion: " + direccionActual);
            
            setPosX(posX + dx);
            actualizarHitbox();
            notificarObserverMovimiento();
            notificarObserverGrafico();
            
            // Opcional: Desaparecer si sale de pantalla
            if (posX < -100 || posX > 900) {
                System.out.println("DEBUG: Proyectil fuera de pantalla, desapareciendo");
                desaparecer();
            }
        }
    }

    public void spriteAutomatico(ClaveSkinsEntidad estado) {
      estadoActual = estado;
      Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual);
      setSpriteActual(nuevosprite);
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
      j.colisionarCon(this);
    }
    public void colisionarCon(Pared p){
      desaparecer();
    }
    @Override
    public void colisionarCon(Jugador j) {
        // No hacer nada - los proyectiles del jugador no le afectan
        System.out.println("DEBUG: BolaDeNieve ignorando colisión con Jugador");
    }
    public int getFuerza() {
      return danio;
    }

    
}
