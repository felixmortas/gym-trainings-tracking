package p061e4;

import com.facebook.imagepipeline.image.h;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p073f2.f;
import p194o3.d;
import p207p3.k;
import p221q4.b;
import p293vb.H;
import p324y3.i;
import p324y3.l;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f27614h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Class f27615i = j.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f27616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f27617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f27618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f27619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f27620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f27621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C f27622g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(k fileCache, i pooledByteBufferFactory, l pooledByteStreams, Executor readExecutor, Executor writeExecutor, t imageCacheStatsTracker) {
        q.g(fileCache, "fileCache");
        q.g(pooledByteBufferFactory, "pooledByteBufferFactory");
        q.g(pooledByteStreams, "pooledByteStreams");
        q.g(readExecutor, "readExecutor");
        q.g(writeExecutor, "writeExecutor");
        q.g(imageCacheStatsTracker, "imageCacheStatsTracker");
        this.f27616a = fileCache;
        this.f27617b = pooledByteBufferFactory;
        this.f27618c = pooledByteStreams;
        this.f27619d = readExecutor;
        this.f27620e = writeExecutor;
        this.f27621f = imageCacheStatsTracker;
        C cD = C.d();
        q.f(cD, "getInstance(...)");
        this.f27622g = cD;
    }

    private final boolean g(d dVar) {
        h hVarC = this.f27622g.c(dVar);
        if (hVarC != null) {
            hVarC.close();
            p298w3.a.y(f27615i, "Found image for %s in staging area", dVar.a());
            this.f27621f.d(dVar);
            return true;
        }
        p298w3.a.y(f27615i, "Did not find image for %s in staging area", dVar.a());
        this.f27621f.j(dVar);
        try {
            return this.f27616a.c(dVar);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(Object obj, j this$0) {
        q.g(this$0, "this$0");
        Object objE = p156l4.a.e(obj, null);
        try {
            this$0.f27622g.a();
            this$0.f27616a.a();
            p156l4.a.f(objE);
            return null;
        } catch (Throwable th) {
            try {
                p156l4.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                p156l4.a.f(objE);
                throw th2;
            }
        }
    }

    private final f l(d dVar, h hVar) {
        p298w3.a.y(f27615i, "Found image for %s in staging area", dVar.a());
        this.f27621f.d(dVar);
        f fVarH = f.h(hVar);
        q.f(fVarH, "forResult(...)");
        return fVarH;
    }

    private final f n(final d dVar, final AtomicBoolean atomicBoolean) {
        try {
            final Object objD = p156l4.a.d("BufferedDiskCache_getAsync");
            return f.b(new Callable() { // from class: e4.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.o(objD, atomicBoolean, this, dVar);
                }
            }, this.f27619d);
        } catch (Exception e10) {
            p298w3.a.H(f27615i, e10, "Failed to schedule disk-cache read for %s", dVar.a());
            return f.g(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o(Object obj, AtomicBoolean isCancelled, j this$0, d key) {
        q.g(isCancelled, "$isCancelled");
        q.g(this$0, "this$0");
        q.g(key, "$key");
        Object objE = p156l4.a.e(obj, null);
        try {
            if (isCancelled.get()) {
                throw new CancellationException();
            }
            h hVarC = this$0.f27622g.c(key);
            if (hVarC != null) {
                p298w3.a.y(f27615i, "Found image for %s in staging area", key.a());
                this$0.f27621f.d(key);
            } else {
                p298w3.a.y(f27615i, "Did not find image for %s in staging area", key.a());
                this$0.f27621f.j(key);
                try {
                    p324y3.h hVarR = this$0.r(key);
                    if (hVarR == null) {
                        p156l4.a.f(objE);
                        return null;
                    }
                    p337z3.a aVarD0 = p337z3.a.d0(hVarR);
                    q.f(aVarD0, "of(...)");
                    try {
                        h hVar = new h(aVarD0);
                        p337z3.a.o(aVarD0);
                        hVarC = hVar;
                    } catch (Throwable th) {
                        p337z3.a.o(aVarD0);
                        throw th;
                    }
                } catch (Exception unused) {
                    p156l4.a.f(objE);
                    return null;
                }
            }
            if (!Thread.interrupted()) {
                p156l4.a.f(objE);
                return hVarC;
            }
            p298w3.a.x(f27615i, "Host thread was interrupted, decreasing reference count");
            hVarC.close();
            throw new InterruptedException();
        } catch (Throwable th2) {
            try {
                p156l4.a.c(obj, th2);
                throw th2;
            } catch (Throwable th3) {
                p156l4.a.f(objE);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Object obj, j this$0, d key, h hVar) {
        q.g(this$0, "this$0");
        q.g(key, "$key");
        Object objE = p156l4.a.e(obj, null);
        try {
            this$0.u(key, hVar);
            C c10 = this$0.f27622g;
            q.d(hVar);
            c10.h(key, hVar);
            h.d(hVar);
            p156l4.a.f(objE);
        } catch (Throwable th) {
            try {
                p156l4.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                C c11 = this$0.f27622g;
                q.d(hVar);
                c11.h(key, hVar);
                h.d(hVar);
                p156l4.a.f(objE);
                throw th2;
            }
        }
    }

    private final p324y3.h r(d dVar) throws IOException {
        try {
            Class cls = f27615i;
            p298w3.a.y(cls, "Disk cache read for %s", dVar.a());
            p181n3.a aVarE = this.f27616a.e(dVar);
            if (aVarE == null) {
                p298w3.a.y(cls, "Disk cache miss for %s", dVar.a());
                this.f27621f.a(dVar);
                return null;
            }
            p298w3.a.y(cls, "Found entry in disk cache for %s", dVar.a());
            this.f27621f.b(dVar);
            InputStream inputStreamA = aVarE.a();
            try {
                p324y3.h hVarB = this.f27617b.b(inputStreamA, (int) aVarE.size());
                inputStreamA.close();
                p298w3.a.y(cls, "Successful read from disk cache for %s", dVar.a());
                return hVarB;
            } catch (Throwable th) {
                inputStreamA.close();
                throw th;
            }
        } catch (IOException e10) {
            p298w3.a.H(f27615i, e10, "Exception reading from cache for %s", dVar.a());
            this.f27621f.l(dVar);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void t(Object obj, j this$0, d key) {
        q.g(this$0, "this$0");
        q.g(key, "$key");
        Object objE = p156l4.a.e(obj, null);
        try {
            this$0.f27622g.g(key);
            this$0.f27616a.b(key);
            p156l4.a.f(objE);
            return null;
        } catch (Throwable th) {
            try {
                p156l4.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                p156l4.a.f(objE);
                throw th2;
            }
        }
    }

    private final void u(d dVar, final h hVar) {
        Class cls = f27615i;
        p298w3.a.y(cls, "About to write to disk-cache for key %s", dVar.a());
        try {
            this.f27616a.g(dVar, new p194o3.j() { // from class: e4.i
                @Override // p194o3.j
                public final void a(OutputStream outputStream) {
                    j.v(hVar, this, outputStream);
                }
            });
            this.f27621f.f(dVar);
            p298w3.a.y(cls, "Successful disk-cache write for key %s", dVar.a());
        } catch (IOException e10) {
            p298w3.a.H(f27615i, e10, "Failed to write to disk-cache for key %s", dVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(h hVar, j this$0, OutputStream os) {
        q.g(this$0, "this$0");
        q.g(os, "os");
        q.d(hVar);
        InputStream inputStreamV = hVar.V();
        if (inputStreamV == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this$0.f27618c.a(inputStreamV, os);
    }

    public final void f(d key) {
        q.g(key, "key");
        this.f27616a.f(key);
    }

    public final f h() {
        this.f27622g.a();
        final Object objD = p156l4.a.d("BufferedDiskCache_clearAll");
        try {
            return f.b(new Callable() { // from class: e4.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.i(objD, this);
                }
            }, this.f27620e);
        } catch (Exception e10) {
            p298w3.a.H(f27615i, e10, "Failed to schedule disk-cache clear", new Object[0]);
            return f.g(e10);
        }
    }

    public final boolean j(d key) {
        q.g(key, "key");
        return this.f27622g.b(key) || this.f27616a.d(key);
    }

    public final boolean k(d key) {
        q.g(key, "key");
        if (j(key)) {
            return true;
        }
        return g(key);
    }

    public final f m(d key, AtomicBoolean isCancelled) {
        f fVarN;
        f fVarL;
        q.g(key, "key");
        q.g(isCancelled, "isCancelled");
        if (!b.d()) {
            h hVarC = this.f27622g.c(key);
            return (hVarC == null || (fVarL = l(key, hVarC)) == null) ? n(key, isCancelled) : fVarL;
        }
        b.a("BufferedDiskCache#get");
        try {
            h hVarC2 = this.f27622g.c(key);
            if (hVarC2 == null || (fVarN = l(key, hVarC2)) == null) {
                fVarN = n(key, isCancelled);
            }
            return fVarN;
        } finally {
            b.b();
        }
    }

    public final void p(final d key, h encodedImage) {
        q.g(key, "key");
        q.g(encodedImage, "encodedImage");
        if (!b.d()) {
            if (!h.B0(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f27622g.f(key, encodedImage);
            final h hVarB = h.b(encodedImage);
            try {
                final Object objD = p156l4.a.d("BufferedDiskCache_putAsync");
                this.f27620e.execute(new Runnable() { // from class: e4.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD, this, key, hVarB);
                    }
                });
                return;
            } catch (Exception e10) {
                p298w3.a.H(f27615i, e10, "Failed to schedule disk-cache write for %s", key.a());
                this.f27622g.h(key, encodedImage);
                h.d(hVarB);
                return;
            }
        }
        b.a("BufferedDiskCache#put");
        try {
            if (!h.B0(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f27622g.f(key, encodedImage);
            final h hVarB2 = h.b(encodedImage);
            try {
                final Object objD2 = p156l4.a.d("BufferedDiskCache_putAsync");
                this.f27620e.execute(new Runnable() { // from class: e4.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD2, this, key, hVarB2);
                    }
                });
            } catch (Exception e11) {
                p298w3.a.H(f27615i, e11, "Failed to schedule disk-cache write for %s", key.a());
                this.f27622g.h(key, encodedImage);
                h.d(hVarB2);
            }
            H h10 = H.f36859a;
            b.b();
        } catch (Throwable th) {
            b.b();
            throw th;
        }
    }

    public final f s(final d key) {
        q.g(key, "key");
        this.f27622g.g(key);
        try {
            final Object objD = p156l4.a.d("BufferedDiskCache_remove");
            return f.b(new Callable() { // from class: e4.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.t(objD, this, key);
                }
            }, this.f27620e);
        } catch (Exception e10) {
            p298w3.a.H(f27615i, e10, "Failed to schedule disk-cache remove for %s", key.a());
            return f.g(e10);
        }
    }
}
