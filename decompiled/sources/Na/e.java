package Na;

import X9.g;
import X9.h;
import java.util.Collections;
import java.util.function.Supplier;
import p012ab.A;
import p012ab.z;
import p081fa.k;
import p081fa.p;
import p081fa.r;
import p081fa.t;

/* JADX INFO: loaded from: classes2.dex */
public class e implements Na.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Ya.b f5195i = Ya.b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Supplier f5196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f5197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p012ab.d f5198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f5199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile p f5200e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile k f5201f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile p081fa.g f5202g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile g f5203h = null;

    private class b extends Na.b.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f5205c;

        @Override // Na.b.a
        protected void a(String str, g gVar) {
            e.this.h(this.f5204b);
            e.this.l(this.f5204b, str);
            e.this.q((e.f5195i.b() - this.f5205c) / 1.0E9d, str, gVar);
        }

        private b(int i10) {
            this.f5204b = i10;
            this.f5205c = e.f5195i.b();
            e.this.m(i10);
        }
    }

    public e(Supplier supplier, A a10, p012ab.d dVar, g gVar) {
        this.f5196a = supplier;
        this.f5198c = dVar;
        this.f5197b = a10;
        this.f5199d = gVar;
    }

    private g g() {
        g gVar = this.f5203h;
        if (gVar != null) {
            return gVar;
        }
        h hVarA = g.a();
        hVarA.b(z.f10408a, this.f5198c.c());
        hVarA.b(z.f10409b, this.f5198c.b());
        hVarA.c(this.f5199d);
        g gVarA = hVarA.a();
        this.f5203h = gVarA;
        return gVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(long j10) {
        n().a(-j10, g());
    }

    private p081fa.g i() {
        p081fa.g gVar = this.f5202g;
        if (gVar != null && !o(gVar)) {
            return gVar;
        }
        p081fa.g gVarA = p().d("otel.sdk.exporter.operation.duration").b("s").setDescription("The duration of exporting a batch of telemetry records").c(Collections.EMPTY_LIST).a();
        this.f5202g = gVarA;
        return gVarA;
    }

    private k j() {
        k kVar = this.f5201f;
        if (kVar != null && !o(kVar)) {
            return kVar;
        }
        String strC = this.f5197b.c();
        k kVarA = p().b(this.f5197b.b() + ".exported").b("{" + strC + "}").setDescription("The number of " + strC + "s for which the export has finished, either successful or failed").a();
        this.f5201f = kVarA;
        return kVarA;
    }

    private g k(String str, g gVar) {
        g gVarG = g();
        boolean z10 = (str == null || str.isEmpty()) ? false : true;
        if (!z10 && gVar.isEmpty()) {
            return gVarG;
        }
        h hVarC = gVarG.c();
        if (z10) {
            hVarC.b(z.f10410c, str);
        }
        return hVarC.c(gVar).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(long j10, String str) {
        j().a(j10, k(str, g.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(long j10) {
        n().a(j10, g());
    }

    private p n() {
        p pVar = this.f5200e;
        if (pVar != null && !o(pVar)) {
            return pVar;
        }
        String strC = this.f5197b.c();
        p pVarA = p().a(this.f5197b.b() + ".inflight").b("{" + strC + "}").setDescription("The number of " + strC + "s which were passed to the exporter, but that have not been exported yet (neither successful, nor failed)").a();
        this.f5200e = pVarA;
        return pVarA;
    }

    static boolean o(Object obj) {
        return obj.getClass().getSimpleName().startsWith("Noop");
    }

    private r p() {
        t tVarA = (t) this.f5196a.get();
        if (tVarA == null) {
            tVarA = t.a();
        }
        return tVarA.b("io.opentelemetry.exporters." + this.f5198c.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(double d10, String str, g gVar) {
        i().b(d10, k(str, gVar));
    }

    @Override // Na.b
    public Na.b.a a(int i10) {
        return new b(i10);
    }
}
