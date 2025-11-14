package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;

public class EstadoPatrullandoTroll extends EstadoPatrullandoEnemigo {
    private TrollAmarillo troll;
    private static final float gravedad=800f;
    public EstadoPatrullandoTroll(TrollAmarillo t){
        super();

        troll=t;
    }

    @Override
    public void actualizar(){
         float deltaTime = 0.016f; // Idealmente esto debería venir del game loop
        
        if (!troll.isEnSuelo()) {
            
            troll.setVelocidadVertical(troll.getVelocidadVertical()+gravedad*0.016f);
            if (troll.getVelocidadVertical() > 500f) {
                troll.setVelocidadVertical(500f);
            }
            
            troll.setPosY(troll.getPosY() + troll.getVelocidadVertical() * deltaTime);
        } else {
            troll.setVelocidadVertical(0);
        }
        
        if (troll.getComportamientoMovimiento() != null) {
            troll.getComportamientoMovimiento().ejecutar(troll);
        }
        
        troll.actualizarHitbox();
        
        troll.notificarObserverMovimiento();
        troll.notificarObserverGrafico();
    }
}
