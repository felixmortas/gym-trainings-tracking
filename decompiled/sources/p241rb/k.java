package p241rb;

import Ya.b;
import Ya.f;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.n;
import p012ab.w;
import p095ga.o;
import p095ga.p;
import p095ga.q;
import p228qb.c;
import p267tb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements q, Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f35349d = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f35350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f35351b = new n(new Function() { // from class: rb.j
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            k kVar = this.f35348a;
            f fVar = (f) obj;
            return h.a(kVar.f35350a, fVar, kVar.j(fVar));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w f35352c;

    k(b bVar, c cVar, c cVar2, Supplier supplier, e eVar, List list, w wVar, p012ab.q qVar) {
        this.f35350a = new q(bVar, cVar, cVar2, supplier, eVar, list, qVar);
        this.f35352c = wVar;
    }

    public static m i() {
        return new m();
    }

    private p254sb.c j(f fVar) {
        p254sb.c cVar = (p254sb.c) this.f35352c.apply(fVar);
        return cVar == null ? p254sb.c.b() : cVar;
    }

    @Override // p095ga.q
    public o b(String str) {
        return k(str).a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        shutdown().h(10L, TimeUnit.SECONDS);
    }

    public p k(String str) {
        if (str == null || str.isEmpty()) {
            f35349d.fine("Tracer requested without instrumentation scope name.");
            str = "";
        }
        return new i(this.f35351b, str);
    }

    public Ya.e shutdown() {
        if (!this.f35350a.g()) {
            return this.f35350a.h();
        }
        f35349d.log(Level.INFO, "Calling shutdown() multiple times.");
        return Ya.e.l();
    }

    public String toString() {
        return "SdkTracerProvider{clock=" + this.f35350a.b() + ", idGenerator=" + this.f35350a.c() + ", resource=" + this.f35350a.d() + ", spanLimitsSupplier=" + this.f35350a.f() + ", sampler=" + this.f35350a.e() + ", spanProcessor=" + this.f35350a.a() + ", tracerConfigurator=" + this.f35352c + '}';
    }
}
