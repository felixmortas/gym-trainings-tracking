package p191o0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class E implements InterfaceC2243d {
    protected E() {
    }

    @Override // p191o0.InterfaceC2243d
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // p191o0.InterfaceC2243d
    public long b() {
        return System.nanoTime();
    }

    @Override // p191o0.InterfaceC2243d
    public long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p191o0.InterfaceC2243d
    public long d() {
        return SystemClock.uptimeMillis();
    }

    @Override // p191o0.InterfaceC2243d
    public InterfaceC2252m e(Looper looper, Handler.Callback callback) {
        return new F(new Handler(looper, callback));
    }

    @Override // p191o0.InterfaceC2243d
    public void f() {
    }
}
