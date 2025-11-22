package Fabricas;

public class FabricaSpritesAlternativos extends FabricaSprites {

    public FabricaSpritesAlternativos() {
        rutaACarpeta = "resources/Assets/Sprites/Alternativos/";
        inicializarRoperos();
    }
    
    public FabricaSprites getfabricasprites() {
        if (fabricasprites == null) {
            fabricasprites = new FabricaSpritesAlternativos();
        }
        return fabricasprites;
    }

    public String getFondo() {
        return "src/main/resources/Assets/Sprites/fondo_navidad.png";
    }

    public String getMusicaFondo() {
        return "Last-Christmas-_8-Bit-Version_.wav";
    }


}