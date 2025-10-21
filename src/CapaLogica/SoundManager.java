package CapaLogica;

import Assets.Sounds.*;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundManager {

    private static final String SOUND_FOLDER = "sonidos/";

    public static void playSound(String fileName) {
        try {
            File soundFile = new File(SOUND_FOLDER + fileName);
            if (!soundFile.exists()) {
                System.err.println("No se encontró el archivo de sonido: " + soundFile.getAbsolutePath());
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void loopSound(String fileName) {
        try {
            File soundFile = new File(SOUND_FOLDER + fileName);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
