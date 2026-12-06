package p096gb;

import Ya.e;
import Ya.f;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import p012ab.n;
import p012ab.w;
import p081fa.s;
import p081fa.t;
import p189nb.a;
import p202ob.g;
import p215pb.l;

/* JADX INFO: loaded from: classes2.dex */
public final class J implements t, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f28716h = Logger.getLogger(J.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f28717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f28718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f28719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f28720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f28721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f28722f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w f28723g;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f28724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f28725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p189nb.a f28726c;

        b(n nVar, g gVar, p189nb.a aVar) {
            this.f28724a = nVar;
            this.f28725b = gVar;
            this.f28726c = aVar;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f28727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f28728b;

        private c(List list, g gVar) {
            this.f28727a = list;
            this.f28728b = gVar;
        }
    }

    J(final List list, IdentityHashMap identityHashMap, List list2, Ya.b bVar, p228qb.c cVar, p176mb.b bVar2, w wVar) {
        long jNow = bVar.now();
        this.f28717a = list;
        List list3 = (List) identityHashMap.entrySet().stream().map(new Function() { // from class: gb.G
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return J.i(list, (Map.Entry) obj);
            }
        }).collect(Collectors.toList());
        this.f28718b = list3;
        this.f28719c = list2;
        g gVarA = g.a(bVar, cVar, bVar2, jNow);
        this.f28720d = gVarA;
        n nVar = new n(new Function() { // from class: gb.H
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return J.j(this.f28715a, (f) obj);
            }
        });
        this.f28721e = nVar;
        this.f28723g = wVar;
        Iterator it = list3.iterator();
        if (it.hasNext()) {
            p189nb.a aVar = (p189nb.a) it.next();
            ArrayList arrayList = new ArrayList(list2);
            arrayList.add(new b(nVar, gVarA, aVar));
            aVar.b();
            new c(arrayList, gVarA);
            throw null;
        }
    }

    public static /* synthetic */ p189nb.a i(List list, Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        android.support.v4.media.session.b.a(entry.getKey());
        android.support.v4.media.session.b.a(entry.getValue());
        return p189nb.a.a(null, l.b(null, null, list));
    }

    public static /* synthetic */ E j(J j10, f fVar) {
        j10.getClass();
        return new E(j10.f28720d, fVar, j10.f28718b, j10.o(fVar));
    }

    public static K k() {
        return new K();
    }

    private p124ib.b o(f fVar) {
        p124ib.b bVar = (p124ib.b) this.f28723g.apply(fVar);
        return bVar == null ? p124ib.b.b() : bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        shutdown().h(10L, TimeUnit.SECONDS);
    }

    @Override // p081fa.t
    public s d(String str) {
        if (this.f28718b.isEmpty()) {
            return t.a().d(str);
        }
        if (str == null || str.isEmpty()) {
            f28716h.fine("Meter requested without instrumentation scope name.");
            str = "unknown";
        }
        return new F(this.f28721e, str);
    }

    public e shutdown() {
        if (!this.f28722f.compareAndSet(false, true)) {
            f28716h.info("Multiple close calls");
            return e.l();
        }
        if (this.f28718b.isEmpty()) {
            return e.l();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f28718b.iterator();
        if (!it.hasNext()) {
            return e.i(arrayList);
        }
        ((p189nb.a) it.next()).b();
        throw null;
    }

    public String toString() {
        return "SdkMeterProvider{clock=" + this.f28720d.b() + ", resource=" + this.f28720d.d() + ", metricReaders=" + this.f28718b.stream().map(new Function() { // from class: gb.I
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ((a) obj).b();
                return null;
            }
        }).collect(Collectors.toList()) + ", metricProducers=" + this.f28719c + ", views=" + this.f28717a + ", meterConfigurator=" + this.f28723g + "}";
    }
}
