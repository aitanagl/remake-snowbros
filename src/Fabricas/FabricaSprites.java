package Fabricas;

public class FabricaSprites {
    protected String rutaACarpeta;
    private static FabricaSprites fabricasprites;
    
    private FabricaSprites() {}
    
    public static synchronized FabricaSprites getfabricasprites() {
        if (fabricasprites == null) {
            fabricasprites = new FabricaSprites();
        }
        return fabricasprites;
    }

    public Sprite crearJugador() {
        //String rutaCompleta = "/Assets/Sprites/Jugador/nick_caminando1.png";
        return new Sprite("/Assets/Sprites/Jugador/nick_caminando1.png");
    }

    public Sprite crearTrollAmarillo() {
        String rutaCompleta = "/Assets/Sprites/TrollAmarillo/troll_amarillo_quieto.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearDemonioRojo() {
        String rutaCompleta = "/Assets/Sprites/DemonioRojo/demonio_rojo_quieto.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearRanaDeFuego() {
        String rutaCompleta = "/Assets/Sprites/RanaDeFuego/rana_de_fuego_quieta.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearCalabaza() {
        String rutaCompleta = "/Assets/Sprites/Calabaza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFantasma() {
        String rutaCompleta = "/Assets/Sprites/Fantasma/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearKamakichi() {
        String rutaCompleta = "/Assets/Sprites/Kamakichi/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearMoghera() {
        String rutaCompleta = "/Assets/Sprites/Moghera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionAzul() {
        String rutaCompleta = "/Assets/Sprites/PocionAzul/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = "/Assets/Sprites/PocionVerde/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionRoja() {
        String rutaCompleta = "/Assets/Sprites/PocionRoja/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearVida() {
        String rutaCompleta = "/Assets/Sprites/Vida/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBolaDeNieve() {
        String rutaCompleta = "/Assets/Sprites/BolaDeNieve/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFuego() {
        String rutaCompleta = "/Assets/Sprites/Fuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBomba() {
        String rutaCompleta = "/Assets/Sprites/Bomba/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEnemigoBola() {
        String rutaCompleta = "/Assets/Sprites/EnemigoBola/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataforma() {
        String rutaCompleta = "/Assets/Sprites/Plataforma/plataforma.png";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaMovil() {
        String rutaCompleta = "/Assets/Sprites/PlataformaMovil/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaQuebradiza() {
        String rutaCompleta = "/Assets/Sprites/PlataformaQuebradiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaTrampa() {
        String rutaCompleta = "/Assets/Sprites/PlataformaTrampa/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaResbaladiza() {
        String rutaCompleta = "/Assets/Sprites/PlataformaResbaladiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEscalera() {
        String rutaCompleta = "/Assets/Sprites/Escalera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPared() {
        String rutaCompleta = "/Assets/Sprites/Pared/pared.png";
        return new Sprite(rutaCompleta);
    }
}