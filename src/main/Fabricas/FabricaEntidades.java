package Fabricas;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.PlataformaQuebradiza;
import EntidadesJuego.Estructura.PlataformaResbaladiza;
import EntidadesJuego.Estructura.PlataformaTrampa;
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
import EntidadesJuego.PowerUp.Vida;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Bomba;
import EntidadesJuego.Proyectil.EnemigoBola;
import EntidadesJuego.Proyectil.Fuego;
import Juego.EntidadJuego;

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
        //jugador.agregarObserverGrafico(new Silueta(jugador));
        
        return jugador;
    }

    public TrollAmarillo crearTrollAmarillo(float x, float y) {
        TrollAmarillo trollamarillo = new TrollAmarillo(nuevaPos(x, y));
    
        //trollamarillo.agregarObserverGrafico(new Silueta(trollamarillo));
        return trollamarillo;
    }

    public DemonioRojo crearDemonioRojo(float x, float y) {
        DemonioRojo demoniorojo = new DemonioRojo(nuevaPos(x, y));
      
        return demoniorojo;
    }

    public RanaDeFuego crearRanaDeFuego(float x, float y) {
        RanaDeFuego ranadefuego = new RanaDeFuego(nuevaPos(x, y));
       
        //ranadefuego.agregarObserverGrafico(new Silueta(ranadefuego));
        return ranadefuego;
    }
    public Calabaza crearCalabaza(float x, float y) {
        Calabaza calabaza = new Calabaza(nuevaPos(x, y));
       
        //calabaza.agregarObserverGrafico(new Silueta(calabaza));
        return calabaza;
    }

    public Fantasma crearFantasma(float x, float y) {
        Fantasma fantasma = new Fantasma(nuevaPos(x, y));
    
        //fantasma.agregarObserverGrafico(new Silueta(fantasma));
        return fantasma;
    }

    public Kamakichi crearKamakichi(float x, float y) {
        Kamakichi kamakichi = new Kamakichi(nuevaPos(x, y));
     
        //kamakichi.agregarObserverGrafico(new Silueta(kamakichi));
        return kamakichi;
    }

    public Moghera crearMoghera(float x, float y) {
        Moghera moghera = new Moghera(nuevaPos(x, y));
     
        //moghera.agregarObserverGrafico(new Silueta(moghera));
        return moghera;
    }

    public PocionAzul crearPocionAzul(float x, float y) {
        PocionAzul pocionazul = new PocionAzul(nuevaPos(x, y));
    
        //pocionazul.agregarObserverGrafico(new Silueta(pocionazul));
        return pocionazul;
    }

    public PocionVerde crearPocionVerde(float x, float y) {
        PocionVerde pocionverde = new PocionVerde(nuevaPos(x, y));
    
       // pocionverde.agregarObserverGrafico(new Silueta(pocionverde));
        return pocionverde;
    }

    public PocionRoja crearPocionRoja(float x, float y) {
        PocionRoja pocionroja = new PocionRoja(nuevaPos(x, y));
    
        //pocionroja.agregarObserverGrafico(new Silueta(pocionroja));
        return pocionroja;
    }

    public Vida crearVida(float x, float y) {
        Vida vida = new Vida(nuevaPos(x, y));
      
        //vida.agregarObserverGrafico(new Silueta(vida));
        return vida;
    }

    public BolaDeNieve crearBolaDeNieve(float x, float y, Direccion direccionDuenio) {
        BolaDeNieve boladenieve = new BolaDeNieve(nuevaPos(x, y), direccionDuenio);
        
        //boladenieve.agregarObserverGrafico(new Silueta(boladenieve));
        return boladenieve;
    }

    public Fuego crearFuego(float x, float y) {
        Fuego fuego = new Fuego(nuevaPos(x, y));
       
        //fuego.agregarObserverGrafico(new Silueta(fuego));
        return fuego;
    }

    public Bomba crearBomba(float x, float y) {
        Bomba bomba = new Bomba(nuevaPos(x, y));
 
        //bomba.agregarObserverGrafico(new Silueta(bomba));
        return bomba;
    }

    public EnemigoBola crearEnemigoBola(float x, float y) {
        EnemigoBola enemigobola = new EnemigoBola(nuevaPos(x, y));
   
        //enemigobola.agregarObserverGrafico(new Silueta(enemigobola));
        return enemigobola;
    }

    public Plataforma crearPlataforma(float x, float y) {
        Plataforma plataforma = new Plataforma(nuevaPos(x, y));
        
       // plataforma.agregarObserverGrafico(new Silueta(plataforma));
        return plataforma;
    }

    public PlataformaMovil crearPlataformaMovil(float x, float y) {
        PlataformaMovil plataformamovil = new PlataformaMovil(nuevaPos(x, y));
     
       // plataformamovil.agregarObserverGrafico(new Silueta(plataformamovil));
        return plataformamovil;
    }

    public PlataformaQuebradiza crearPlataformaQuebradiza(float x, float y) {
        PlataformaQuebradiza plataformaquebradiza = new PlataformaQuebradiza(nuevaPos(x, y));
        
        //plataformaquebradiza.agregarObserverGrafico(new Silueta(plataformaquebradiza));
        return plataformaquebradiza;
    }

    public PlataformaTrampa crearPlataformaTrampa(float x, float y) {
        PlataformaTrampa plataformatrampa = new PlataformaTrampa(nuevaPos(x, y));
      
        //plataformatrampa.agregarObserverGrafico(new Silueta(plataformatrampa));
        return plataformatrampa;
    }

    public PlataformaResbaladiza crearPlataformaResbaladiza(float x, float y) {
        PlataformaResbaladiza plataformaresbaladiza = new PlataformaResbaladiza(nuevaPos(x, y));
      
        //plataformaresbaladiza.agregarObserverGrafico(new Silueta(plataformaresbaladiza));
        return plataformaresbaladiza;
    }

    public Escalera crearEscalera(float x, float y) {
        Escalera escalera = new Escalera(nuevaPos(x, y));
        
        //escalera.agregarObserverGrafico(new Silueta(escalera));
        return escalera;
    }

    public Pared crearPared(float x, float y) {
        Pared pared = new Pared(nuevaPos(x, y));
    
       // pared.agregarObserverGrafico(new Silueta(pared));
        return pared;
    }

    public EntidadJuego crearFruta(float x, float y) {
        Fruta fruta = new Fruta(nuevaPos(x, y));
        //fruta.agregarObserverGrafico(new Silueta(fruta));
        return fruta;
    }
}
