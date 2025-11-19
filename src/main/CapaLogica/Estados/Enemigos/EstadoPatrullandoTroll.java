package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;

public class EstadoPatrullandoTroll extends EstadoPatrullandoEnemigo {
    private TrollAmarillo troll;
    private static final float gravedad=800f;
    public EstadoPatrullandoTroll(TrollAmarillo t){
        troll=t;
    }

    @Override
    public void actualizar(float deltaTime){
        
        if (!troll.isEnSuelo()) {
            
            troll.setVelocidadVertical(troll.getVelocidadVertical()+gravedad*deltaTime);
            if (troll.getVelocidadVertical() > 200f) {
                troll.setVelocidadVertical(200f);
            }
            
            troll.setPosY(troll.getPosY() + troll.getVelocidadVertical() * deltaTime);
        } else {
            troll.setVelocidadVertical(0);
        }
        
        if (troll.getComportamientoMovimiento() != null) {
            troll.getComportamientoMovimiento().ejecutar(troll,deltaTime);
        }
        
        troll.actualizarHitbox();
        
        troll.notificarObserverMovimiento();
        troll.notificarObserverGrafico();
    }
}
