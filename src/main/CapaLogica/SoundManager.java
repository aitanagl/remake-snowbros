package CapaLogica;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class SoundManager {
    private static final String SOUND_FOLDER = "src/main/resources/Assets/Sonido";
    private static final HashMap<String, Clip> clips = new HashMap<>();
    private static final SoundThread soundThread = new SoundThread();
    
    static {
        soundThread.start();
    }

    /**
     * Interfaz para callbacks cuando termina un sonido
     */
    public interface SoundCompletionListener {
        void onSoundCompleted();
    }

    /**
     * Clase interna que extiende Thread para manejar sonidos
     */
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

    /**
     * Interfaz para tareas de sonido
     */
    private interface SoundTask {
        void execute();
    }

    // ========== MÉTODOS PÚBLICOS ==========

    /**
     * Reproduce un sonido una sola vez
     */
    public static void playSound(String id, String fileName) {
        playSound(id, fileName, null);
    }

    /**
     * Reproduce un sonido una sola vez con callback cuando termina
     */
    public static void playSound(String id, String fileName, SoundCompletionListener listener) {
        soundThread.addTask(() -> {
            stopSoundInternal(id);
            loadAndPlaySound(id, fileName, false, listener);
        });
    }

    /**
     * Reproduce un sonido en loop continuo
     */
    public static void loopSound(String id, String fileName) {
        soundThread.addTask(() -> {
            stopSoundInternal(id);
            loadAndPlaySound(id, fileName, true, null);
        });
    }

    /**
     * Detiene un sonido específico
     */
    public static void stopSound(String id) {
        soundThread.addTask(() -> stopSoundInternal(id));
    }

    /**
     * Detiene todos los sonidos
     */
    public static void stopAll() {
        soundThread.addTask(() -> {
            for (String id : clips.keySet().toArray(new String[0])) {
                stopSoundInternal(id);
            }
        });
    }

    /**
     * Cambia el volumen de un sonido (0.0 a 1.0)
     */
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

    /**
     * Verifica si un sonido está reproduciéndose
     */
    public static boolean isPlaying(String id) {
        synchronized (clips) {
            Clip clip = clips.get(id);
            return clip != null && clip.isRunning();
        }
    }

    /**
     * Cierra el SoundManager y libera recursos
     */
    public static void shutdown() {
        stopAll();
        soundThread.shutdown();
        try {
            soundThread.join(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ========== MÉTODOS INTERNOS (ejecutados en el hilo de sonido) ==========

    private static void loadAndPlaySound(String id, String fileName, boolean loop, SoundCompletionListener listener) {
        try {
            File soundFile = new File(SOUND_FOLDER + File.separator + fileName);
            if (!soundFile.exists()) {
                System.err.println("Archivo no encontrado: " + soundFile.getAbsolutePath());
                if (listener != null) {
                    listener.onSoundCompleted(); // Notifica aunque falle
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
                
                // Listener para limpiar cuando termine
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
                            
                            // Ejecutar callback si existe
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
                listener.onSoundCompleted(); // Notifica aunque falle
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