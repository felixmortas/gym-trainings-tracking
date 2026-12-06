package io.sentry.android.core.anr;

import io.sentry.util.StringUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class AnrStackTrace implements Comparable<AnrStackTrace> {
    private static final int MAX_STACK_LENGTH = 1000;
    public final StackTraceElement[] stack;
    public final long timestampMs;

    public AnrStackTrace(long j10, StackTraceElement[] stackTraceElementArr) {
        this.timestampMs = j10;
        this.stack = stackTraceElementArr;
    }

    public static AnrStackTrace deserialize(DataInputStream dataInputStream) throws IOException {
        try {
            if (dataInputStream.readShort() == 1) {
                long j10 = dataInputStream.readLong();
                int i10 = dataInputStream.readInt();
                if (i10 >= 0 && i10 <= 1000) {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[i10];
                    for (int i11 = 0; i11 < i10; i11++) {
                        String utf = dataInputStream.readUTF();
                        String utf2 = dataInputStream.readUTF();
                        boolean z10 = dataInputStream.readBoolean();
                        String utf3 = dataInputStream.readUTF();
                        if (z10) {
                            utf3 = null;
                        }
                        stackTraceElementArr[i11] = new StackTraceElement(utf, utf2, utf3, dataInputStream.readInt());
                    }
                    return new AnrStackTrace(j10, stackTraceElementArr);
                }
            }
        } catch (EOFException unused) {
        }
        return null;
    }

    public void serialize(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(1);
        dataOutputStream.writeLong(this.timestampMs);
        dataOutputStream.writeInt(this.stack.length);
        for (StackTraceElement stackTraceElement : this.stack) {
            dataOutputStream.writeUTF(StringUtils.getOrEmpty(stackTraceElement.getClassName()));
            dataOutputStream.writeUTF(StringUtils.getOrEmpty(stackTraceElement.getMethodName()));
            String fileName = stackTraceElement.getFileName();
            dataOutputStream.writeBoolean(fileName == null);
            if (fileName == null) {
                fileName = "";
            }
            dataOutputStream.writeUTF(fileName);
            dataOutputStream.writeInt(stackTraceElement.getLineNumber());
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(AnrStackTrace anrStackTrace) {
        return Long.compare(this.timestampMs, anrStackTrace.timestampMs);
    }
}
