package Hb;

import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                AbstractC2327e.a(th, th2);
            }
        }
    }
}
