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
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/TrollAmarillo/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearDemonioRojo() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/DemonioRojo/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearRanaDeFuego() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/RanaDeFuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearCalabaza() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Calabaza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFantasma() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Fantasma/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearKamakichi() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Kamakichi/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearMoghera() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Moghera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionAzul() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PocionAzul/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PocionVerde/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionRoja() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PocionRoja/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearVida() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Vida/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBolaDeNieve() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/BolaDeNieve/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFuego() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Fuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBomba() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Bomba/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEnemigoBola() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/EnemigoBola/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataforma() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Plataforma/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaMovil() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PlataformaMovil/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaQuebradiza() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PlataformaQuebradiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaTrampa() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PlataformaTrampa/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaResbaladiza() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/PlataformaResbaladiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEscalera() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Escalera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPared() {
        String rutaCompleta = rutaACarpeta + "/Assets/Sprites/Pared/";
        return new Sprite(rutaCompleta);
    }
}