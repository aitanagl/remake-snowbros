package CapaLogica;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

public class SoundManager {
    private static final String SOUND_FOLDER = "src/main/resources/Assets/Sonido";
    private static final HashMap<String, Clip> clips = new HashMap<>();

    /**
     * Reproduce un sonido y devuelve el Clip para poder escucharlo o añadirle un listener.
     */
    public static Clip playSound(String id, String fileName) {
        stopSound(id); // Detiene si ya hay un clip con ese id

        try {
            File soundFile = new File(SOUND_FOLDER + File.separator + fileName);
            if (!soundFile.exists()) {
                System.err.println("No se encontró el archivo de sonido: " + soundFile.getAbsolutePath());
                return null;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            clips.put(id, clip);

            // Cierra automáticamente al terminar
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    clips.remove(id);
                }
            });

            return clip;

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Reproduce un sonido en loop continuo (música de fondo, por ejemplo)
     */
    public static Clip loopSound(String id, String fileName) {
        stopSound(id);

        try {
            File soundFile = new File(SOUND_FOLDER + File.separator + fileName);
            if (!soundFile.exists()) {
                System.err.println("No se encontró el archivo de sonido: " + soundFile.getAbsolutePath());
                return null;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clips.put(id, clip);
            return clip;

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Detiene un sonido específico
     */
    public static void stopSound(String id) {
        Clip clip = clips.get(id);
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
        clips.remove(id);
    }

    /**
     * Detiene todos los sonidos
     */
    public static void stopAll() {
        for (Clip c : clips.values()) {
            if (c.isRunning()) c.stop();
            c.close();
        }
        clips.clear();
    }
}