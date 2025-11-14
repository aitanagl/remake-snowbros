package Helpers;

import EntidadesJuego.Personaje.Enemigo.Enemigo;

public abstract class EntornoMovimiento {
    private static final float gravedad=20f;
    private static final float impulsoSalto=50f;
    private static final float impulsoBajar=100f;
    public static float getImpulsoSalto() {
        return impulsoSalto;
    }
    private float velocidadVertical=0f;
    public abstract boolean plataformaEn(float x, float y);
    public void actualizarMovimiento(Enemigo enemigo) {
    if (!plataformaDebajoDe(enemigo)) {
        // Aumentar velocidad de caída solo hasta un máximo
        velocidadVertical += gravedad*0.016;
        if (velocidadVertical > 100f)  // límite de caída
            velocidadVertical = 100f;

        enemigo.setEnSuelo(false);
        enemigo.setPosY(enemigo.getPosY() + velocidadVertical);
    } else {
        enemigo.setPosY(enemigo.getPosY() + velocidadVertical);
        if (!enemigo.isEnSuelo()) {
            enemigo.setEnSuelo(true);
            velocidadVertical = 0;
        }

    }
   


}
    public void moverHorizontal(Enemigo enemigo, int direccion){
        enemigo.setPosX(enemigo.getPosX() + enemigo.getVelocidadMovimiento() * direccion*0.016f);
    }

    public void saltar(Enemigo enemigo){
        System.out.println("se llama a saltar");
        if(enemigo.isEnSuelo()){
            velocidadVertical=-impulsoSalto;
            enemigo.setEnSuelo(false);
        }
    }
    public void bajar(Enemigo enemigo){
        System.out.println("se llama a bajar");
        if(enemigo.isEnSuelo()){
            velocidadVertical=impulsoBajar;
            enemigo.setEnSuelo(false);
        }
    }
  
    public abstract float getAlturaPlataformaDebajo(Enemigo enemigo);
    protected boolean plataformaDebajoDe(Enemigo enemigo){
        return plataformaEn(enemigo.getPosX(), enemigo.getPosY() + enemigo.getAlto() + 1);
    }
}
