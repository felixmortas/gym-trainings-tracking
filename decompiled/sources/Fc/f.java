package Fc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public class f extends Handler implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f2975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f2977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2978d;

    public f(c cVar, Looper looper, int i10) {
        super(looper);
        this.f2977c = cVar;
        this.f2976b = i10;
        this.f2975a = new k();
    }

    @Override // Fc.l
    public void a(q qVar, Object obj) {
        j jVarA = j.a(qVar, obj);
        synchronized (this) {
            try {
                this.f2975a.a(jVarA);
                if (!this.f2978d) {
                    this.f2978d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new e("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                j jVarB = this.f2975a.b();
                if (jVarB == null) {
                    synchronized (this) {
                        jVarB = this.f2975a.b();
                        if (jVarB == null) {
                            this.f2978d = false;
                            return;
                        }
                    }
                }
                this.f2977c.g(jVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f2976b);
            if (!sendMessage(obtainMessage())) {
                throw new e("Could not send handler message");
            }
            this.f2978d = true;
        } catch (Throwable th) {
            this.f2978d = false;
            throw th;
        }
    }
}
