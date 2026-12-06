package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f19700b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f19703e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f19701c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f19702d = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.facebook.imagepipeline.image.h f19704f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f19705g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f f19706h = f.IDLE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f19707i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f19708j = 0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            G.this.d();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            G.this.j();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19711a;

        static {
            int[] iArr = new int[f.values().length];
            f19711a = iArr;
            try {
                iArr[f.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19711a[f.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19711a[f.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19711a[f.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void a(com.facebook.imagepipeline.image.h hVar, int i10);
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ScheduledExecutorService f19712a;

        static ScheduledExecutorService a() {
            if (f19712a == null) {
                f19712a = Executors.newSingleThreadScheduledExecutor();
            }
            return f19712a;
        }
    }

    enum f {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    public G(Executor executor, d dVar, int i10) {
        this.f19699a = executor;
        this.f19700b = dVar;
        this.f19703e = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.facebook.imagepipeline.image.h hVar;
        int i10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            hVar = this.f19704f;
            i10 = this.f19705g;
            this.f19704f = null;
            this.f19705g = 0;
            this.f19706h = f.RUNNING;
            this.f19708j = jUptimeMillis;
        }
        try {
            if (i(hVar, i10)) {
                this.f19700b.a(hVar, i10);
            }
        } finally {
            com.facebook.imagepipeline.image.h.d(hVar);
            g();
        }
    }

    private void e(long j10) {
        Runnable runnableA = p156l4.a.a(this.f19702d, "JobScheduler_enqueueJob");
        if (j10 > 0) {
            e.a().schedule(runnableA, j10, TimeUnit.MILLISECONDS);
        } else {
            runnableA.run();
        }
    }

    private void g() {
        long jMax;
        boolean z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f19706h == f.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f19708j + ((long) this.f19703e), jUptimeMillis);
                    this.f19707i = jUptimeMillis;
                    this.f19706h = f.QUEUED;
                    z10 = true;
                } else {
                    this.f19706h = f.IDLE;
                    jMax = 0;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            e(jMax - jUptimeMillis);
        }
    }

    private static boolean i(com.facebook.imagepipeline.image.h hVar, int i10) {
        return AbstractC1395c.d(i10) || AbstractC1395c.m(i10, 4) || com.facebook.imagepipeline.image.h.B0(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f19699a.execute(p156l4.a.a(this.f19701c, "JobScheduler_submitJob"));
    }

    public void c() {
        com.facebook.imagepipeline.image.h hVar;
        synchronized (this) {
            hVar = this.f19704f;
            this.f19704f = null;
            this.f19705g = 0;
        }
        com.facebook.imagepipeline.image.h.d(hVar);
    }

    public synchronized long f() {
        return this.f19708j - this.f19707i;
    }

    public boolean h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                boolean z10 = false;
                if (!i(this.f19704f, this.f19705g)) {
                    return false;
                }
                int i10 = c.f19711a[this.f19706h.ordinal()];
                if (i10 != 1) {
                    if (i10 == 3) {
                        this.f19706h = f.RUNNING_AND_PENDING;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.f19708j + ((long) this.f19703e), jUptimeMillis);
                    this.f19707i = jUptimeMillis;
                    this.f19706h = f.QUEUED;
                    z10 = true;
                }
                if (z10) {
                    e(jMax - jUptimeMillis);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k(com.facebook.imagepipeline.image.h hVar, int i10) {
        com.facebook.imagepipeline.image.h hVar2;
        if (!i(hVar, i10)) {
            return false;
        }
        synchronized (this) {
            hVar2 = this.f19704f;
            this.f19704f = com.facebook.imagepipeline.image.h.b(hVar);
            this.f19705g = i10;
        }
        com.facebook.imagepipeline.image.h.d(hVar2);
        return true;
    }
}
