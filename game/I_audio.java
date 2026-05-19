import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.UnsupportedAudioFileException;

public class I_audio {
    private File audioFile;
    private AudioInputStream audioStream;
    private Clip audioClip;

    public I_audio(String filename) {
        this.audioFile = new File(filename);
        try {
            this.audioStream = AudioSystem.getAudioInputStream(this.audioFile);
        } catch (Exception e) {
            I_prog.logger.error("Couldn't load audio file: " + e.getMessage());
        }
        try {
            this.audioClip = AudioSystem.getClip();
            this.audioClip.open(this.audioStream);
        } catch (Exception e) {
            I_prog.logger.error("Couldn't open audio stream: " + e.getMessage());
        }
    }

    public void play() {
        this.audioClip.setFramePosition(0); // Reset the position to the beginning
        this.audioClip.start();
    }

    public void stop() {
        this.audioClip.stop();
    }

    public void setVolume(float volume) {
        if (volume < 0f || volume > 1f) {
            throw new IllegalArgumentException("Volume not valid: " + volume);
        }
        FloatControl gainControl = (FloatControl) this.audioClip.getControl(FloatControl.Type.MASTER_GAIN);
        float range = gainControl.getMaximum() - gainControl.getMinimum();
        float gain = (range * volume) + gainControl.getMinimum();
        gainControl.setValue(gain);
    }

}
