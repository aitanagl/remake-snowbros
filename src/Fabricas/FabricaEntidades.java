package Fabricas;

import EntidadesJuego.Personaje.*;
import EntidadesJuego.Estructura.*;
import EntidadesJuego.PowerUp.*;
import EntidadesJuego.Proyectil.*;
import EntidadesJuego.Personaje.Enemigo.*;

public class FabricaEntidades {
    protected FabricaSprites fabricaSprites;

    public FabricaEntidades(FabricaSprites fabricaSprites) {
        this.fabricaSprites = fabricaSprites;
    }

    private float[] nuevaPos(float x, float y) {
        float[] nuevapos = new float[2];
        nuevapos[0] = x;
        nuevapos[1] = y;
        return nuevapos;
    }

    public Jugador crearJugador(float x, float y) {
        Jugador jugador = new Jugador(nuevaPos(x, y));
        jugador.setSpriteActual(fabricaSprites.crearJugador());
        return jugador;
    }

    public TrollAmarillo crearTrollAmarillo(float x, float y) {
        TrollAmarillo trollamarillo = new TrollAmarillo(nuevaPos(x, y));
        trollamarillo.setSpriteActual(fabricaSprites.crearTrollAmarillo());
        return trollamarillo;
    }

    public DemonioRojo crearDemonioRojo(float x, float y) {
        DemonioRojo demoniorojo = new DemonioRojo(nuevaPos(x, y));
        demoniorojo.setSpriteActual(fabricaSprites.crearDemonioRojo());
        return demoniorojo;
    }

    public RanaDeFuego crearRanaDeFuego(float x, float y) {
        RanaDeFuego ranadefuego = new RanaDeFuego(nuevaPos(x, y));
        ranadefuego.setSpriteActual(fabricaSprites.crearRanaDeFuego());
        return ranadefuego;
    }
    public Calabaza crearCalabaza(float x, float y) {
        Calabaza calabaza = new Calabaza(nuevaPos(x, y));
        calabaza.setSpriteActual(fabricaSprites.crearCalabaza());
        return calabaza;
    }

    public Fantasma crearFantasma(float x, float y) {
        Fantasma fantasma = new Fantasma(nuevaPos(x, y));
        fantasma.setSpriteActual(fabricaSprites.crearFantasma());
        return fantasma;
    }

    public Kamakichi crearKamakichi(float x, float y) {
        Kamakichi kamakichi = new Kamakichi(nuevaPos(x, y));
        kamakichi.setSpriteActual(fabricaSprites.crearKamakichi());
        return kamakichi;
    }

    public Moghera crearMoghera(float x, float y) {
        Moghera moghera = new Moghera(nuevaPos(x, y));
        moghera.setSpriteActual(fabricaSprites.crearMoghera());
        return moghera;
    }

    public PocionAzul crearPocionAzul(float x, float y) {
        PocionAzul pocionazul = new PocionAzul(nuevaPos(x, y));
        pocionazul.setSpriteActual(fabricaSprites.crearPocionAzul());
        return pocionazul;
    }

    public PocionVerde crearPocionVerde(float x, float y) {
        PocionVerde pocionverde = new PocionVerde(nuevaPos(x, y));
        pocionverde.setSpriteActual(fabricaSprites.crearPocionVerde());
        return pocionverde;
    }

    public PocionRoja crearPocionRoja(float x, float y) {
        PocionRoja pocionroja = new PocionRoja(nuevaPos(x, y));
        pocionroja.setSpriteActual(fabricaSprites.crearPocionRoja());
        return pocionroja;
    }

    public Vida crearVida(float x, float y) {
        Vida vida = new Vida(nuevaPos(x, y));
        vida.setSpriteActual(fabricaSprites.crearVida());
        return vida;
    }

    public BolaDeNieve crearBolaDeNieve(float x, float y) {
        BolaDeNieve boladenieve = new BolaDeNieve(nuevaPos(x, y));
        boladenieve.setSpriteActual(fabricaSprites.crearBolaDeNieve());
        return boladenieve;
    }

    public Fuego crearFuego(float x, float y) {
        Fuego fuego = new Fuego(nuevaPos(x, y));
        fuego.setSpriteActual(fabricaSprites.crearFuego());
        return fuego;
    }

    public Bomba crearBomba(float x, float y) {
        Bomba bomba = new Bomba(nuevaPos(x, y));
        bomba.setSpriteActual(fabricaSprites.crearBomba());
        return bomba;
    }

    public EnemigoBola crearEnemigoBola(float x, float y) {
        EnemigoBola enemigobola = new EnemigoBola(nuevaPos(x, y));
        enemigobola.setSpriteActual(fabricaSprites.crearEnemigoBola());
        return enemigobola;
    }

    public Plataforma crearPlataforma(float x, float y) {
        Plataforma plataforma = new Plataforma(nuevaPos(x, y));
        plataforma.setSpriteActual(fabricaSprites.crearPlataforma());
        return plataforma;
    }

    public PlataformaMovil crearPlataformaMovil(float x, float y) {
        PlataformaMovil plataformamovil = new PlataformaMovil(nuevaPos(x, y));
        plataformamovil.setSpriteActual(fabricaSprites.crearPlataformaMovil());
        return plataformamovil;
    }

    public PlataformaQuebradiza crearPlataformaQuebradiza(float x, float y) {
        PlataformaQuebradiza plataformaquebradiza = new PlataformaQuebradiza(nuevaPos(x, y));
        plataformaquebradiza.setSpriteActual(fabricaSprites.crearPlataformaQuebradiza());
        return plataformaquebradiza;
    }

    public PlataformaTrampa crearPlataformaTrampa(float x, float y) {
        PlataformaTrampa plataformatrampa = new PlataformaTrampa(nuevaPos(x, y));
        plataformatrampa.setSpriteActual(fabricaSprites.crearPlataformaTrampa());
        return plataformatrampa;
    }

    public PlataformaResbaladiza crearPlataformaResbaladiza(float x, float y) {
        PlataformaResbaladiza plataformaresbaladiza = new PlataformaResbaladiza(nuevaPos(x, y));
        plataformaresbaladiza.setSpriteActual(fabricaSprites.crearPlataformaResbaladiza());
        return plataformaresbaladiza;
    }

    public Escalera crearEscalera(float x, float y) {
        Escalera escalera = new Escalera(nuevaPos(x, y));
        escalera.setSpriteActual(fabricaSprites.crearEscalera());
        return escalera;
    }

    public Pared crearPared(float x, float y) {
        Pared pared = new Pared(nuevaPos(x, y));
        pared.setSpriteActual(fabricaSprites.crearPared());
        return pared;
    }
}
