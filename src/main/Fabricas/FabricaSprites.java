package Fabricas;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

public class FabricaSprites {
    protected String rutaACarpeta;
    private static FabricaSprites fabricasprites;

    protected Map<ClaveSprite, String> roperojugador;
    protected Map<ClaveSprite, String> roperodemoniorojo;
    protected Map<ClaveSprite, String> roperoranadefuego;
    protected Map<ClaveSprite, String> roperotrollamarillo;
    protected Map<ClaveSprite, String> roperoplataforma;
    protected Map<ClaveSprite, String> roperoboladenieve;
    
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
        inicializarRoperoPlataforma();
        inicializarRoperoBolaDeNieve();
    }

    private void inicializarRoperoJugador() {
        roperojugador = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "Jugador/";
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.CAMINANDO), ruta + "nick_caminando_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.CAMINANDO), ruta + "nick_caminando_izq.gif");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), ruta + "nick_quieto_der.png");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), ruta + "nick_quieto_izq.png");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.BAILANDO), ruta + "nick_emote1.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.BAILANDO), ruta + "nick_emote1.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.GUIÑANDO), ruta + "nick_wink_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.GUIÑANDO), ruta + "nick_wink_izq.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.SALTANDO), ruta + "nick_saltando_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.SALTANDO), ruta + "nick_saltando_izq.gif");
    }

    public void inicializarRoperoDemonioRojo() {
        roperodemoniorojo = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "DemonioRojo/";

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), ruta + "demonio_rojo_quieto.png");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), ruta + "demonio_rojo_quieto.png");

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_derecha.gif");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_izquierda.gif");

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");

        roperodemoniorojo.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.SALTANDO), ruta + "demonio_rojo_saltando_derecha.gif");
        roperodemoniorojo.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.SALTANDO), ruta + "demonio_rojo_saltando_izquierda.gif");     
    }

    public void inicializarRoperoRanaDeFuego() {
        roperoranadefuego = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "RanaDeFuego/";

        roperoranadefuego.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
        roperoranadefuego.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), ruta + "rana_de_fuego_quieta.png");
    }

    public void inicializarRoperoTrollAmarillo() {
        roperotrollamarillo = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "TrollAmarillo/";

        roperotrollamarillo.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), ruta + "troll_amarillo_quieto.png");
        roperotrollamarillo.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), ruta + "troll_amarillo_quieto.png");
    }

    public void inicializarRoperoPlataforma() {
        roperoplataforma = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "Plataforma/";

        roperoplataforma.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), ruta + "plataforma.png");
        roperoplataforma.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), ruta + "plataforma.png");
        
        roperoplataforma.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.PARED), ruta + "pared.png");
        roperoplataforma.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.PARED), ruta + "pared.png");
    }

    public void inicializarRoperoBolaDeNieve() {
        roperoboladenieve = new HashMap<ClaveSprite, String>();
        String ruta = rutaACarpeta + "BolaDeNieve/";

        roperoboladenieve.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), ruta + "bola_de_nieve_girando.gif");
        roperoboladenieve.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), ruta + "bola_de_nieve_girando.gif");
    }


    
    public Sprite roperoJugador(Direccion direccion, EstadoEntidad estado) {
        String ruta = roperojugador.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoDemonioRojo(Direccion direccion, EstadoEntidad estado) {
        String ruta = roperodemoniorojo.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoRanaDeFuego(Direccion direccion, EstadoEntidad estado) {
        String ruta = roperoranadefuego.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoTrollAmarillo(Direccion direccion, EstadoEntidad estado) {
        String ruta = roperotrollamarillo.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoPlataforma(Direccion direccion, EstadoEntidad estado) {
        String ruta = roperoplataforma.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoBolaDeNieve(Direccion direccion, EstadoEntidad estado) {
        String ruta = roperoboladenieve.get(new ClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }



    public Sprite crearJugador() {
        //String rutaCompleta = rutaACarpeta + "Jugador/nick_caminando1.png";
        return new Sprite(rutaACarpeta + "Jugador/nick_quieto_der.png");
    }

    public Sprite crearTrollAmarillo() {
        String rutaCompleta = rutaACarpeta + "TrollAmarillo/troll_amarillo_quieto.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearDemonioRojo() {
        String rutaCompleta = rutaACarpeta + "DemonioRojo/demonio_rojo_quieto.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearRanaDeFuego() {
        String rutaCompleta = rutaACarpeta + "RanaDeFuego/rana_de_fuego_quieta.png";
        return new Sprite(rutaCompleta);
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
        String rutaCompleta = rutaACarpeta + "PocionAzul/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = rutaACarpeta + "PocionVerde/";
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

    public Sprite crearBolaDeNieve() {
        String rutaCompleta = rutaACarpeta + "BolaDeNieve/bola_de_nieve.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFuego() {
        String rutaCompleta = rutaACarpeta + "Fuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBomba() {
        String rutaCompleta = rutaACarpeta + "Bomba/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEnemigoBola() {
        String rutaCompleta = rutaACarpeta + "EnemigoBola/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataforma() {
        String rutaCompleta = rutaACarpeta + "Plataforma/plataforma.png";
        return new Sprite(rutaCompleta);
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
        String rutaCompleta = rutaACarpeta + "Pared/pared.png";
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