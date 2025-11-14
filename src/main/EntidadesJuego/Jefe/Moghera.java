package EntidadesJuego.Jefe;

import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Fabricas.Sprite;
import Juego.EntidadJuego;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import CapaLogica.Estados.Jefes.EstadoJefe;

public class Moghera extends Jefe {
    
    public Moghera(float[] posiciones) {
        super(posiciones);
        System.out.println("new moghera en posicion: " + posiciones[0] + ", " + posiciones[1]);
        
        if(fabricasprites == null) {
            System.err.println("ERROR: FabricaSprites es null!");
            return;
        }
        
        // Crear el sprite inicial
        spriteActual = fabricasprites.crearMoghera();
        
        if(spriteActual == null) {
            System.err.println("ERROR: spriteActual de Moghera es null!");
            System.err.println("Verificar que exista: resources/Assets/Sprites/Originales/Moghera/moghera_agachado_derecha.png");
            return;
        }
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        System.out.println("Moghera dimensiones: " + ancho + "x" + alto);
        
        // Centrar la posición
        posX -= ancho/2;
        posY -= alto/2;
        
        // Crear la hitbox
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        
        // Asegurar que está activo y visible
        setActivo(true);
        setEnSuelo(true);
        
        System.out.println("Moghera creado exitosamente en: " + posX + ", " + posY);
    }

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        
        // Obtener la fábrica cada vez que se necesite cambiar el sprite
        FabricaSprites fabricaSprites = FabricaSpritesManager.getfabricasprites();
        
        if(fabricaSprites == null) {
            System.err.println("ERROR: FabricaSprites es null en spriteAutomatico!");
            return;
        }
        
        Sprite nuevosprite = fabricaSprites.roperoMoghera(direccionActual, estado);
        
        if(nuevosprite != null) {
            setSpriteActual(nuevosprite);
            ancho = nuevosprite.getWidth();
            alto = nuevosprite.getHeight();
            hitbox.setSize(ancho, alto);
            //System.out.println("Moghera cambió a estado: " + estado);
        } else {
            System.err.println("ERROR: No se pudo cargar sprite para Moghera con estado: " + estado + " y dirección: " + direccionActual);
        }
    }

    @Override
    public void actualizar(){
        if(!isActivo()){
            return;
        }
        
        super.actualizar();
        
        // Lógica de muerte
        if(cantidadNieveActual >= resistencia){
            timeOut++;
            if(timeOut >= tiempoMuerte){
                desaparecer();
            }
        }
    }

    public void colisionarCon(BolaDeNieve b){
        if(!isActivo()) {
            return;
        }
        
        cantidadNieveActual += b.getFuerza();
        System.out.println("Moghera recibió nieve. Contador: " + cantidadNieveActual + "/" + resistencia);
        
        FabricaSprites fabricaSprites = FabricaSpritesManager.getfabricasprites();
        
        if(fabricaSprites == null) {
            System.err.println("ERROR: FabricaSprites es null en colisionarCon!");
            return;
        }
        
        // Fase 1: Congelado
        if(cantidadNieveActual >= resistencia && claveSkinActual != ClaveSkinEntidad.MURIENDO){
            System.out.println("Moghera entrando en fase MURIENDO");
            spriteActual = fabricaSprites.roperoMoghera(direccionActual, ClaveSkinEntidad.MURIENDO);
            
            if(spriteActual != null) {
                ancho = spriteActual.getWidth();
                alto = spriteActual.getHeight();
                hitbox.setSize(ancho, alto);
            }
            cantidadNieveActual = 0;
        }
    }

    @Override
    public void colisionarCon(EntidadJuego e) {}

    @Override
    public void colisionarCon(Enemigo enemigo) {}

    @Override
    public void colisionarCon(Proyectil proyectil) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Escalera escalera) {}

    @Override
    public void colisionarCon(Plataforma plataforma) {}

    @Override
    public void colisionarCon(Pared pared) {}

    @Override
    public void colisionarCon(Jugador jugador) {}

    @Override
    public void noHayColisiones() {}

    @Override
    public void colisionarCon(Jefe j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
}