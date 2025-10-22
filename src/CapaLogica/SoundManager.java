package CapaLogica;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundManager {

    private static final String SOUND_FOLDER = "Assets/Sonido";
    private static Clip currentClip;

    public static void playSound(String fileName) {
         stopCurrent(); // 🔹 Detenemos lo que esté sonando antes de empezar otro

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

             clip.addLineListener(event -> {
            if (event.getType() == LineEvent.Type.STOP) {
                clip.close();
            }
        });


        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void loopSound(String fileName) {
        try {
            File soundFile = new File(SOUND_FOLDER + File.separator + fileName);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

      public static void stopCurrent() {
        if (currentClip != null && currentClip.isRunning()) {
            currentClip.stop();
            currentClip.close();
        }
    }
}