package Fabricas;

import EntidadesJuego.Personaje.*;
import EntidadesJuego.Estructura.*;
import EntidadesJuego.PowerUp.*;
import EntidadesJuego.Proyectil.*;

public class FabricaEntidades {
    protected FabricaSprites fabricaSprites;

    public FabricaEntidades(FabricaSprites fabricaSprites) {
        this.fabricaSprites = fabricaSprites;
    }

    public Jugador crearJugador(int x, int y) {
        return new Jugador(fabricaSprites.crearJugador(), x, y);
    }

    public TrollAmarillo crearTrollAmarillo(int x, int y) {
        return new TrollAmarillo(fabricaSprites.crearTrollAmarillo(), x, y);
    }

    public DemonioRojo crearDemonioRojo(int x, int y) {
        return new DemonioRojo(fabricaSprites.crearDemonioRojo(), x, y);
    }

    public RanaDeFuego crearRanaDeFuego(int x, int y) {
        return new RanaDeFuego(fabricaSprites.crearRanaDeFuego(), x, y);
    }

    public Calabaza crearCalabaza(int x, int y) {
        return new Calabaza(fabricaSprites.crearCalabaza(), x, y);
    }

    public Fantasma crearFantasma(int x, int y) {
        return new Fantasma(fabricaSprites.crearFantasma(), x, y);
    }

    public Kamakichi crearKamakichi(int x, int y) {
        return new Kamakichi(fabricaSprites.crearKamakichi(), x, y);
    }

    public Moghera crearMoghera(int x, int y) {
        return new Moghera(fabricaSprites.crearMoghera(), x, y);
    }

    public PocionAzul crearPocionAzul(int x, int y) {
        return new PocionAzul(fabricaSprites.crearPocionAzul(), x, y);
    }

    public PocionVerde crearPocionVerde(int x, int y) {
        return new PocionVerde(fabricaSprites.crearPocionVerde(), x, y);
    }

    public PocionRoja crearPocionRoja(int x, int y) {
        return new PocionRoja(fabricaSprites.crearPocionRoja(), x, y);
    }

    public Vida crearVida(int x, int y) {
        return new Vida(fabricaSprites.crearVida(), x, y);
    }

    public BolaDeNieve crearBolaDeNieve(int x, int y) {
        return new BolaDeNieve(fabricaSprites.crearBolaDeNieve(), x, y);
    }

    public Fuego crearFuego(int x, int y) {
        return new Fuego(fabricaSprites.crearFuego(), x, y);
    }

    public Bomba crearBomba(int x, int y) {
        return new Bomba(fabricaSprites.crearBomba(), x, y);
    }

    public EnemigoBola crearEnemigoBola(int x, int y) {
        return new EnemigoBola(fabricaSprites.crearEnemigoBola(), x, y);
    }

    public Plataforma crearPlataforma(int x, int y) {
        return new Plataforma(fabricaSprites.crearPlataforma(), x, y);
    }

    public PlataformaMovil crearPlataformaMovil(int x, int y) {
        return new PlataformaMovil(fabricaSprites.crearPlataformaMovil(), x, y);
    }

    public PlataformaQuebradiza crearPlataformaQuebradiza(int x, int y) {
        return new PlataformaQuebradiza(fabricaSprites.crearPlataformaQuebradiza(), x, y);
    }

    public PlataformaTrampa crearPlataformaTrampa(int x, int y) {
        return new PlataformaTrampa(fabricaSprites.crearPlataformaTrampa(), x, y);
    }

    public PlataformaResbaladiza crearPlataformaResbaladiza(int x, int y) {
        return new PlataformaResbaladiza(fabricaSprites.crearPlataformaResbaladiza(), x, y);
    }

    public Escalera crearEscalera(int x, int y) {
        return new Escalera(fabricaSprites.crearEscalera(), x, y);
    }

    public Pared crearPared(int x, int y) {
        return new Pared(fabricaSprites.crearPared(), x, y);
    }
}
