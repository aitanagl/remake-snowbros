package Fabricas;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.Direccion;
import CapaLogica.ClaveSkinEntidad;
import Fabricas.ClaveFabricaSprites;

public class FabricaSpritesManager {
    protected static FabricaSprites fabricaElegida;
    
    /*private FabricaSpritesManager() {
        fabricaElegida = FabricaSpritesManager.getfabricasprites(ClaveFabricaSprites.ORIGINALES);
    }*/

    public static synchronized void setDominioSprites(ClaveFabricaSprites dominioElegido) {
        if(dominioElegido.equals(ClaveFabricaSprites.ORIGINALES)) {
            fabricaElegida = new FabricaSpritesOriginales();
        }
        else 
        if(dominioElegido.equals(ClaveFabricaSprites.ALTERNATIVOS))
            fabricaElegida = new FabricaSpritesAlternativos();
    }
    
    public static synchronized FabricaSprites getfabricasprites() {
        //return fabricaElegida;
        
        //BORREN lo de abajo una vez que estén los botones que setean un dominio!

        if(fabricaElegida==null)
            fabricaElegida = new FabricaSpritesOriginales();

        return fabricaElegida;
    }

    public void inicializarRoperos() {
        fabricaElegida.inicializarRoperos();
    }

//===========INICIALIZACION ROPEROS INVIDIVIDUALES===========

    public void inicializarRoperoJugador() {
        fabricaElegida.inicializarRoperos();
    }

    public void inicializarRoperoDemonioRojo() {
        fabricaElegida.inicializarRoperos();
    }

    public void inicializarRoperoRanaDeFuego() {
        fabricaElegida.inicializarRoperos();
    }

    public void inicializarRoperoTrollAmarillo() {
        fabricaElegida.inicializarRoperos();
    }

    public void inicializarRoperoCalabaza() {
        fabricaElegida.inicializarRoperoCalabaza();
    }

    public void inicializarRoperoFantasma() {
        fabricaElegida.inicializarRoperoFantasma();
    }

    public void inicializarRoperoEstructura() {
        fabricaElegida.inicializarRoperoEstructura();
    }

    public void inicializarRoperoBolaDeNieve() {
        fabricaElegida.inicializarRoperoBolaDeNieve();
    }

    public void inicializarRoperoPowerUp() {
        fabricaElegida.inicializarRoperoPowerUp();
    }

    public void inicializarRoperoProyectil() {
        fabricaElegida.inicializarRoperoProyectil();
    }


//===========ROPEROS ENTIDADES===========
    
    public Sprite roperoJugador(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoJugador(direccion, estado);
    }

    public Sprite roperoDemonioRojo(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoDemonioRojo(direccion, estado);
    }

    public Sprite roperoRanaDeFuego(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoRanaDeFuego(direccion, estado);
    }

    public Sprite roperoTrollAmarillo(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoTrollAmarillo(direccion, estado);
    }

    public Sprite roperoCalabaza(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoCalabaza(direccion, estado);
    }

    public Sprite roperoFantasma(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoFantasma(direccion, estado);
    }

    public Sprite roperoEstructura(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoEstructura(direccion, estado);
    }

    public Sprite roperoBolaDeNieve(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoBolaDeNieve(direccion, estado);
    }

    public Sprite roperoPowerUp(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoPowerUp(direccion, estado);
    }

    public Sprite roperoProyectil(Direccion direccion, ClaveSkinEntidad estado) {
        return fabricaElegida.roperoProyectil(direccion, estado);
    }

    
//===========METODOS CREAR ENTIDAD===========

    public Sprite crearJugador() {
        return fabricaElegida.crearJugador();
    }

    public Sprite crearTrollAmarillo() {
        return fabricaElegida.crearTrollAmarillo();
    }

    public Sprite crearDemonioRojo() {
        return fabricaElegida.crearDemonioRojo();
    }

    public Sprite crearRanaDeFuego() {
        return fabricaElegida.crearRanaDeFuego();
    }

    public Sprite crearCalabaza() {
        return fabricaElegida.crearCalabaza();
    }

    public Sprite crearFantasma() {
        return fabricaElegida.crearFantasma();
    }

    public Sprite crearKamakichi() {
        return fabricaElegida.crearKamakichi();
    }

    public Sprite crearMoghera() {
        return fabricaElegida.crearMoghera();
    }

    public Sprite crearPocionAzul() {
        return fabricaElegida.crearPocionAzul();
    }

    public Sprite crearPocionVerde() {
        return fabricaElegida.crearPocionVerde();
    }

    public Sprite crearPocionRoja() {
        return fabricaElegida.crearPocionRoja();
    }

    public Sprite crearVida() {
        return fabricaElegida.crearVida();
    }

    public Sprite crearFruta() {
        return fabricaElegida.crearFruta();
    }

    public Sprite crearBolaDeNieve(Direccion direccionDuenio) {
        return fabricaElegida.crearBolaDeNieve(direccionDuenio);
    }

    public Sprite crearFuego() {
        return fabricaElegida.crearFuego();
    }

    public Sprite crearBomba() {
        return fabricaElegida.crearBomba();
    }
   
    public Sprite crearPlataforma() {
        return fabricaElegida.crearPlataforma();
    }

    public Sprite crearPlataformaMovil() {
        return fabricaElegida.crearPlataformaMovil();
    }

    public Sprite crearPlataformaQuebradiza() {
        return fabricaElegida.crearPlataformaQuebradiza();
    }

    public Sprite crearPlataformaTrampa() {
        return fabricaElegida.crearPlataformaTrampa();
    }

    public Sprite crearPlataformaResbaladiza() {
        return fabricaElegida.crearPlataformaResbaladiza();
    }

    public Sprite crearEscalera() {
        return fabricaElegida.crearEscalera();
    }

    public Sprite crearPared() {
        return fabricaElegida.crearPared();
    }

    public String crearPathIcon(String nombreclase) {
        return fabricaElegida.crearPathIcon(nombreclase);
    }
}