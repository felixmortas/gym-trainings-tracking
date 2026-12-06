package Gb;

import java.io.Closeable;
import java.io.IOException;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final void a(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC2327e.a(th, th2);
            }
        }
    }
}
