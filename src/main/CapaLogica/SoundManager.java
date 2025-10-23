package CapaLogica;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

public class SoundManager {

    private static final String SOUND_FOLDER = "resources/Assets/Sonido";
    private static final HashMap<String, Clip> clips = new HashMap<>();

    public static void playSound(String id, String fileName) {
        stopSound(id); // detiene si ya hay uno con ese id

        try {
            File soundFile = new File(SOUND_FOLDER + File.separator + fileName);
            if (!soundFile.exists()) {
                System.err.println("No se encontró el archivo de sonido: " + soundFile.getAbsolutePath());
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            // Guardamos el clip en el mapa para poder detenerlo después
            clips.put(id, clip);

            // Cierra automáticamente cuando termina
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    clips.remove(id);
                }
            });

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Detiene un sonido específico.
     */
    public static void stopSound(String id) {
        Clip clip = clips.get(id);
        if (clip != null) {
            if (clip.isRunning()) clip.stop();
            clip.close();
            clips.remove(id);
        }
    }

    /**
     * Detiene todos los sonidos activos.
     */
    public static void stopAll() {
        for (Clip clip : clips.values()) {
            if (clip.isRunning()) clip.stop();
            clip.close();
        }
        clips.clear();
    }

    /**
     * Reproduce un sonido en loop continuo (ideal para música de fondo)
     */
    public static void loopSound(String id, String fileName) {
        stopSound(id);

        try {
            File soundFile = new File(SOUND_FOLDER + File.separator + fileName);
            if (!soundFile.exists()) {
                System.err.println("No se encontró el archivo de sonido: " + soundFile.getAbsolutePath());
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);

            clips.put(id, clip);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}