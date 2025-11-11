package EntidadesJuego.Personaje.Enemigo;

import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Proyectil.BolaDeNieve;

public class Moghera extends Jefe {
    
    public Moghera(float[] posiciones) {
        super(posiciones);
        System.out.println("new moghera en posicion: " + posiciones[0] + ", " + posiciones[1]);
        
        // Obtener la fábrica de sprites
        FabricaSprites fabricaSprites = FabricaSpritesManager.getfabricasprites();
        
        if(fabricaSprites == null) {
            System.err.println("ERROR: FabricaSprites es null!");
            return;
        }
        
        // Crear el sprite inicial
        spriteActual = fabricaSprites.crearMoghera();
        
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
        setClaveSkinActual(estado);
        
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
            System.out.println("Moghera cambió a estado: " + estado);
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
        if(contadorNieve >= resistenciaFase2 && claveSkinActual == ClaveSkinEntidad.MUERTO){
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
        
        contadorNieve += b.getFuerza();
        System.out.println("Moghera recibió nieve. Contador: " + contadorNieve + "/" + resistencia);
        
        FabricaSprites fabricaSprites = FabricaSpritesManager.getfabricasprites();
        
        if(fabricaSprites == null) {
            System.err.println("ERROR: FabricaSprites es null en colisionarCon!");
            return;
        }
        
        // Fase 1: Congelado
        if(contadorNieve >= resistencia && claveSkinActual != ClaveSkinEntidad.MURIENDO){
            System.out.println("Moghera entrando en fase MURIENDO");
            setClaveSkinActual(ClaveSkinEntidad.MURIENDO);
            spriteActual = fabricaSprites.roperoMoghera(direccionActual, claveSkinActual);
            
            if(spriteActual != null) {
                ancho = spriteActual.getWidth();
                alto = spriteActual.getHeight();
                hitbox.setSize(ancho, alto);
            }
            contadorNieve = 0;
        }
        
        // Fase 2: Muerte
        if(contadorNieve >= resistenciaFase2 && claveSkinActual == ClaveSkinEntidad.MURIENDO){
            System.out.println("Moghera entrando en fase MUERTO");
            setClaveSkinActual(ClaveSkinEntidad.MUERTO);
            spriteActual = fabricaSprites.roperoMoghera(direccionActual, claveSkinActual);
            
            if(spriteActual != null) {
                ancho = spriteActual.getWidth();
                alto = spriteActual.getHeight();
                hitbox.setSize(ancho, alto);
            }
        }
    }
}