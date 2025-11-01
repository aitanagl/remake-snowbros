package Fabricas;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;

public class FabricaSprites {
    protected String rutaACarpeta;
    private static FabricaSprites fabricasprites;

    protected Map<ClaveSprite, String> roperojugador;
    protected Map<ClaveSprite, String> roperodemoniorojo;
    protected Map<ClaveSprite, String> roperoranadefuego;
    protected Map<ClaveSprite, String> roperotrollamarillo;
    protected Map<ClaveSprite, String> roperoestructura;
    protected Map<ClaveSprite, String> roperoboladenieve;
    protected Map<ClaveSprite, String> roperopowerup;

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
        inicializarRoperoEstructura();
        inicializarRoperoBolaDeNieve();
        inicializarRoperoPowerUp();
    }

    private void inicializarRoperoJugador() {
        roperojugador = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "Jugador/";

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO), ruta + "nick_quieto_der.png");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.QUIETO), ruta + "nick_quieto_izq.png");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.CAMINANDO), ruta + "nick_caminando_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.CAMINANDO), ruta + "nick_caminando_izq.gif");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.BAILANDO), ruta + "nick_emote1.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.BAILANDO), ruta + "nick_emote1.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.GUIÑANDO), ruta + "nick_wink_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.GUIÑANDO), ruta + "nick_wink_izq.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.SALTANDO), ruta + "nick_saltando_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.SALTANDO), ruta + "nick_saltando_izq.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.MURIENDO), ruta + "nick_muriendo.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.MURIENDO), ruta + "nick_muriendo.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.INVISIBLE), ruta + "nick_quieto_der.png");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.INVISIBLE), ruta + "nick_quieto_der.png");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.CAYENDO), ruta + "nick_cayendo_derecha.png");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.CAYENDO), ruta + "nick_cayendo_izquierda.png");
    }

    public void inicializarRoperoDemonioRojo() {
        roperodemoniorojo = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "DemonioRojo/";

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO), ruta + "demonio_rojo_quieto.png");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.QUIETO), ruta + "demonio_rojo_quieto.png");

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_derecha.gif");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_izquierda.gif");

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.SALTANDO), ruta + "demonio_rojo_saltando_derecha.gif");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.SALTANDO), ruta + "demonio_rojo_saltando_izquierda.gif");     
    }

    public void inicializarRoperoRanaDeFuego() {
        roperoranadefuego = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "RanaDeFuego/";

        roperoranadefuego.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
        roperoranadefuego.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
    }

    public void inicializarRoperoTrollAmarillo() {
        roperotrollamarillo = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "TrollAmarillo/";

        roperotrollamarillo.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO), ruta + "troll_amarillo_quieto.png");
        roperotrollamarillo.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.QUIETO), ruta + "troll_amarillo_quieto.png");
    }

    public void inicializarRoperoEstructura() {
        roperoestructura = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "Plataforma/";

        roperoestructura.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.EXTREMO), ruta + "plataforma_derecha.png");
        roperoestructura.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.EXTREMO), ruta + "plataforma_izquierda.png");
        
        roperoestructura.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.MEDIO), ruta + "plataforma_medio.png");
        roperoestructura.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.MEDIO), ruta + "plataforma_medio.png");
        
        roperoestructura.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.PARED), ruta + "pared.png");
        roperoestructura.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.PARED), ruta + "pared.png");
    }

    public void inicializarRoperoBolaDeNieve() {
        roperoboladenieve = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "BolaDeNieve/";

        roperoboladenieve.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO), ruta + "bolaNieveDERECHA.gif");
        roperoboladenieve.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.QUIETO), ruta + "BolaNieveIZQUIERDA.gif");
        roperoboladenieve.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.CONGELADO), ruta + "bolaNieveDERECHA.gif");
        roperoboladenieve.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.CONGELADO), ruta + "BolaNieveIZQUIERDA.gif");
    }

    public void inicializarRoperoPowerUp() {
        roperopowerup = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "PowerUp/";

        roperopowerup.put(new ClaveSprite(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO), ruta + "pocion_verde.png");
        roperopowerup.put(new ClaveSprite(Direccion.IZQUIERDA, ClaveSkinsEntidad.QUIETO), ruta + "pocion_verde.png");
    }   


    
    public Sprite roperoJugador(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperojugador.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoDemonioRojo(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperodemoniorojo.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoRanaDeFuego(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperoranadefuego.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoTrollAmarillo(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperotrollamarillo.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoEstructura(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperoestructura.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoBolaDeNieve(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperoboladenieve.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

        public Sprite roperoPowerUp(Direccion direccion, ClaveSkinsEntidad estado) {
        String ruta = roperopowerup.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }



    public Sprite crearJugador() {
        return roperoJugador(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO);
    }

    public Sprite crearTrollAmarillo() {
        return roperoTrollAmarillo(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO);
    }

    public Sprite crearDemonioRojo() {
        return roperoDemonioRojo(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO);
    }

    public Sprite crearRanaDeFuego() {
        return roperoRanaDeFuego(Direccion.DERECHA, ClaveSkinsEntidad.QUIETO);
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
        String rutaCompleta = rutaACarpeta + "PoWerUp/PocionAzul/pocion_azul.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = rutaACarpeta + "PowerUp/PocionVerde/pocion_verde.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionRoja() {
        String rutaCompleta = rutaACarpeta + "PocionRoja/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearVida() {
        String rutaCompleta = rutaACarpeta + "Vida/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBolaDeNieve(Direccion direccionDuenio) {
        return roperoBolaDeNieve(direccionDuenio, ClaveSkinsEntidad.QUIETO);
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
        return roperoEstructura(Direccion.DERECHA, ClaveSkinsEntidad.MEDIO);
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
                return rutaACarpeta + "TrollAmarillo/troll_amarillo_quieto.png";

            case "DemonioRojo":
                return rutaACarpeta + "DemonioRojo/demonio_rojo_quieto.png";

            case "Pared":
                return rutaACarpeta + "Pared/pared.png";

            case "Plataforma":
                return rutaACarpeta + "Plataforma/plataforma.png";
        
            default:
                break;
        }

        return "Hola";
    }
}