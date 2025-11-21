package Fabricas;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import CapaLogica.Direccion;
import CapaLogica.ClaveSkinEntidad;

public class FabricaSpritesOriginales implements FabricaSprites {
    protected String rutaACarpeta;
    private static FabricaSprites fabricasprites;

    protected Map<PairClaveSprite, String> roperojugador;
    protected Map<PairClaveSprite, String> roperodemoniorojo;
    protected Map<PairClaveSprite, String> roperoranadefuego;
    protected Map<PairClaveSprite, String> roperotrollamarillo;
    protected Map<PairClaveSprite, String> roperocalabaza;
    protected Map<PairClaveSprite, String> roperofantasma;   
    protected Map<PairClaveSprite, String> roperoestructura;
    protected Map<PairClaveSprite, String> roperoboladenieve;
    protected Map<PairClaveSprite, String> roperopowerup;
    protected Map<PairClaveSprite, String> roperoproyectil;
    protected Map<PairClaveSprite, String> roperomoghera;
    protected Map<PairClaveSprite, String> roperokamakichi;

    public FabricaSpritesOriginales() {
        rutaACarpeta = "resources/Assets/Sprites/Originales/";
        inicializarRoperos();
    }
    
    public FabricaSprites getfabricasprites() {
        if (fabricasprites == null) {
            fabricasprites = new FabricaSpritesOriginales();
        }
        return fabricasprites;
    }

    public String getMusicaFondo() {
        return "05. Yukidama Ondo (World 1).wav";
    }
    
    public void inicializarRoperos() {
        inicializarRoperoJugador();
        inicializarRoperoDemonioRojo();
        inicializarRoperoRanaDeFuego();
        inicializarRoperoTrollAmarillo();
        inicializarRoperoCalabaza();
        inicializarRoperoFantasma();
        inicializarRoperoEstructura();
        inicializarRoperoBolaDeNieve();
        inicializarRoperoPowerUp();
        inicializarRoperoProyectil();
        inicializarRoperoKamakichi();
        inicializarRoperoMoghera();
    }

    public String getFondo() {
        return "src/main/resources/Assets/Sprites/clasico_fondo_nivel_1.png";
    }

//===========INICIALIZACION ROPEROS INVIDIVIDUALES===========

