package androidx.media3.exoplayer;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f15000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f15001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2243d f15002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p152l0.K f15003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f15005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f15006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f15008i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f15009j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f15010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f15013n;

    public interface a {
        void e(r0 r0Var);
    }

    public interface b {
        void v(int i10, Object obj);
    }

    public r0(a aVar, b bVar, p152l0.K k10, int i10, InterfaceC2243d interfaceC2243d, Looper looper) {
        this.f15001b = aVar;
        this.f15000a = bVar;
        this.f15003d = k10;
        this.f15006g = looper;
        this.f15002c = interfaceC2243d;
        this.f15007h = i10;
    }

    public synchronized boolean a(long j10) {
        boolean z10;
        try {
            AbstractC2240a.g(this.f15010k);
            AbstractC2240a.g(this.f15006g.getThread() != Thread.currentThread());
            long jC = this.f15002c.c() + j10;
            while (true) {
                z10 = this.f15012m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f15002c.f();
                wait(j10);
                j10 = jC - this.f15002c.c();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f15011l;
    }

    public boolean b() {
        return this.f15009j;
    }

    public Looper c() {
        return this.f15006g;
    }

    public int d() {
        return this.f15007h;
    }

    public Object e() {
        return this.f15005f;
    }

    public long f() {
        return this.f15008i;
    }

    public b g() {
        return this.f15000a;
    }

    public p152l0.K h() {
        return this.f15003d;
    }

    public int i() {
        return this.f15004e;
    }

    public synchronized boolean j() {
        return this.f15013n;
    }

    public synchronized void k(boolean z10) {
        this.f15011l = z10 | this.f15011l;
        this.f15012m = true;
        notifyAll();
    }

    public r0 l() {
        AbstractC2240a.g(!this.f15010k);
        if (this.f15008i == -9223372036854775807L) {
            AbstractC2240a.a(this.f15009j);
        }
        this.f15010k = true;
        this.f15001b.e(this);
        return this;
    }

    public r0 m(Object obj) {
        AbstractC2240a.g(!this.f15010k);
        this.f15005f = obj;
        return this;
    }

    public r0 n(int i10) {
        AbstractC2240a.g(!this.f15010k);
        this.f15004e = i10;
        return this;
    }
}
