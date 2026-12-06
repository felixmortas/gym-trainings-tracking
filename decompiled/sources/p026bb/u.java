package p026bb;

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
import p012ab.q;
import p012ab.w;
import p067ea.e;
import p067ea.g;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements g, Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f17044e = Logger.getLogger(u.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f17045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f17046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w f17048d;

    u(c cVar, Supplier supplier, List list, b bVar, w wVar, q qVar) {
        k kVarM = k.m(list);
        this.f17045a = new l(cVar, supplier, kVarM, bVar, qVar);
        this.f17046b = new n(new Function() { // from class: bb.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                u uVar = this.f17043a;
                f fVar = (f) obj;
                return r.b(uVar.f17045a, fVar, uVar.k(fVar));
            }
        });
        this.f17048d = wVar;
        this.f17047c = kVarM instanceof n;
    }

    public static w j() {
        return new w();
    }

    private p082fb.b k(f fVar) {
        p082fb.b bVar = (p082fb.b) this.f17048d.apply(fVar);
        return bVar == null ? p082fb.b.b() : bVar;
    }

    private static String o(String str) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        f17044e.fine("Logger requested without instrumentation scope name.");
        return "unknown";
    }

    @Override // p067ea.g
    public e b(String str) {
        return (e) this.f17046b.j(o(str), null, null, X9.g.b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        shutdown().h(10L, TimeUnit.SECONDS);
    }

    @Override // p067ea.g
    public p067ea.f d(String str) {
        return this.f17047c ? g.a().d(str) : new s(this.f17046b, o(str));
    }

    public Ya.e h() {
        return this.f17045a.c().h();
    }

    public Ya.e shutdown() {
        if (!this.f17045a.e()) {
            return this.f17045a.f();
        }
        f17044e.log(Level.INFO, "Calling shutdown() multiple times.");
        return Ya.e.l();
    }

    public String toString() {
        return "SdkLoggerProvider{clock=" + this.f17045a.a() + ", resource=" + this.f17045a.d() + ", logLimits=" + this.f17045a.b() + ", logRecordProcessor=" + this.f17045a.c() + ", loggerConfigurator=" + this.f17048d + '}';
    }
}
