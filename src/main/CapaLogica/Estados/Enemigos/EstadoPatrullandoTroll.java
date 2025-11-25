package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;

public class EstadoPatrullandoTroll extends EstadoPatrullandoEnemigo {
    private TrollAmarillo troll;
    public EstadoPatrullandoTroll(TrollAmarillo t){
        super();

        troll=t;
    }

    @Override
    public void actualizar(float deltaTime){
        if(troll.getComportamientoMovimiento()!=null){
            troll.getComportamientoMovimiento().ejecutar(troll, troll.getDeltaLimitado(deltaTime));
        }
        troll.aplicarFisica(troll.getDeltaLimitado(deltaTime));
        troll.actualizarHitbox();
        troll.notificarObserverGrafico();
        troll.notificarObserverMovimiento();
    }
    
    @Override
    public void morir() {
        troll.setVelocidadVertical(0);
        troll.setEnSuelo(true); 
        troll.cambiarEstado(new EstadoMuriendoEnemigo());
    }
   
}
