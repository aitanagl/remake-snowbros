package Fabricas;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.Direccion;
import CapaLogica.ClaveSkinEntidad;

public class FabricaSprites {
    protected String rutaACarpeta;
    private static FabricaSprites fabricasprites;

    protected Map<PairClaveSprite, String> roperojugador;
    protected Map<PairClaveSprite, String> roperodemoniorojo;
    protected Map<PairClaveSprite, String> roperoranadefuego;
    protected Map<PairClaveSprite, String> roperotrollamarillo;
    protected Map<PairClaveSprite, String> roperocalabaza;
    protected Map<PairClaveSprite, String> roperofantasma;   
    protected Map<PairClaveSprite, String> roperoestructura;
    protected Map<PairClaveSprite, String> roperoboladenieve;
    protected Map<PairClaveSprite, String> roperopowerup; 

    private FabricaSprites() {
        rutaACarpeta = "resources/Assets/Sprites/";
        inicializarRoperos();
    }
    
    public static synchronized FabricaSprites getfabricasprites() {
        if (fabricasprites == null) {
            fabricasprites = new FabricaSprites();
        }
        return fabricasprites;
    }

    
    private void inicializarRoperos() {
        inicializarRoperoJugador();
        inicializarRoperoDemonioRojo();
        inicializarRoperoRanaDeFuego();
        inicializarRoperoTrollAmarillo();
        inicializarRoperoCalabaza();
        inicializarRoperoFantasma();
        inicializarRoperoEstructura();
        inicializarRoperoBolaDeNieve();
        inicializarRoperoPowerUp();
    }

    private void inicializarRoperoJugador() {
        roperojugador = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Jugador/";

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "nick_quieto_der.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "nick_quieto_izq.png");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "nick_caminando_der.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "nick_caminando_izq.gif");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BAILANDO), ruta + "nick_emote1.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BAILANDO), ruta + "nick_emote1.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.GUIÑANDO), ruta + "nick_wink_der.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.GUIÑANDO), ruta + "nick_wink_izq.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "nick_saltando_der.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "nick_saltando_izq.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "nick_muriendo.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "nick_muriendo.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.INVISIBLE), ruta + "nick_quieto_der.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.INVISIBLE), ruta + "nick_quieto_der.png");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAYENDO), ruta + "nick_cayendo_derecha.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAYENDO), ruta + "nick_cayendo_izquierda.png");
    }

    public void inicializarRoperoDemonioRojo() {
        roperodemoniorojo = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "DemonioRojo/";

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "demonio_rojo_caminando_derecha.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "demonio_rojo_caminando_izquierda.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_derecha.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_izquierda.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "demonio_rojo_saltando_derecha.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "demonio_rojo_saltando_izquierda.gif");     
    }

    public void inicializarRoperoRanaDeFuego() {
        roperoranadefuego = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "RanaDeFuego/";

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta_derecha.png");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta_izquierda.png");
    }

    public void inicializarRoperoTrollAmarillo() {
        roperotrollamarillo = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "TrollAmarillo/";

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "troll_amarillo_quieto_derecha.png");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "troll_amarillo_quieto_izquierda.png");
    }

    public void inicializarRoperoCalabaza() {
        roperocalabaza = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Calabaza/";

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "calabaza_derecha.gif");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "calabaza_izquierda.gif");
    }

    public void inicializarRoperoFantasma() {
        roperofantasma = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Fantasma/";

        roperofantasma.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "fantasma_derecha.gif");
        roperofantasma.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "fantasma_izquierda.gif");
    }

    public void inicializarRoperoEstructura() {
        roperoestructura = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Plataforma/";

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.EXTREMO), ruta + "plataforma_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.EXTREMO), ruta + "plataforma_izquierda.png");
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MEDIO), ruta + "plataforma_medio.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MEDIO), ruta + "plataforma_medio.png");
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.PARED), ruta + "pared.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.PARED), ruta + "pared.png");
    }

    public void inicializarRoperoBolaDeNieve() {
        roperoboladenieve = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "BolaDeNieve/";

        roperoboladenieve.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "bolaNieveDERECHA.gif");
        roperoboladenieve.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "BolaNieveIZQUIERDA.gif");
        roperoboladenieve.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CONGELADO), ruta + "bolaNieveDERECHA.gif");
        roperoboladenieve.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CONGELADO), ruta + "BolaNieveIZQUIERDA.gif");
    }

    public void inicializarRoperoPowerUp() {
        roperopowerup = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "PowerUp/";

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "pocion_verde.png");
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "pocion_verde.png");
    }   


    
    public Sprite roperoJugador(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperojugador.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoDemonioRojo(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperodemoniorojo.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoRanaDeFuego(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoranadefuego.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoTrollAmarillo(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperotrollamarillo.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoCalabaza(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperocalabaza.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoFantasma(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperofantasma.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoEstructura(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoestructura.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoBolaDeNieve(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoboladenieve.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

        public Sprite roperoPowerUp(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperopowerup.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }



    public Sprite crearJugador() {
        return roperoJugador(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearTrollAmarillo() {
        return roperoTrollAmarillo(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearDemonioRojo() {
        return roperoDemonioRojo(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearRanaDeFuego() {
        return roperoRanaDeFuego(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearCalabaza() {
        String rutaCompleta = rutaACarpeta + "Calabaza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFantasma() {
        String rutaCompleta = rutaACarpeta + "Fantasma/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearKamakichi() {
        String rutaCompleta = rutaACarpeta + "Kamakichi/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearMoghera() {
        String rutaCompleta = rutaACarpeta + "Moghera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionAzul() {
        String rutaCompleta = rutaACarpeta + "PoWerUp/pocion_azul.gif";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = rutaACarpeta + "PowerUp/pocion_verde.gif";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionRoja() {
        String rutaCompleta = rutaACarpeta + "PowerUp/pocion_roja.gif";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearVida() {
        String rutaCompleta = rutaACarpeta + "Vida/vida.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBolaDeNieve(Direccion direccionDuenio) {
        return roperoBolaDeNieve(direccionDuenio, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearFuego() {
        String rutaCompleta = rutaACarpeta + "Fuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBomba() {
        String rutaCompleta = rutaACarpeta + "Bomba/";
        return new Sprite(rutaCompleta);
    }

   
    public Sprite crearPlataforma() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.MEDIO);
    }

    public Sprite crearPlataformaMovil() {
        String rutaCompleta = rutaACarpeta + "PlataformaMovil/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaQuebradiza() {
        String rutaCompleta = rutaACarpeta + "PlataformaQuebradiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaTrampa() {
        String rutaCompleta = rutaACarpeta + "PlataformaTrampa/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaResbaladiza() {
        String rutaCompleta = rutaACarpeta + "PlataformaResbaladiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEscalera() {
        String rutaCompleta = rutaACarpeta + "Escalera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPared() {
        String rutaCompleta = rutaACarpeta + "Plataforma/pared.png";
        return new Sprite(rutaCompleta);
    }

    public String crearPathIcon(String nombreclase) {
        switch (nombreclase) {
            case "Jugador":
                return rutaACarpeta + "Jugador/nick_quieto_der.png";

            case "TrollAmarillo":
                return rutaACarpeta + "TrollAmarillo/troll_amarillo_quieto_izquierda.png";

            case "DemonioRojo":
                return rutaACarpeta + "DemonioRojo/demonio_rojo_caminando_derecha.gif";

            case "Pared":
                return rutaACarpeta + "Pared/pared.png";

            case "Plataforma":
                return rutaACarpeta + "Plataforma/plataforma_medio.png";
        
            default:
                break;
        }

        return "Hola";
    }
}