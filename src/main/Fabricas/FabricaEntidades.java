package Fabricas;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.PlataformaQuebradiza;
import EntidadesJuego.Estructura.PlataformaResbaladiza;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Personaje.Enemigo.Calabaza;
import EntidadesJuego.Personaje.Enemigo.DemonioRojo;
import EntidadesJuego.Personaje.Enemigo.Fantasma;
import EntidadesJuego.Personaje.Enemigo.Kamakichi;
import EntidadesJuego.Personaje.Enemigo.Moghera;
import EntidadesJuego.Personaje.Enemigo.RanaDeFuego;
import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.Fruta;
import EntidadesJuego.PowerUp.PocionAzul;
import EntidadesJuego.PowerUp.PocionRoja;
import EntidadesJuego.PowerUp.PocionVerde;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.PowerUp.Vida;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Bomba;
import EntidadesJuego.Proyectil.Fuego;
import Juego.EntidadJuego;

public class FabricaEntidades {
    private static FabricaEntidades fabricaentidades;
    protected FabricaSprites fabricasprites;
    
    private FabricaEntidades() {
        fabricasprites = FabricaSpritesManager.getfabricasprites();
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
        
        return jugador;
    }

    public TrollAmarillo crearTrollAmarillo(float x, float y) {
        TrollAmarillo trollamarillo = new TrollAmarillo(nuevaPos(x, y));
        return trollamarillo;
    }

    public DemonioRojo crearDemonioRojo(float x, float y) {
        DemonioRojo demoniorojo = new DemonioRojo(nuevaPos(x, y));
        return demoniorojo;
    }

    public RanaDeFuego crearRanaDeFuego(float x, float y) {
        RanaDeFuego ranadefuego = new RanaDeFuego(nuevaPos(x, y));
        return ranadefuego;
    }
    public Calabaza crearCalabaza(float x, float y) {
        Calabaza calabaza = new Calabaza(nuevaPos(x, y));
        return calabaza;
    }

    public Fantasma crearFantasma(float x, float y) {
        Fantasma fantasma = new Fantasma(nuevaPos(x, y));
        return fantasma;
    }

    public Kamakichi crearKamakichi(float x, float y) {
        Kamakichi kamakichi = new Kamakichi(nuevaPos(x, y));
        return kamakichi;
    }

    public Moghera crearMoghera(float x, float y) {
        Moghera moghera = new Moghera(nuevaPos(x, y));
        return moghera;
    }

    public PocionAzul crearPocionAzul(float x, float y) {
        PocionAzul pocionazul = new PocionAzul(nuevaPos(x, y));
        return pocionazul;
    }

    public PocionVerde crearPocionVerde(float x, float y) {
        PocionVerde pocionverde = new PocionVerde(nuevaPos(x, y));
        return pocionverde;
    }

    public PocionRoja crearPocionRoja(float x, float y) {
        PocionRoja pocionroja = new PocionRoja(nuevaPos(x, y));
        return pocionroja;
    }

    public Vida crearVida(float x, float y) {
        Vida vida = new Vida(nuevaPos(x, y));
        return vida;
    }

    public BolaDeNieve crearBolaDeNieve(float x, float y, Direccion direccionDuenio, int fuerza) {
        BolaDeNieve boladenieve = new BolaDeNieve(nuevaPos(x, y), direccionDuenio, fuerza);
        return boladenieve;
    }

    public Fuego crearFuego(float x, float y, Direccion direccion) {
        Fuego fuego = new Fuego(nuevaPos(x, y), direccion);
        return fuego;
    }

    public Bomba crearBomba(float x, float y, Direccion direccion, int fuerza) {
        Bomba bomba = new Bomba(nuevaPos(x, y), direccion, fuerza);
        return bomba;
    }

    public Plataforma crearPlataforma(float x, float y) {
        Plataforma plataforma = new Plataforma(nuevaPos(x, y));
        return plataforma;
    }

    public PlataformaMovil crearPlataformaMovil(float x, float y, Direccion dir) {
        PlataformaMovil plataformamovil = new PlataformaMovil(nuevaPos(x, y));
        plataformamovil.setDireccionActual(dir);
        return plataformamovil;
    }

    public PlataformaQuebradiza crearPlataformaQuebradiza(float x, float y) {
        PlataformaQuebradiza plataformaquebradiza = new PlataformaQuebradiza(nuevaPos(x, y));
        return plataformaquebradiza;
    }

    public Trampa crearTrampa(float x, float y) {
        Trampa Trampa = new Trampa(nuevaPos(x, y));
        return Trampa;
    }

    public PlataformaResbaladiza crearPlataformaResbaladiza(float x, float y) {
        PlataformaResbaladiza plataformaresbaladiza = new PlataformaResbaladiza(nuevaPos(x, y));
        return plataformaresbaladiza;
    }

    public Escalera crearEscalera(float x, float y) {
        Escalera escalera = new Escalera(nuevaPos(x, y));
        return escalera;
    }

    public Pared crearPared(float x, float y) {
        Pared pared = new Pared(nuevaPos(x, y));
        return pared;
    }

    public PowerUp crearFruta(float x, float y) {
        Fruta fruta = new Fruta(nuevaPos(x, y));
        return fruta;
    }

    public EntidadJuego crearParedDestructible(float x, float y) {
      ParedDestructible paredDestructible = new ParedDestructible(nuevaPos(x, y));
      return paredDestructible;
    }
}
