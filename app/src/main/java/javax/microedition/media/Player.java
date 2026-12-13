package javax.microedition.media;

import javax.microedition.media.control.VolumeControl;

public interface Player {
    void prefetch() throws Exception;
    void start() throws Exception;
    void stop() throws Exception;
    void deallocate();
    void close();
    void setLoopCount(int count);
    VolumeControl getControl(String controlType);
}