    public void inicializarRoperoJugador() {
        roperojugador = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Jugador/";

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "nick_quieto_der.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "nick_quieto_izq.png");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "nick_caminando_der.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "nick_caminando_izq.gif");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BAILANDO), ruta + "nick_emote1.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BAILANDO), ruta + "nick_emote1.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.GUIÑANDO), ruta + "nick_wink_der.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.GUIÑANDO), ruta + "nick_wink_izq.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "nick_saltando_der.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "nick_saltando_izq.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "nick_muriendo.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "nick_muriendo.gif");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MUERTO), ruta + "muerte.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MUERTO), ruta + "muerte.png");
        
        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.INVISIBLE), ruta + "nick_quieto_der.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.INVISIBLE), ruta + "nick_quieto_der.png");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAYENDO), ruta + "nick_cayendo_derecha.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAYENDO), ruta + "nick_cayendo_izquierda.png");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.TREPANDO), ruta + "nick_cayendo_derecha.png");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.TREPANDO), ruta + "nick_cayendo_izquierda.png");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CORRIENDO), ruta + "nick_corriendo_derecha.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CORRIENDO), ruta + "nick_corriendo_izquierda.gif");

        roperojugador.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.EMPUJANDO), ruta + "nick_empujando_derecha.gif");
        roperojugador.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.EMPUJANDO), ruta + "nick_empujando_derecha.gif");
    }

    public void inicializarRoperoDemonioRojo() {
        roperodemoniorojo = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "DemonioRojo/";

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "demonio_rojo_quieto_derecha.png");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "demonio_rojo_quieto_izquierda.png");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_derecha.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "demonio_rojo_caminando_izquierda.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.DISPARANDO), ruta + "demonio_rojo_disparando_derecha.png");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.DISPARANDO), ruta + "demonio_rojo_disparando_izquierda.png");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "demonio_rojo_muriendo.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MUERTO), ruta + "demonio_rojo_muerto_derecha.png");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MUERTO), ruta + "demonio_rojo_muerto_izquierda.png");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "demonio_rojo_saltando_derecha.png");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "demonio_rojo_saltando_izquierda.png");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SACUDIENDOSE), ruta + "demonio_rojo_sacudiendose.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SACUDIENDOSE), ruta + "demonio_rojo_sacudiendose.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA1), ruta + "demonio_rojo_bola1.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA1), ruta + "demonio_rojo_bola1.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA2), ruta + "demonio_rojo_bola2.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA2), ruta + "demonio_rojo_bola2.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CONGELADO), ruta + "bola_enemigo_derecha.png");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CONGELADO), ruta + "bola_enemigo_izquierda.png");  

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLARODANDO), ruta + "bola_rodando.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLARODANDO), ruta + "bola_rodando.gif");

        roperodemoniorojo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLACHOCA), ruta + "bola_enemigo_choca_derecha.gif");
        roperodemoniorojo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLACHOCA), ruta + "bola_enemigo_choca_izquierda.gif");     
    }

    public void inicializarRoperoRanaDeFuego() {
        roperoranadefuego = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "RanaDeFuego/";

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta_derecha.png");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "rana_de_fuego_quieta_izquierda.png");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "rana_de_fuego_caminando_derecha.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "rana_de_fuego_caminando_izquierda.gif");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.DISPARANDO), ruta + "rana_de_fuego_disparando_derecha.png");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.DISPARANDO), ruta + "rana_de_fuego_disparando_izquierda.png");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "rana_de_fuego_muriendo.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "rana_de_fuego_muriendo.gif");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MUERTO), ruta + "rana_de_fuego_muerta_derecha.png");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MUERTO), ruta + "rana_de_fuego_muerta_izquierda.png");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "rana_de_fuego_saltando_derecha.png");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "rana_de_fuego_saltando_izquierda.png");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SACUDIENDOSE), ruta + "rana_de_fuego_sacudiendose.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SACUDIENDOSE), ruta + "rana_de_fuego_sacudiendose.gif");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA1), ruta + "rana_de_fuego_bola1.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA1), ruta + "rana_de_fuego_bola1.gif");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA2), ruta + "rana_de_fuego_bola2.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA2), ruta + "rana_de_fuego_bola2.gif");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CONGELADO), ruta + "bola_enemigo_derecha.png");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CONGELADO), ruta + "bola_enemigo_izquierda.png");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLARODANDO), ruta + "bola_rodando.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLARODANDO), ruta + "bola_rodando.gif");

        roperoranadefuego.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLACHOCA), ruta + "bola_enemigo_choca_derecha.gif");
        roperoranadefuego.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLACHOCA), ruta + "bola_enemigo_choca_izquierda.gif");   
    }

    public void inicializarRoperoTrollAmarillo() {
        roperotrollamarillo = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "TrollAmarillo/";

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "troll_amarillo_quieto_derecha.png");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "troll_amarillo_quieto_izquierda.png");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "troll_amarillo_caminando_derecha.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "troll_amarillo_caminando_izquierda.gif");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.DISPARANDO), ruta + "troll_amarillo_disparando_derecha.png");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.DISPARANDO), ruta + "troll_amarillo_disparando_izquierda.png");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "troll_amarillo_muriendo.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "troll_amarillo_muriendo.gif");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MUERTO), ruta + "troll_amarillo_muerto_derecha.png");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MUERTO), ruta + "troll_amarillo_muerto_izquierda.png");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "troll_amarillo_saltando_derecha.png");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "troll_amarillo_saltando_izquierda.png");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SACUDIENDOSE), ruta + "troll_amarillo_sacudiendose.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SACUDIENDOSE), ruta + "troll_amarillo_sacudiendose.gif");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA1), ruta + "troll_amarillo_bola1.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA1), ruta + "troll_amarillo_bola1.gif");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA2), ruta + "troll_amarillo_bola2.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA2), ruta + "troll_amarillo_bola2.gif");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CONGELADO), ruta + "bola_enemigo_derecha.png");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CONGELADO), ruta + "bola_enemigo_izquierda.png");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLARODANDO), ruta + "bola_rodando.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLARODANDO), ruta + "bola_rodando.gif");

        roperotrollamarillo.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLACHOCA), ruta + "bola_enemigo_choca_derecha.gif");
        roperotrollamarillo.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLACHOCA), ruta + "bola_enemigo_choca_izquierda.gif");    
    }

    public void inicializarRoperoCalabaza() {
        roperocalabaza = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Calabaza/";

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA1), ruta + "calabaza_derecha.gif");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA1), ruta + "calabaza_izquierda.gif");

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOLA2), ruta + "calabaza_derecha.gif");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOLA2), ruta + "calabaza_izquierda.gif");

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CONGELADO), ruta + "calabaza_derecha.gif");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CONGELADO), ruta + "calabaza_izquierda.gif");

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "calabaza_derecha.gif");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "calabaza_izquierda.gif");

        roperocalabaza.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "calabaza_derecha.gif");
        roperocalabaza.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "calabaza_izquierda.gif");
    }

    public void inicializarRoperoFantasma() {
        roperofantasma = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Fantasma/";

        roperofantasma.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "fantasma_derecha.gif");
        roperofantasma.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "fantasma_izquierda.gif");

        roperofantasma.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "fantasma_derecha.gif");
        roperofantasma.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "fantasma_izquierda.gif");
    }

    public void inicializarRoperoEstructura() {
        roperoestructura = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Estructura/";

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.PLATAFORMAEXTREMO), ruta + "plataforma_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.PLATAFORMAEXTREMO), ruta + "plataforma_izquierda.png");
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.PLATAFORMAMEDIO), ruta + "plataforma_medio.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.PLATAFORMAMEDIO), ruta + "plataforma_medio.png");
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.PARED), ruta + "pared_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.PARED), ruta + "pared_izquierda.png");
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.ESCALERA), ruta + "escalera.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.ESCALERA), ruta + "escalera.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.TRAMPA), ruta + "trampa.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.TRAMPA), ruta + "trampa.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.DESTRUCTIBLE), ruta + "pared_destructible.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.DESTRUCTIBLE), ruta + "pared_destructible.png");
        
        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.RESBALADIZAEXTREMO), ruta+ "plataforma_resbaladiza_der.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.RESBALADIZAEXTREMO),ruta + "plataforma_resbaladiza_izq.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.RESBALADIZAMEDIO), ruta + "plataforma_resbaladiza_medio.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.RESBALADIZAMEDIO), ruta+"plataforma_resbaladiza_medio.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.CUSTOM_EXTREMO_ARRIBA), ruta + "plataforma_custom_extremo_arriba_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.CUSTOM_EXTREMO_ARRIBA), ruta+"plataforma_custom_extremo_arriba_izquierda.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.CUSTOM_MEDIO), ruta + "plataforma_custom_medio_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.CUSTOM_MEDIO), ruta+"plataforma_custom_medio_izquierda.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.CUSTOM_OJO), ruta + "plataforma_custom_ojo_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.CUSTOM_OJO), ruta+"plataforma_custom_ojo_izquierda.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.CUSTOM_SOL), ruta + "plataforma_custom_sol_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.CUSTOM_SOL), ruta+"plataforma_custom_sol_izquierda.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.CUSTOM_GIRO_ARRIBA), ruta + "plataforma_custom_giro_arriba_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.CUSTOM_GIRO_ARRIBA), ruta+"plataforma_custom_giro_arriba_izquierda.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA,ClaveSkinEntidad.CUSTOM_GIRO_ABAJO), ruta + "plataforma_custom_giro_abajo_derecha.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA,ClaveSkinEntidad.CUSTOM_GIRO_ABAJO), ruta+"plataforma_custom_giro_abajo_izquierda.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUEBRADIZA), ruta+ "plataforma_destructible.png");

        roperoestructura.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.PLATAFORMAMOVIL), ruta + "plataforma_entera.png");
        roperoestructura.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.PLATAFORMAMOVIL), ruta + "plataforma_entera.png");
    }

    public void inicializarRoperoBolaDeNieve() {
        roperoboladenieve = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "BolaDeNieve/";

        roperoboladenieve.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "bolaNieveDERECHA.gif");
        roperoboladenieve.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "BolaNieveIZQUIERDA.gif");
    }

    public void inicializarRoperoPowerUp() {
        roperopowerup = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "PowerUp/";

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.VERDE), ruta + "pocion_verde.gif");
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.VERDE), ruta + "pocion_verde.gif");

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.AZUL), ruta + "pocion_azul.gif");
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.AZUL), ruta + "pocion_azul.gif");

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.ROJO), ruta + "pocion_roja.gif");
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.ROJO), ruta + "pocion_roja.gif");

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.VIDA), ruta + "vida.png");
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.VIDA), ruta + "vida.png");

        roperopowerup.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.FRUTA), ruta + "fruta.png");
        roperopowerup.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.FRUTA), ruta + "fruta.png");
    }

    public void inicializarRoperoProyectil() {
        roperoproyectil = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Proyectil/";

        roperoproyectil.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.EXPLOSION), ruta + "explosion_bomba_derecha.png");
        roperoproyectil.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.EXPLOSION), ruta + "explosion_bomba_izquierda.png");

        roperoproyectil.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.BOMBA), ruta + "bomba_derecha.png");
        roperoproyectil.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.BOMBA), ruta + "bomba_izquierda.png");

        roperoproyectil.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.FUEGO), ruta + "fuego_derecha.png");
        roperoproyectil.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.FUEGO), ruta + "fuego_izquierda.png");
    }

    public void inicializarRoperoKamakichi() {
        roperokamakichi = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Kamakichi/";

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.APARECIENDO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.APARECIENDO), ruta + "kamakichi_quieto.gif");

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "kamakichi_quieto.gif");

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "kamakichi_quieto.gif");

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "kamakichi_quieto.gif");

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAYENDO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAYENDO), ruta + "kamakichi_quieto.gif");

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.DISPARANDO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.DISPARANDO), ruta + "kamakichi_quieto.gif");

        roperokamakichi.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "kamakichi_quieto.gif");
        roperokamakichi.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "kamakichi_quieto.gif");
    }

    public void inicializarRoperoMoghera() {
        roperomoghera = new HashMap<PairClaveSprite, String>();
        String ruta = rutaACarpeta + "Moghera/";

        roperomoghera.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.QUIETO), ruta + "moghera_agachado_derecha.png");
        roperomoghera.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO), ruta + "moghera_agachado_izquierda.png");

        roperomoghera.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO), ruta + "moghera_agachado_derecha.png");
        roperomoghera.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAMINANDO), ruta + "moghera_agachado_izquierda.png");

        roperomoghera.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.SALTANDO), ruta + "moghera_saltando_derecha.png");
        roperomoghera.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.SALTANDO), ruta + "moghera_saltando_izquierda.png");

        roperomoghera.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.CAYENDO), ruta + "moghera_saltando_derecha.png");
        roperomoghera.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.CAYENDO), ruta + "moghera_saltando_izquierda.png");

        roperomoghera.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.DISPARANDO), ruta + "moghera_dispara_derecha.png");
        roperomoghera.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.DISPARANDO), ruta + "moghera_dispara_izquierda.png");

        roperomoghera.put(new PairClaveSprite(Direccion.DERECHA, ClaveSkinEntidad.MURIENDO), ruta + "moghera_agachado_derecha.gif");
        roperomoghera.put(new PairClaveSprite(Direccion.IZQUIERDA, ClaveSkinEntidad.MURIENDO), ruta + "moghera_agachado_izquierda.gif");
    }


