package Xa;

import Ya.e;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import p026bb.u;
import p067ea.f;
import p067ea.g;
import p081fa.s;
import p081fa.t;
import p095ga.o;
import p095ga.q;
import p096gb.J;
import p241rb.k;

/* JADX INFO: loaded from: classes2.dex */
public class a implements W9.c, Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f9536f = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f9537a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f9538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0197a f9540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p149ka.a f9541e;

    /* JADX INFO: renamed from: Xa.a$a, reason: collision with other inner class name */
    static class C0197a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f9542a;

        C0197a(u uVar) {
            this.f9542a = uVar;
        }

        public u c() {
            return this.f9542a;
        }

        @Override // p067ea.g
        public f d(String str) {
            return this.f9542a.d(str);
        }
    }

    static class b implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final J f9543a;

        b(J j10) {
            this.f9543a = j10;
        }

        public J c() {
            return this.f9543a;
        }

        @Override // p081fa.t
        public s d(String str) {
            return this.f9543a.d(str);
        }
    }

    static class c implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f9544a;

        c(k kVar) {
            this.f9544a = kVar;
        }

        @Override // p095ga.q
        public o b(String str) {
            return this.f9544a.b(str);
        }

        public k c() {
            return this.f9544a;
        }
    }

    protected a(k kVar, J j10, u uVar, p149ka.a aVar) {
        this.f9538b = new c(kVar);
        this.f9539c = new b(j10);
        this.f9540d = new C0197a(uVar);
        this.f9541e = aVar;
    }

    public static Xa.b d() {
        return new Xa.b();
    }

    @Override // W9.c
    public final t b() {
        return this.f9539c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        shutdown().h(10L, TimeUnit.SECONDS);
    }

    public final u i() {
        return this.f9540d.c();
    }

    public e shutdown() {
        if (!this.f9537a.compareAndSet(false, true)) {
            f9536f.info("Multiple shutdown calls");
            return e.l();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f9538b.c().shutdown());
        arrayList.add(this.f9539c.c().shutdown());
        arrayList.add(this.f9540d.c().shutdown());
        return e.i(arrayList);
    }

    public String toString() {
        return "OpenTelemetrySdk{tracerProvider=" + this.f9538b.c() + ", meterProvider=" + this.f9539c.c() + ", loggerProvider=" + this.f9540d.c() + ", propagators=" + this.f9541e + "}";
    }
}
