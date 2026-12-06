package A2;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class z implements f, f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile E2.n.a f463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile d f464g;

    class a implements com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ E2.n.a f465a;

        a(E2.n.a aVar) {
            this.f465a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (z.this.g(this.f465a)) {
                z.this.i(this.f465a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (z.this.g(this.f465a)) {
                z.this.h(this.f465a, obj);
            }
        }
    }

    z(g gVar, f.a aVar) {
        this.f458a = gVar;
        this.f459b = aVar;
    }

    private boolean d(Object obj) throws Throwable {
        Throwable th;
        long jB = S2.g.b();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e eVarO = this.f458a.o(obj);
            Object objA = eVarO.a();
            p323y2.d dVarQ = this.f458a.q(objA);
            e eVar = new e(dVarQ, objA, this.f458a.k());
            d dVar = new d(this.f463f.f1929a, this.f458a.p());
            C2.a aVarD = this.f458a.d();
            aVarD.a(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + S2.g.a(jB));
            }
            if (aVarD.b(dVar) != null) {
                this.f464g = dVar;
                this.f461d = new c(Collections.singletonList(this.f463f.f1929a), this.f458a, this);
                this.f463f.f1931c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f464g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f459b.c(this.f463f.f1929a, eVarO.a(), this.f463f.f1931c, this.f463f.f1931c.d(), this.f463f.f1929a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f463f.f1931c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean f() {
        return this.f460c < this.f458a.g().size();
    }

    private void j(E2.n.a aVar) {
        this.f463f.f1931c.e(this.f458a.l(), new a(aVar));
    }

    @Override // A2.f.a
    public void a(p323y2.f fVar, Exception exc, com.bumptech.glide.load.data.d dVar, p323y2.a aVar) {
        this.f459b.a(fVar, exc, dVar, this.f463f.f1931c.d());
    }

    @Override // A2.f
    public boolean b() {
        if (this.f462e != null) {
            Object obj = this.f462e;
            this.f462e = null;
            try {
                if (!d(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f461d != null && this.f461d.b()) {
            return true;
        }
        this.f461d = null;
        this.f463f = null;
        boolean z10 = false;
        while (!z10 && f()) {
            List listG = this.f458a.g();
            int i10 = this.f460c;
            this.f460c = i10 + 1;
            this.f463f = (E2.n.a) listG.get(i10);
            if (this.f463f != null && (this.f458a.e().c(this.f463f.f1931c.d()) || this.f458a.u(this.f463f.f1931c.a()))) {
                j(this.f463f);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // A2.f.a
    public void c(p323y2.f fVar, Object obj, com.bumptech.glide.load.data.d dVar, p323y2.a aVar, p323y2.f fVar2) {
        this.f459b.c(fVar, obj, dVar, this.f463f.f1931c.d(), fVar);
    }

    @Override // A2.f
    public void cancel() {
        E2.n.a aVar = this.f463f;
        if (aVar != null) {
            aVar.f1931c.cancel();
        }
    }

    @Override // A2.f.a
    public void e() {
        throw new UnsupportedOperationException();
    }

    boolean g(E2.n.a aVar) {
        E2.n.a aVar2 = this.f463f;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(E2.n.a aVar, Object obj) {
        j jVarE = this.f458a.e();
        if (obj != null && jVarE.c(aVar.f1931c.d())) {
            this.f462e = obj;
            this.f459b.e();
        } else {
            f.a aVar2 = this.f459b;
            p323y2.f fVar = aVar.f1929a;
            com.bumptech.glide.load.data.d dVar = aVar.f1931c;
            aVar2.c(fVar, obj, dVar, dVar.d(), this.f464g);
        }
    }

    void i(E2.n.a aVar, Exception exc) {
        f.a aVar2 = this.f459b;
        d dVar = this.f464g;
        com.bumptech.glide.load.data.d dVar2 = aVar.f1931c;
        aVar2.a(dVar, exc, dVar2, dVar2.d());
    }
}
