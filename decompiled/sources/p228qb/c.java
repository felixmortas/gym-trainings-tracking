package p228qb;

import X9.e;
import X9.g;
import X9.h;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.logging.Logger;
import p053da.n;
import p053da.o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f34777a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f34778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f34779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f34780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f34781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f34782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f34783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f34784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f34785i;

    static {
        e eVarB = e.b("service.name");
        f34778b = eVarB;
        e eVarB2 = e.b("telemetry.sdk.language");
        f34779c = eVarB2;
        e eVarB3 = e.b("telemetry.sdk.name");
        f34780d = eVarB3;
        e eVarB4 = e.b("telemetry.sdk.version");
        f34781e = eVarB4;
        f34782f = d(g.b());
        c cVarD = d(g.g(eVarB, "unknown_service:java"));
        f34784h = cVarD;
        c cVarD2 = d(g.a().b(eVarB3, "opentelemetry").b(eVarB2, "java").b(eVarB4, "1.55.0").a());
        f34783g = cVarD2;
        f34785i = cVarD.k(cVarD2);
    }

    c() {
    }

    public static /* synthetic */ void a(e eVar, Object obj) {
        o.a(j(eVar), "Attribute key should be a ASCII string with a length greater than 0 and not exceed 255 characters.");
        Objects.requireNonNull(obj, "Attribute value should be a ASCII string with a length not exceed 255 characters.");
    }

    public static d b() {
        return new d();
    }

    private static void c(g gVar) {
        gVar.forEach(new BiConsumer() { // from class: qb.b
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                c.a((e) obj, obj2);
            }
        });
    }

    public static c d(g gVar) {
        return e(gVar, null);
    }

    public static c e(g gVar, String str) {
        Objects.requireNonNull(gVar, "attributes");
        c(gVar);
        return new a(str, gVar);
    }

    public static c g() {
        return f34785i;
    }

    private static boolean i(String str) {
        return str.length() <= 255 && n.b(str);
    }

    private static boolean j(e eVar) {
        return !eVar.getKey().isEmpty() && i(eVar.getKey());
    }

    public abstract g f();

    public abstract String h();

    public c k(c cVar) {
        if (cVar == null || cVar == f34782f) {
            return this;
        }
        h hVarA = g.a();
        hVarA.c(f());
        hVarA.c(cVar.f());
        if (cVar.h() == null) {
            return e(hVarA.a(), h());
        }
        if (h() == null) {
            return e(hVarA.a(), cVar.h());
        }
        if (cVar.h().equals(h())) {
            return e(hVarA.a(), h());
        }
        f34777a.info("Attempting to merge Resources with different schemaUrls. The resulting Resource will have no schemaUrl assigned. Schema 1: " + h() + " Schema 2: " + cVar.h());
        return e(hVarA.a(), null);
    }

    public d l() {
        d dVarE = b().e(this);
        if (h() != null) {
            dVarE.f(h());
        }
        return dVarE;
    }
}
