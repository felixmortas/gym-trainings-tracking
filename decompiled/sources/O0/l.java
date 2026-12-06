package O0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p191o0.AbstractC2240a;
import p191o0.I;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class l implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f5337d = h(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f5338e = h(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f5339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f5340g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f5341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f5342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f5343c;

    public interface b {
        void i(e eVar, long j10, long j11, boolean z10);

        void m(e eVar, long j10, long j11);

        c o(e eVar, long j10, long j11, IOException iOException, int i10);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5345b;

        public boolean c() {
            int i10 = this.f5344a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f5344a = i10;
            this.f5345b = j10;
        }
    }

    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f5347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f5348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f5349d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IOException f5350e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5351f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Thread f5352g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f5353h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f5354i;

        public d(Looper looper, e eVar, b bVar, int i10, long j10) {
            super(looper);
            this.f5347b = eVar;
            this.f5349d = bVar;
            this.f5346a = i10;
            this.f5348c = j10;
        }

        private void b() {
            this.f5350e = null;
            l.this.f5341a.execute((Runnable) AbstractC2240a.e(l.this.f5342b));
        }

        private void c() {
            l.this.f5342b = null;
        }

        private long d() {
            return Math.min((this.f5351f - 1) * 1000, 5000);
        }

        public void a(boolean z10) {
            this.f5354i = z10;
            this.f5350e = null;
            if (hasMessages(1)) {
                this.f5353h = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f5353h = true;
                        this.f5347b.b();
                        Thread thread = this.f5352g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z10) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) AbstractC2240a.e(this.f5349d)).i(this.f5347b, jElapsedRealtime, jElapsedRealtime - this.f5348c, true);
                this.f5349d = null;
            }
        }

        public void e(int i10) throws IOException {
            IOException iOException = this.f5350e;
            if (iOException != null && this.f5351f > i10) {
                throw iOException;
            }
        }

        public void f(long j10) {
            AbstractC2240a.g(l.this.f5342b == null);
            l.this.f5342b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f5354i) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f5348c;
            b bVar = (b) AbstractC2240a.e(this.f5349d);
            if (this.f5353h) {
                bVar.i(this.f5347b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.m(this.f5347b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    p191o0.q.d("LoadTask", "Unexpected exception handling load completed", e10);
                    l.this.f5343c = new h(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f5350e = iOException;
            int i12 = this.f5351f + 1;
            this.f5351f = i12;
            c cVarO = bVar.o(this.f5347b, jElapsedRealtime, j10, iOException, i12);
            if (cVarO.f5344a == 3) {
                l.this.f5343c = this.f5350e;
            } else if (cVarO.f5344a != 2) {
                if (cVarO.f5344a == 1) {
                    this.f5351f = 1;
                }
                f(cVarO.f5345b != -9223372036854775807L ? cVarO.f5345b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f5353h;
                    this.f5352g = Thread.currentThread();
                }
                if (!z10) {
                    I.a("load:" + this.f5347b.getClass().getSimpleName());
                    try {
                        this.f5347b.load();
                        I.b();
                    } catch (Throwable th) {
                        I.b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f5352g = null;
                    Thread.interrupted();
                }
                if (this.f5354i) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f5354i) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f5354i) {
                    p191o0.q.d("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(4, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f5354i) {
                    return;
                }
                p191o0.q.d("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(3, new h(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f5354i) {
                    return;
                }
                p191o0.q.d("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(3, new h(e13)).sendToTarget();
            }
        }
    }

    public interface e {
        void b();

        void load();
    }

    public interface f {
        void p();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f5356a;

        public g(f fVar) {
            this.f5356a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5356a.p();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unexpected ");
            sb2.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th);
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f5339f = new c(2, j10);
        f5340g = new c(3, j10);
    }

    public l(String str) {
        this.f5341a = N.V0("ExoPlayer:Loader:" + str);
    }

    public static c h(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    @Override // O0.m
    public void c() throws IOException {
        k(androidx.customview.widget.a.INVALID_ID);
    }

    public void f() {
        ((d) AbstractC2240a.i(this.f5342b)).a(false);
    }

    public void g() {
        this.f5343c = null;
    }

    public boolean i() {
        return this.f5343c != null;
    }

    public boolean j() {
        return this.f5342b != null;
    }

    public void k(int i10) throws IOException {
        IOException iOException = this.f5343c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f5342b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f5346a;
            }
            dVar.e(i10);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d dVar = this.f5342b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f5341a.execute(new g(fVar));
        }
        this.f5341a.shutdown();
    }

    public long n(e eVar, b bVar, int i10) {
        Looper looper = (Looper) AbstractC2240a.i(Looper.myLooper());
        this.f5343c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, eVar, bVar, i10, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
