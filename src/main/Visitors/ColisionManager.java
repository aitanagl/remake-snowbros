package Visitors;

import Interfaces.EntidadLogica;
import java.awt.Rectangle;
import CapaDatos.MapeoPosiciones;

public class ColisionManager {
  
  public void checkColisiones() {
  for(int i=0; i<entidades.size(); i++) {
    EntidadLogica entidadA = entidades.get(i);
    Rectangle rectA = entidadA.getBoundingBox();

    for(int j=i+1; j<entidades.size(); j++) {
      EntidadLogica entidadB = entidades.get(j);
      Rectangle rectB = entidadB.getBoundingBox();

      if(rectA.intersects(rectB)) {
        entidadA.onColision(entidadB);
        entidadB.onColision(entidadA);
      }
    }
  }

}
