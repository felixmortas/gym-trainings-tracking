package p337z3;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.IOException;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable, Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f39118f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f39121a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final h f39122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f39123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Throwable f39124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class f39117e = a.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final g f39119g = new C0666a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f39120h = new b();

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    class C0666a implements g {
        C0666a() {
        }

        @Override // p337z3.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(Closeable closeable) {
            try {
                p285v3.b.a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    class b implements c {
        b() {
        }

        @Override // z3.a.c
        public void a(h hVar, Throwable th) {
            Object objF = hVar.f();
            p298w3.a.G(a.f39117e, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(hVar)), objF == null ? null : objF.getClass().getName());
        }

        @Override // z3.a.c
        public boolean b() {
            return false;
        }
    }

    public interface c {
        void a(h hVar, Throwable th);

        boolean b();
    }

    protected a(h hVar, c cVar, Throwable th) {
        this.f39122b = (h) k.g(hVar);
        hVar.b();
        this.f39123c = cVar;
        this.f39124d = th;
    }

    public static a B0(Object obj, g gVar, c cVar, Throwable th) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Bitmap) || (obj instanceof d)) {
            int i10 = f39118f;
            if (i10 == 1) {
                return new p337z3.c(obj, gVar, cVar, th);
            }
            if (i10 == 2) {
                return new f(obj, gVar, cVar, th);
            }
            if (i10 == 3) {
                return new e(obj);
            }
        }
        return new p337z3.b(obj, gVar, cVar, th);
    }

    public static boolean b0(a aVar) {
        return aVar != null && aVar.X();
    }

    public static a d0(Closeable closeable) {
        return j0(closeable, f39119g);
    }

    public static a i0(Closeable closeable, c cVar) {
        if (closeable == null) {
            return null;
        }
        return B0(closeable, f39119g, cVar, cVar.b() ? new Throwable() : null);
    }

    public static a j0(Object obj, g gVar) {
        return q0(obj, gVar, f39120h);
    }

    public static a k(a aVar) {
        if (aVar != null) {
            return aVar.j();
        }
        return null;
    }

    public static void o(a aVar) {
        if (aVar != null) {
            aVar.close();
        }
    }

    public static a q0(Object obj, g gVar, c cVar) {
        if (obj == null) {
            return null;
        }
        return B0(obj, gVar, cVar, cVar.b() ? new Throwable() : null);
    }

    public int M() {
        if (X()) {
            return System.identityHashCode(this.f39122b.f());
        }
        return 0;
    }

    public synchronized boolean X() {
        return !this.f39121a;
    }

    /* JADX INFO: renamed from: b */
    public abstract a clone();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.f39121a) {
                    return;
                }
                this.f39121a = true;
                this.f39122b.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized a j() {
        if (!X()) {
            return null;
        }
        return clone();
    }

    public synchronized Object v() {
        k.i(!this.f39121a);
        return k.g(this.f39122b.f());
    }

    protected a(Object obj, g gVar, c cVar, Throwable th, boolean z10) {
        this.f39122b = new h(obj, gVar, z10);
        this.f39123c = cVar;
        this.f39124d = th;
    }
}
