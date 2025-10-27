package Fabricas;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

public class FabricaSprites {
    protected String rutaACarpeta;
    private static FabricaSprites fabricasprites;

    protected Map<ClaveSprite, String> roperojugador;
    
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
    }

    private void inicializarRoperoJugador() {
        roperojugador = new HashMap<ClaveSprite, String>();
        String rutajugador = rutaACarpeta + "Jugador/";
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.CAMINANDO), rutajugador + "nick_caminando_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.CAMINANDO), rutajugador + "nick_caminando_izq.gif");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.QUIETO), rutajugador + "nick_quieto_der.png");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.QUIETO), rutajugador + "nick_quieto_izq.png");

        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.BAILANDO), rutajugador + "nick_emote1.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.BAILANDO), rutajugador + "nick_emote1.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.GUIÑANDO), rutajugador + "nick_wink_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.GUIÑANDO), rutajugador + "nick_wink_izq.gif");
        
        roperojugador.put(new ClaveSprite(Direccion.DERECHA, EstadoEntidad.SALTANDO), rutajugador + "nick_saltando_der.gif");
        roperojugador.put(new ClaveSprite(Direccion.IZQUIERDA, EstadoEntidad.SALTANDO), rutajugador + "nick_saltando_izq.gif");
    }

    public Sprite roperoJugador(Direccion direccion, EstadoEntidad estado) {
        String rutaDeseada = roperojugador.get(new ClaveSprite(direccion, estado));
        return new Sprite(rutaDeseada);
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