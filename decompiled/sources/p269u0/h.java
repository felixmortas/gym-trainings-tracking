package p269u0;

import java.util.ArrayDeque;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f36100a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f36104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g[] f36105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f36107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f36108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f36109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f36110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f36111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f36112m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f36101b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f36113n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f36102c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f36103d = new ArrayDeque();

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h.this.v();
        }
    }

    protected h(f[] fVarArr, g[] gVarArr) {
        this.f36104e = fVarArr;
        this.f36106g = fVarArr.length;
        for (int i10 = 0; i10 < this.f36106g; i10++) {
            this.f36104e[i10] = i();
        }
        this.f36105f = gVarArr;
        this.f36107h = gVarArr.length;
        for (int i11 = 0; i11 < this.f36107h; i11++) {
            this.f36105f[i11] = j();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f36100a = aVar;
        aVar.start();
    }

    private boolean h() {
        return !this.f36102c.isEmpty() && this.f36107h > 0;
    }

    private boolean m() {
        e eVarK;
        synchronized (this.f36101b) {
            while (!this.f36111l && !h()) {
                try {
                    this.f36101b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f36111l) {
                return false;
            }
            f fVar = (f) this.f36102c.removeFirst();
            g[] gVarArr = this.f36105f;
            int i10 = this.f36107h - 1;
            this.f36107h = i10;
            g gVar = gVarArr[i10];
            boolean z10 = this.f36110k;
            this.f36110k = false;
            if (fVar.k()) {
                gVar.f(4);
            } else {
                gVar.f36097b = fVar.f36091f;
                if (fVar.l()) {
                    gVar.f(134217728);
                }
                if (!p(fVar.f36091f)) {
                    gVar.f36099d = true;
                }
                try {
                    eVarK = l(fVar, gVar, z10);
                } catch (OutOfMemoryError e10) {
                    eVarK = k(e10);
                } catch (RuntimeException e11) {
                    eVarK = k(e11);
                }
                if (eVarK != null) {
                    synchronized (this.f36101b) {
                        this.f36109j = eVarK;
                    }
                    return false;
                }
            }
            synchronized (this.f36101b) {
                try {
                    if (this.f36110k) {
                        gVar.q();
                    } else if (gVar.f36099d) {
                        this.f36112m++;
                        gVar.q();
                    } else {
                        gVar.f36098c = this.f36112m;
                        this.f36112m = 0;
                        this.f36103d.addLast(gVar);
                    }
                    s(fVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void q() {
        if (h()) {
            this.f36101b.notify();
        }
    }

    private void r() throws e {
        e eVar = this.f36109j;
        if (eVar != null) {
            throw eVar;
        }
    }

    private void s(f fVar) {
        fVar.g();
        f[] fVarArr = this.f36104e;
        int i10 = this.f36106g;
        this.f36106g = i10 + 1;
        fVarArr[i10] = fVar;
    }

    private void u(g gVar) {
        gVar.g();
        g[] gVarArr = this.f36105f;
        int i10 = this.f36107h;
        this.f36107h = i10 + 1;
        gVarArr[i10] = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (m());
    }

    @Override // p269u0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void d(f fVar) {
        synchronized (this.f36101b) {
            r();
            AbstractC2240a.a(fVar == this.f36108i);
            this.f36102c.addLast(fVar);
            q();
            this.f36108i = null;
        }
    }

    @Override // p269u0.d
    public final void e(long j10) {
        synchronized (this.f36101b) {
            try {
                AbstractC2240a.g(this.f36106g == this.f36104e.length || this.f36110k);
                this.f36113n = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p269u0.d
    public final void flush() {
        synchronized (this.f36101b) {
            try {
                this.f36110k = true;
                this.f36112m = 0;
                f fVar = this.f36108i;
                if (fVar != null) {
                    s(fVar);
                    this.f36108i = null;
                }
                while (!this.f36102c.isEmpty()) {
                    s((f) this.f36102c.removeFirst());
                }
                while (!this.f36103d.isEmpty()) {
                    ((g) this.f36103d.removeFirst()).q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract f i();

    protected abstract g j();

    protected abstract e k(Throwable th);

    protected abstract e l(f fVar, g gVar, boolean z10);

    @Override // p269u0.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final f f() {
        f fVar;
        synchronized (this.f36101b) {
            r();
            AbstractC2240a.g(this.f36108i == null);
            int i10 = this.f36106g;
            if (i10 == 0) {
                fVar = null;
            } else {
                f[] fVarArr = this.f36104e;
                int i11 = i10 - 1;
                this.f36106g = i11;
                fVar = fVarArr[i11];
            }
            this.f36108i = fVar;
        }
        return fVar;
    }

    @Override // p269u0.d, D0.c
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final g a() {
        synchronized (this.f36101b) {
            try {
                r();
                if (this.f36103d.isEmpty()) {
                    return null;
                }
                return (g) this.f36103d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean p(long j10) {
        boolean z10;
        synchronized (this.f36101b) {
            long j11 = this.f36113n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    @Override // p269u0.d
    public void release() {
        synchronized (this.f36101b) {
            this.f36111l = true;
            this.f36101b.notify();
        }
        try {
            this.f36100a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    protected void t(g gVar) {
        synchronized (this.f36101b) {
            u(gVar);
            q();
        }
    }

    protected final void w(int i10) {
        AbstractC2240a.g(this.f36106g == this.f36104e.length);
        for (f fVar : this.f36104e) {
            fVar.r(i10);
        }
    }
}
