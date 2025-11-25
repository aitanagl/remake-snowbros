package Helpers;

import javax.sound.sampled.*;

import Fabricas.ClaveFabricaSprites;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class SoundManager {
    private static final String SOUND_FOLDER_ORIGINAL = "src/main/resources/Assets/Sonido/Originales";
    private static final String SOUND_FOLDER_ALTERNATIVO = "src/main/resources/Assets/Sonido/Alternativos";
    private static final HashMap<String, Clip> clips = new HashMap<>();
    private static final SoundThread soundThread = new SoundThread();
    private static String soundFolder;
    
    static {
        soundThread.start();
    }

    public interface SoundCompletionListener {
        void onSoundCompleted();
    }

    private String getSoundFolder() {
        return soundFolder;
    }

    public static void setSoundFolder(ClaveFabricaSprites clave) {
        if(clave==ClaveFabricaSprites.ALTERNATIVOS) {
            soundFolder = SOUND_FOLDER_ALTERNATIVO;
        }
        else {
            soundFolder = SOUND_FOLDER_ORIGINAL;
        }
    }

    private static class SoundThread extends Thread {
        private final Queue<SoundTask> taskQueue = new LinkedList<>();
        private volatile boolean running = true;
        
        public SoundThread() {
            super("SoundManager-Thread");
            setDaemon(true);
        }
        
        @Override
        public void run() {
            while (running) {
                SoundTask task = null;
                
                synchronized (taskQueue) {
                    while (taskQueue.isEmpty() && running) {
                        try {
                            taskQueue.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    
                    if (!running) break;
                    task = taskQueue.poll();
                }
                
                if (task != null) {
                    task.execute();
                }
            }
        }
        
        public void addTask(SoundTask task) {
            synchronized (taskQueue) {
                taskQueue.offer(task);
                taskQueue.notify();
            }
        }
        
        public void shutdown() {
            running = false;
            synchronized (taskQueue) {
                taskQueue.notify();
            }
        }
    }

    private interface SoundTask {
        void execute();
    }

    // ========== MÉTODOS PÚBLICOS ==========

    public static void playSound(String id, String fileName) {
        playSound(id, fileName, null);
    }

    public static void playSound(String id, String fileName, SoundCompletionListener listener) {
        soundThread.addTask(() -> {
            stopSoundInternal(id);
            loadAndPlaySound(id, fileName, false, listener);
        });
    }

    public static void loopSound(String id, String fileName) {
        soundThread.addTask(() -> {
            stopSoundInternal(id);
            loadAndPlaySound(id, fileName, true, null);
        });
    }

    public static void stopSound(String id) {
        soundThread.addTask(() -> stopSoundInternal(id));
    }

    public static void stopAll() {
        System.out.println("STOP ALL MUSIC");
        soundThread.addTask(() -> {
            for (String id : clips.keySet().toArray(new String[0])) {
                stopSoundInternal(id);
            }
        });
    }

    public static void setVolume(String id, float volume) {
        soundThread.addTask(() -> {
            Clip clip = clips.get(id);
            if (clip != null && clip.isOpen()) {
                try {
                    FloatControl volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                    float dB = (float) (Math.log(Math.max(0.0001f, volume)) / Math.log(10.0) * 20.0);
                    volumeControl.setValue(Math.max(volumeControl.getMinimum(), 
                                                   Math.min(dB, volumeControl.getMaximum())));
                } catch (IllegalArgumentException e) {
                    System.err.println("Control de volumen no disponible para: " + id);
                }
            }
        });
    }

    public static boolean isPlaying(String id) {
        synchronized (clips) {
            Clip clip = clips.get(id);
            return clip != null && clip.isRunning();
        }
    }

    public static void shutdown() {
        stopAll();
        soundThread.shutdown();
        try {
            soundThread.join(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ========== MÉTODOS INTERNOS ==========

    private static void loadAndPlaySound(String id, String fileName, boolean loop, SoundCompletionListener listener) {
        try {
            File soundFile = new File(soundFolder + File.separator + fileName);
            if (!soundFile.exists()) {
                System.err.println("Archivo no encontrado: " + soundFile.getAbsolutePath());
                if (listener != null) {
                    listener.onSoundCompleted();
                }
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
                
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        soundThread.addTask(() -> {
                            clip.close();
                            synchronized (clips) {
                                clips.remove(id);
                            }
                            try {
                                audioStream.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            
                            if (listener != null) {
                                listener.onSoundCompleted();
                            }
                        });
                    }
                });
            }

            synchronized (clips) {
                clips.put(id, clip);
            }

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error al cargar sonido '" + fileName + "': " + e.getMessage());
            e.printStackTrace();
            if (listener != null) {
                listener.onSoundCompleted();
            }
        }
    }

    private static void stopSoundInternal(String id) {
        Clip clip;
        synchronized (clips) {
            clip = clips.remove(id);
        }
        
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            if (clip.isOpen()) {
                clip.close();
            }
        }
    }
}