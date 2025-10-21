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
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Jugador/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearTrollAmarillo() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/TrollAmarillo/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearDemonioRojo() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/DemonioRojo/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearRanaDeFuego() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/RanaDeFuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearCalabaza() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Calabaza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFantasma() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Fantasma/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearKamakichi() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Kamakichi/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearMoghera() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Moghera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionAzul() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PocionAzul/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionVerde() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PocionVerde/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPocionRoja() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PocionRoja/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearVida() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Vida/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBolaDeNieve() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/BolaDeNieve/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearFuego() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Fuego/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearBomba() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Bomba/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEnemigoBola() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/EnemigoBola/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataforma() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Plataforma/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaMovil() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PlataformaMovil/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaQuebradiza() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PlataformaQuebradiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaTrampa() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PlataformaTrampa/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPlataformaResbaladiza() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/PlataformaResbaladiza/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearEscalera() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Escalera/";
        return new Sprite(rutaCompleta);
    }

    public Sprite crearPared() {
        String rutaCompleta = rutaACarpeta + "/Assests/Sprites/Pared/";
        return new Sprite(rutaCompleta);
    }
}