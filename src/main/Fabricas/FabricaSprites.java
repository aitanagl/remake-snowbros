package Fabricas;


import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;

public interface FabricaSprites {

    public void inicializarRoperos();

    public String getFondo();

    public String getMusicaFondo();

//===========INICIALIZACION ROPEROS INVIDIVIDUALES===========

    public void inicializarRoperoJugador();

    public void inicializarRoperoDemonioRojo();

    public void inicializarRoperoRanaDeFuego();

    public void inicializarRoperoTrollAmarillo();

    public void inicializarRoperoCalabaza();

    public void inicializarRoperoFantasma();

    public void inicializarRoperoEstructura();

    public void inicializarRoperoBolaDeNieve();

    public void inicializarRoperoPowerUp();

    public void inicializarRoperoProyectil();
    
    public void inicializarRoperoMoghera();
        
    public void inicializarRoperoKamakichi();

//===========ROPEROS ENTIDADES===========
    
    public Sprite roperoJugador(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoDemonioRojo(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoRanaDeFuego(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoTrollAmarillo(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoCalabaza(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoFantasma(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoEstructura(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoBolaDeNieve(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoPowerUp(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoProyectil(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoKamakichi(Direccion direccion, ClaveSkinEntidad estado);

    public Sprite roperoMoghera(Direccion direccion, ClaveSkinEntidad estado);

    
//===========METODOS CREAR ENTIDAD===========

    public Sprite crearJugador();

    public Sprite crearTrollAmarillo();

    public Sprite crearDemonioRojo();

    public Sprite crearRanaDeFuego();

    public Sprite crearCalabaza();

    public Sprite crearFantasma();

    public Sprite crearKamakichi();

    public Sprite crearMoghera();

    public Sprite crearPocionAzul();

    public Sprite crearPocionVerde();

    public Sprite crearPocionRoja();

    public Sprite crearVida();

    public Sprite crearFruta();

    public Sprite crearBolaDeNieve(Direccion direccionDuenio);

    public Sprite crearFuego(Direccion direccion);

    public Sprite crearBomba(Direccion direccion);
   
    public Sprite crearPlataforma();

    public Sprite crearPlataformaMovil();

    public Sprite crearPlataformaQuebradiza();

    public Sprite crearTrampa();

    public Sprite crearPlataformaResbaladiza();

    public Sprite crearEscalera();

    public Sprite crearPared();

    public Sprite crearParedDestructible();

    public String crearPathIcon(String nombreclase);
}