//===========ROPEROS ENTIDADES===========
    
    public Sprite roperoJugador(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperojugador.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoDemonioRojo(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperodemoniorojo.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoRanaDeFuego(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoranadefuego.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoTrollAmarillo(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperotrollamarillo.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoCalabaza(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperocalabaza.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoFantasma(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperofantasma.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoEstructura(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoestructura.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoBolaDeNieve(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoboladenieve.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoPowerUp(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperopowerup.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoProyectil(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperoproyectil.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoKamakichi(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperokamakichi.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    public Sprite roperoMoghera(Direccion direccion, ClaveSkinEntidad estado) {
        String ruta = roperomoghera.get(new PairClaveSprite(direccion, estado));
        return new Sprite(ruta);
    }

    
//===========METODOS CREAR ENTIDAD===========

    public Sprite crearJugador() {
        return roperoJugador(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearTrollAmarillo() {
        return roperoTrollAmarillo(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearDemonioRojo() {
        return roperoDemonioRojo(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearRanaDeFuego() {
        return roperoRanaDeFuego(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearCalabaza() {
        return roperoFantasma(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO);
    }

    public Sprite crearFantasma() {
        return roperoFantasma(Direccion.DERECHA, ClaveSkinEntidad.CAMINANDO);
    }

    public Sprite crearKamakichi() {
        return roperoKamakichi(Direccion.DERECHA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearMoghera() {
        return roperoMoghera(Direccion.IZQUIERDA, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearPocionAzul() {
        return roperoPowerUp(Direccion.DERECHA, ClaveSkinEntidad.AZUL);
    }

    public Sprite crearPocionVerde() {
        return roperoPowerUp(Direccion.DERECHA, ClaveSkinEntidad.VERDE);
    }

    public Sprite crearPocionRoja() {
        return roperoPowerUp(Direccion.DERECHA, ClaveSkinEntidad.ROJO);
    }

    public Sprite crearVida() {
        return roperoPowerUp(Direccion.DERECHA, ClaveSkinEntidad.VIDA);
    }

    public Sprite crearFruta() {
        return roperoPowerUp(Direccion.DERECHA, ClaveSkinEntidad.FRUTA);
    }

    public Sprite crearBolaDeNieve(Direccion direccionDuenio) {
        return roperoBolaDeNieve(direccionDuenio, ClaveSkinEntidad.QUIETO);
    }

    public Sprite crearFuego(Direccion direccion) {
        return roperoProyectil(direccion, ClaveSkinEntidad.FUEGO);
    }

    public Sprite crearBomba(Direccion direccion) {
        return roperoProyectil(direccion, ClaveSkinEntidad.BOMBA);
    }
   
    public Sprite crearPlataforma() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.PLATAFORMAMEDIO);
    }

    public Sprite crearPlataformaMovil() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.PLATAFORMAMEDIO);
    }

    public Sprite crearPlataformaQuebradiza() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.QUEBRADIZA);
    }

    public Sprite crearTrampa() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.TRAMPA);
    }

    public Sprite crearPlataformaResbaladiza() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.RESBALADIZAEXTREMO);
    }

    public Sprite crearEscalera() {
       return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.ESCALERA);
    }

    public Sprite crearPared() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.PARED);
    }

    public Sprite crearParedDestructible() {
        return roperoEstructura(Direccion.DERECHA, ClaveSkinEntidad.DESTRUCTIBLE);
    }

    public String crearPathIcon(String nombreclase) {
        switch (nombreclase) {
            case "Jugador":
                return rutaACarpeta + "Jugador/nick_quieto_der.png";

            case "TrollAmarillo":
                return rutaACarpeta + "TrollAmarillo/troll_amarillo_quieto_izquierda.png";

            case "DemonioRojo":
                return rutaACarpeta + "DemonioRojo/demonio_rojo_caminando_derecha.gif";

            case "Pared":
                return rutaACarpeta + "Pared/pared.png";

            case "Plataforma":
                return rutaACarpeta + "Estructura/plataforma_medio.png";
        
            default:
                break;
        }

        return "Hola";
    }
}