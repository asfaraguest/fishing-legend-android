package com.fishinglegend.j2me.rms;

import com.fishinglegend.engine.J2meContext;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class RecordStore {
    private final File storeDir;
    private int numRecords;

    private RecordStore(File storeDir) {
        this.storeDir = storeDir;
        this.numRecords = readNumRecords();
    }

    public static synchronized RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) throws Exception {
        File dir = new File(J2meContext.INSTANCE.requireContext().getFilesDir(), "rms/" + recordStoreName);
        if (!dir.exists()) {
            if (!createIfNecessary) {
                throw new IOException("RecordStore not found: " + recordStoreName);
            }
            if (!dir.mkdirs()) {
                throw new IOException("Cannot create RecordStore dir: " + recordStoreName);
            }
        }
        return new RecordStore(dir);
    }

    public synchronized int getNumRecords() {
        return numRecords;
    }

    public synchronized int addRecord(byte[] data, int offset, int numBytes) throws Exception {
        int newId = numRecords + 1;
        writeRecordFile(newId, data, offset, numBytes);
        numRecords = newId;
        writeNumRecords(numRecords);
        return newId;
    }

    public synchronized void setRecord(int recordId, byte[] newData, int offset, int numBytes) throws Exception {
        if (recordId < 1 || recordId > numRecords) {
            throw new IllegalArgumentException("Invalid recordId: " + recordId);
        }
        writeRecordFile(recordId, newData, offset, numBytes);
    }

    public synchronized byte[] getRecord(int recordId) throws Exception {
        if (recordId < 1 || recordId > numRecords) {
            throw new IllegalArgumentException("Invalid recordId: " + recordId);
        }
        File f = recordFile(recordId);
        if (!f.exists() || f.length() == 0) {
            return null;
        }
        byte[] buf = new byte[(int) f.length()];
        try (FileInputStream fis = new FileInputStream(f);
             DataInputStream dis = new DataInputStream(fis)) {
            dis.readFully(buf);
        }
        return buf;
    }

    public synchronized void closeRecordStore() {
        // Files are flushed on each write
    }

    private File recordFile(int recordId) {
        return new File(storeDir, "rec_" + recordId + ".bin");
    }

    private void writeRecordFile(int recordId, byte[] data, int offset, int numBytes) throws IOException {
        File f = recordFile(recordId);
        try (FileOutputStream fos = new FileOutputStream(f)) {
            if (data != null && numBytes > 0) {
                fos.write(data, offset, numBytes);
            }
        }
    }

    private int readNumRecords() {
        File meta = new File(storeDir, "meta.dat");
        if (!meta.exists()) {
            return 0;
        }
        try (DataInputStream dis = new DataInputStream(new FileInputStream(meta))) {
            return Math.max(0, dis.readInt());
        } catch (IOException e) {
            return 0;
        }
    }

    private void writeNumRecords(int count) throws IOException {
        File meta = new File(storeDir, "meta.dat");
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(meta))) {
            dos.writeInt(count);
        }
    }
}
