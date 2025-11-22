package Fabricas;

public class FabricaSpritesOriginales extends FabricaSprites {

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

    public String getFondo() {
        return "src/main/resources/Assets/Sprites/clasico_fondo_nivel_1.png";
    }
}