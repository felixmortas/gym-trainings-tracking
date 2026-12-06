package p090g5;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f28665c = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f28666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicInteger f28667b;

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f28668a = new a();
    }

    public static a b() {
        return b.f28668a;
    }

    public int a() {
        return this.f28667b.getAndIncrement();
    }

    public Looper c(int i10) {
        int i11 = i10 % f28665c;
        if (i11 < this.f28666a.size()) {
            if (this.f28666a.get(i11) == null) {
                return Looper.getMainLooper();
            }
            Looper looper = ((HandlerThread) this.f28666a.get(i11)).getLooper();
            return looper != null ? looper : Looper.getMainLooper();
        }
        HandlerThread handlerThread = new HandlerThread("FrameDecoderExecutor-" + i11);
        handlerThread.start();
        this.f28666a.add(handlerThread);
        Looper looper2 = handlerThread.getLooper();
        return looper2 != null ? looper2 : Looper.getMainLooper();
    }

    private a() {
        this.f28666a = new ArrayList();
        this.f28667b = new AtomicInteger(0);
    }
}
