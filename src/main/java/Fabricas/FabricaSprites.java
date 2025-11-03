package Fabricas;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import CapaLogica.ClaveSkinEntidad;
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
        rutaACarpeta = "/Assets/Sprites/";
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

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "nick_quieto_der.png"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "nick_quieto_izq.png"));

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), getResourcePath(ruta + "nick_caminando_der.gif"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), getResourcePath(ruta +"nick_caminando_izq.gif"));

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BAILANDO), getResourcePath(ruta + "nick_emote1.gif"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BAILANDO), getResourcePath(ruta + "nick_emote1.gif"));
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.GUIÑANDO), getResourcePath(ruta + "nick_wink_der.gif"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.GUIÑANDO), getResourcePath(ruta + "nick_wink_izq.gif"));
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), getResourcePath(ruta + "nick_saltando_der.gif"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), getResourcePath(ruta + "nick_saltando_izq.gif"));
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), getResourcePath(ruta + "nick_muriendo.gif"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), getResourcePath(ruta + "nick_muriendo.gif"));
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.INVISIBLE), getResourcePath(ruta + "nick_quieto_der.png"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.INVISIBLE), getResourcePath(ruta + "nick_quieto_der.png"));

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAYENDO), getResourcePath(ruta + "nick_cayendo_derecha.png"));
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAYENDO), getResourcePath(ruta + "nick_cayendo_izquierda.png"));
    }

    public void inicializarRoperoDemonioRojo() {
        roperodemoniorojo = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "DemonioRojo/";

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "demonio_rojo_quieto.png"));
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "demonio_rojo_quieto.png"));

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), getResourcePath(ruta + "demonio_rojo_caminando_derecha.gif"));
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), getResourcePath(ruta + "demonio_rojo_caminando_izquierda.gif"));

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), getResourcePath(ruta + "demonio_rojo_muriendo.gif"));
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), getResourcePath(ruta + "demonio_rojo_muriendo.gif"));

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), getResourcePath(ruta + "demonio_rojo_saltando_derecha.gif"));
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), getResourcePath(ruta +"demonio_rojo_saltando_izquierda.gif"));     
    }

    public void inicializarRoperoRanaDeFuego() {
        roperoranadefuego = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "RanaDeFuego/";

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "rana_de_fuego_quieta_derecha.png"));
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "rana_de_fuego_quieta_izquierda.png"));
    }

    public void inicializarRoperoTrollAmarillo() {
        roperotrollamarillo = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "TrollAmarillo/";

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta +"troll_amarillo_quieto.png"));
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "troll_amarillo_quieto.png"));
    }

    public void inicializarRoperoCalabaza() {
        roperocalabaza = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Calabaza/";

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
    }

    public void inicializarRoperoFantasma() {
        roperofantasma = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Fantasma  /";

        roperofantasma.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
        roperofantasma.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
    }

    public void inicializarRoperoEstructura() {
        roperoestructura = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Plataforma/";

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.EXTREMO),getResourcePath(ruta + "plataforma_derecha.png"));
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.EXTREMO), getResourcePath(ruta + "plataforma_izquierda.png"));
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MEDIO), getResourcePath(ruta + "plataforma_medio.png"));
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MEDIO), getResourcePath(ruta + "plataforma_medio.png"));
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.PARED), getResourcePath(ruta +"pared.png"));
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.PARED), getResourcePath(ruta + "pared.png"));
    }

    public void inicializarRoperoBolaDeNieve() {
        roperoboladenieve = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "BolaDeNieve/";

        roperoboladenieve.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "bolaNieveDERECHA.gif"));
        roperoboladenieve.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "BolaNieveIZQUIERDA.gif"));
        roperoboladenieve.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CONGELADO), getResourcePath(ruta + "bolaNieveDERECHA.gif"));
        roperoboladenieve.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CONGELADO), getResourcePath(ruta + "BolaNieveIZQUIERDA.gif"));
    }

    public void inicializarRoperoPowerUp() {
        roperopowerup = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "PowerUp/";

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "pocion_verde.gif"));
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), getResourcePath(ruta + "pocion_verde.gif"));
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
        String rutaCompleta = getResourcePath(rutaACarpeta + "Calabaza/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFantasma() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Fantasma/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearKamakichi() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Kamakichi/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearMoghera() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Moghera/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionAzul() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PoWerUp/pocion_azul.gif");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PowerUp/pocion_verde.gif");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionRoja() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PowerUp/pocion_roja.gif");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearVida() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PowerUp/Vida/vida.png");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBolaDeNieve(Direccion direccionDuenio) {
        return roperoBolaDeNieve(direccionDuenio, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearFuego() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Fuego/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBomba() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Bomba/");
        return new Sprite(rutaCompleta);
    }

   
    public Sprite crearPlataforma() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.MEDIO);
    }

    public Sprite crearPlataformaMovil() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PlataformaMovil/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaQuebradiza() {
        String rutaCompleta = getResourcePath(rutaACarpeta+ "PlataformaQuebradiza/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaTrampa() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PlataformaTrampa/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaResbaladiza() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "PlataformaResbaladiza/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEscalera() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Escalera/");
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPared() {
        String rutaCompleta = getResourcePath(rutaACarpeta + "Plataforma/pared.png");
        return new Sprite(rutaCompleta);
    }

    public String crearPathIcon(String nombreclase) {
        switch (nombreclase) {
            case "Jugador":
                return rutaACarpeta + "Jugador/nick_quieto_der.png";

            case "TrollAmarillo":
                return rutaACarpeta + "TrollAmarillo/troll_amarillo_quieto.png";

            case "DemonioRojo":
                return rutaACarpeta + "DemonioRojo/demonio_rojo_quieto.png";

            case "Pared":
                return rutaACarpeta + "Plataforna/pared.png";

            case "Plataforma":
                return rutaACarpeta + "Plataforma/plataforma.png";
        
            default:
                break;
        }

        return "Hola";
    }

    private String getResourcePath(String ruta) {
        URL url = getClass().getResource(ruta);
        if (url == null) {
            throw new RuntimeException("Recurso no encontrado: " + ruta);
        }
        return url.toExternalForm();
    }
}