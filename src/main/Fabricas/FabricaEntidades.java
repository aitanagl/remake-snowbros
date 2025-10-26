package Fabricas;

import EntidadesJuego.Estructura.*;
import EntidadesJuego.Personaje.*;
import EntidadesJuego.Personaje.Enemigo.*;
import EntidadesJuego.PowerUp.*;
import EntidadesJuego.Proyectil.*;

public class FabricaEntidades {
    private static FabricaEntidades fabricaentidades;
    protected FabricaSprites fabricasprites;
    
    private FabricaEntidades() {
        fabricasprites = FabricaSprites.getfabricasprites();
    }
    
    public static synchronized FabricaEntidades getfabricaentidades() {
        if (fabricaentidades == null) {
            fabricaentidades = new FabricaEntidades();
        }
        return fabricaentidades;
    }

    private float[] nuevaPos(float x, float y) {
        float[] nuevapos = new float[2];
        nuevapos[0] = x;
        nuevapos[1] = y;
        return nuevapos;
    }

    public Jugador crearJugador(float x, float y) {
        Jugador jugador = Jugador.getInstance();
        jugador.setSpriteActual(fabricasprites.crearJugador());
        jugador.setPosX(x);
        jugador.setPosY(y);
        //jugador.agregarObserverGrafico(new ObserverGrafico(jugador));
        
        return jugador;
    }

    public TrollAmarillo crearTrollAmarillo(float x, float y) {
        TrollAmarillo trollamarillo = new TrollAmarillo(nuevaPos(x, y));
        trollamarillo.setSpriteActual(fabricasprites.crearTrollAmarillo());
        //trollamarillo.agregarObserverGrafico(new ObserverGrafico(trollamarillo));
        return trollamarillo;
    }

    public DemonioRojo crearDemonioRojo(float x, float y) {
        DemonioRojo demoniorojo = new DemonioRojo(nuevaPos(x, y));
        demoniorojo.setSpriteActual(fabricasprites.crearDemonioRojo());
        //demoniorojo.agregarObserverGrafico(new ObserverGrafico(demoniorojo));
        return demoniorojo;
    }

    public RanaDeFuego crearRanaDeFuego(float x, float y) {
        RanaDeFuego ranadefuego = new RanaDeFuego(nuevaPos(x, y));
        ranadefuego.setSpriteActual(fabricasprites.crearRanaDeFuego());
        //ranadefuego.agregarObserverGrafico(new ObserverGrafico(ranadefuego));
        return ranadefuego;
    }
    public Calabaza crearCalabaza(float x, float y) {
        Calabaza calabaza = new Calabaza(nuevaPos(x, y));
        calabaza.setSpriteActual(fabricasprites.crearCalabaza());
        //calabaza.agregarObserverGrafico(new ObserverGrafico(calabaza));
        return calabaza;
    }

    public Fantasma crearFantasma(float x, float y) {
        Fantasma fantasma = new Fantasma(nuevaPos(x, y));
        fantasma.setSpriteActual(fabricasprites.crearFantasma());
        //fantasma.agregarObserverGrafico(new ObserverGrafico(fantasma));
        return fantasma;
    }

    public Kamakichi crearKamakichi(float x, float y) {
        Kamakichi kamakichi = new Kamakichi(nuevaPos(x, y));
        kamakichi.setSpriteActual(fabricasprites.crearKamakichi());
        //kamakichi.agregarObserverGrafico(new ObserverGrafico(kamakichi));
        return kamakichi;
    }

    public Moghera crearMoghera(float x, float y) {
        Moghera moghera = new Moghera(nuevaPos(x, y));
        moghera.setSpriteActual(fabricasprites.crearMoghera());
        //moghera.agregarObserverGrafico(new ObserverGrafico(moghera));
        return moghera;
    }

    public PocionAzul crearPocionAzul(float x, float y) {
        PocionAzul pocionazul = new PocionAzul(nuevaPos(x, y));
        pocionazul.setSpriteActual(fabricasprites.crearPocionAzul());
        //pocionazul.agregarObserverGrafico(new ObserverGrafico(pocionazul));
        return pocionazul;
    }

    public PocionVerde crearPocionVerde(float x, float y) {
        PocionVerde pocionverde = new PocionVerde(nuevaPos(x, y));
        pocionverde.setSpriteActual(fabricasprites.crearPocionVerde());
       // pocionverde.agregarObserverGrafico(new ObserverGrafico(pocionverde));
        return pocionverde;
    }

