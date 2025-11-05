package EntidadesJuego.Proyectil;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Juego.EntidadJuego;
 

public class BolaDeNieve extends Proyectil {
  private float velocidadVertical;
  private float gravedad;
  private float posYInicial;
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
        this.posYInicial=posiciones[1];
        this.velocidadVertical=-3.5f;
        this.gravedad=0.2f;
        notificarObserverGrafico();
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.aumentarNieve(danio);
        desaparecer();
    }

    @Override
    public void actualizar() {
        if (activo) {
            float dx = (direccionActual == Direccion.DERECHA) ? velocidad : -velocidad;            
            setPosX(posX + dx);
            velocidadVertical+=gravedad;
            setPosY(posY+velocidadVertical);
            actualizarHitbox();
            notificarObserverMovimiento();
            notificarObserverGrafico();
            
            // Opcional: Desaparecer si sale de pantalla
            if (posX < -100 || posX > 900 || posY>posYInicial+100) {
                System.out.println("DEBUG: Proyectil fuera de pantalla, desapareciendo");
                desaparecer();
            }
        }
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
      claveSkinActual = estado;
      Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, claveSkinActual);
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
    @Override
    public void colisionarCon(Enemigo enemigo){
      enemigo.colisionarCon(this);
    }
    public int getFuerza() {
      return danio;
    }

    
}
