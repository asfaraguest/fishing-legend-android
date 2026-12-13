package com.fishinglegend.j2me.media;

import android.media.MediaPlayer;
import com.fishinglegend.engine.J2meContext;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.CRC32;
import com.fishinglegend.j2me.media.control.VolumeControl;

public class Manager {
    public static Player createPlayer(InputStream stream, String type) throws Exception {
        if (stream == null) {
            throw new IllegalArgumentException("Audio stream is null");
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int read;
        while ((read = stream.read(buf)) != -1) {
            baos.write(buf, 0, read);
        }
        byte[] data = baos.toByteArray();

        CRC32 crc = new CRC32();
        crc.update(data);
        String ext = (type != null && type.contains("wav")) ? ".wav" : ".mid";
        File cacheFile = new File(J2meContext.INSTANCE.requireContext().getCacheDir(),
                "audio_" + Long.toHexString(crc.getValue()) + "_" + data.length + ext);
        if (!cacheFile.exists()) {
            try (FileOutputStream fos = new FileOutputStream(cacheFile)) {
                fos.write(data);
            }
        }
        return new AndroidMediaPlayerWrapper(cacheFile);
    }

    private static final class AndroidMediaPlayerWrapper implements Player, VolumeControl {
        private MediaPlayer mp;
        private boolean prepared = false;
        private boolean looping = false;
        private int volumeLevel = 50;

        AndroidMediaPlayerWrapper(File file) throws Exception {
            mp = new MediaPlayer();
            mp.setDataSource(file.getAbsolutePath());
        }

        @Override
        public synchronized void prefetch() throws Exception {
            if (mp != null && !prepared) {
                mp.prepare();
                prepared = true;
                float vol = volumeLevel / 100f;
                mp.setVolume(vol, vol);
                mp.setLooping(looping);
            }
        }

        @Override
        public synchronized void start() throws Exception {
            if (mp == null) return;
            if (!prepared) {
                prefetch();
            }
            mp.setLooping(looping);
            mp.start();
        }

        @Override
        public synchronized void stop() throws Exception {
            if (mp != null && prepared && mp.isPlaying()) {
                mp.pause();
                mp.seekTo(0);
            }
        }

        @Override
        public synchronized void deallocate() {
            // Keep prepared until close()
        }

        @Override
        public synchronized void close() {
            if (mp != null) {
                try {
                    if (prepared && mp.isPlaying()) {
                        mp.stop();
                    }
                } catch (Exception ignored) {
                }
                try {
                    mp.release();
                } catch (Exception ignored) {
                }
                mp = null;
                prepared = false;
            }
        }

        @Override
        public synchronized void setLoopCount(int count) {
            looping = (count < 0);
            if (mp != null) {
                mp.setLooping(looping);
            }
        }

        @Override
        public VolumeControl getControl(String controlType) {
            if ("VolumeControl".equals(controlType)) {
                return this;
            }
            return null;
        }

        @Override
        public synchronized int setLevel(int level) {
            volumeLevel = Math.max(0, Math.min(100, level));
            if (mp != null) {
                float vol = volumeLevel / 100f;
                mp.setVolume(vol, vol);
            }
            return volumeLevel;
        }

        @Override
        public int getLevel() {
            return volumeLevel;
        }
    }
}