    public PocionRoja crearPocionRoja(float x, float y) {
        PocionRoja pocionroja = new PocionRoja(nuevaPos(x, y));
        pocionroja.setSpriteActual(fabricasprites.crearPocionRoja());
        //pocionroja.agregarObserverGrafico(new ObserverGrafico(pocionroja));
        return pocionroja;
    }

    public Vida crearVida(float x, float y) {
        Vida vida = new Vida(nuevaPos(x, y));
        vida.setSpriteActual(fabricasprites.crearVida());
        //vida.agregarObserverGrafico(new ObserverGrafico(vida));
        return vida;
    }

    public BolaDeNieve crearBolaDeNieve(float x, float y) {
        BolaDeNieve boladenieve = new BolaDeNieve(nuevaPos(x, y));
        boladenieve.setSpriteActual(fabricasprites.crearBolaDeNieve());
        //boladenieve.agregarObserverGrafico(new ObserverGrafico(boladenieve));
        return boladenieve;
    }

    public Fuego crearFuego(float x, float y) {
        Fuego fuego = new Fuego(nuevaPos(x, y));
        fuego.setSpriteActual(fabricasprites.crearFuego());
        //fuego.agregarObserverGrafico(new ObserverGrafico(fuego));
        return fuego;
    }

    public Bomba crearBomba(float x, float y) {
        Bomba bomba = new Bomba(nuevaPos(x, y));
        bomba.setSpriteActual(fabricasprites.crearBomba());
        //bomba.agregarObserverGrafico(new ObserverGrafico(bomba));
        return bomba;
    }

    public EnemigoBola crearEnemigoBola(float x, float y) {
        EnemigoBola enemigobola = new EnemigoBola(nuevaPos(x, y));
        enemigobola.setSpriteActual(fabricasprites.crearEnemigoBola());
        //enemigobola.agregarObserverGrafico(new ObserverGrafico(enemigobola));
        return enemigobola;
    }

    public Plataforma crearPlataforma(float x, float y) {
        Plataforma plataforma = new Plataforma(nuevaPos(x, y));
        plataforma.setSpriteActual(fabricasprites.crearPlataforma());
       // plataforma.agregarObserverGrafico(new ObserverGrafico(plataforma));
        return plataforma;
    }

    public PlataformaMovil crearPlataformaMovil(float x, float y) {
        PlataformaMovil plataformamovil = new PlataformaMovil(nuevaPos(x, y));
        plataformamovil.setSpriteActual(fabricasprites.crearPlataformaMovil());
       // plataformamovil.agregarObserverGrafico(new ObserverGrafico(plataformamovil));
        return plataformamovil;
    }

    public PlataformaQuebradiza crearPlataformaQuebradiza(float x, float y) {
        PlataformaQuebradiza plataformaquebradiza = new PlataformaQuebradiza(nuevaPos(x, y));
        plataformaquebradiza.setSpriteActual(fabricasprites.crearPlataformaQuebradiza());
        //plataformaquebradiza.agregarObserverGrafico(new ObserverGrafico(plataformaquebradiza));
        return plataformaquebradiza;
    }

    public PlataformaTrampa crearPlataformaTrampa(float x, float y) {
        PlataformaTrampa plataformatrampa = new PlataformaTrampa(nuevaPos(x, y));
        plataformatrampa.setSpriteActual(fabricasprites.crearPlataformaTrampa());
        //plataformatrampa.agregarObserverGrafico(new ObserverGrafico(plataformatrampa));
        return plataformatrampa;
    }

    public PlataformaResbaladiza crearPlataformaResbaladiza(float x, float y) {
        PlataformaResbaladiza plataformaresbaladiza = new PlataformaResbaladiza(nuevaPos(x, y));
        plataformaresbaladiza.setSpriteActual(fabricasprites.crearPlataformaResbaladiza());
        //plataformaresbaladiza.agregarObserverGrafico(new ObserverGrafico(plataformaresbaladiza));
        return plataformaresbaladiza;
    }

    public Escalera crearEscalera(float x, float y) {
        Escalera escalera = new Escalera(nuevaPos(x, y));
        escalera.setSpriteActual(fabricasprites.crearEscalera());
        //escalera.agregarObserverGrafico(new ObserverGrafico(escalera));
        return escalera;
    }

    public Pared crearPared(float x, float y) {
        Pared pared = new Pared(nuevaPos(x, y));
        pared.setSpriteActual(fabricasprites.crearPared());
       // pared.agregarObserverGrafico(new ObserverGrafico(pared));
        return pared;
    }
}
