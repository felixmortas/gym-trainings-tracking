package p096gb;

import Ya.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import p081fa.h;
import p081fa.l;
import p081fa.q;
import p081fa.r;
import p081fa.t;
import p123ia.c;
import p189nb.a;
import p202ob.e;
import p202ob.g;
import p202ob.j;
import p202ob.k;
import p202ob.m;

/* JADX INFO: loaded from: classes2.dex */
final class E implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f28698h = Logger.getLogger(E.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f28699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f28700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final r f28701k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28702a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f28703b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f28704c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f28705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f28706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f28707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28708g;

    private static class b implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f28709a;

        @Override // p202ob.m
        public void c(double d10, X9.g gVar, c cVar) {
            Iterator it = this.f28709a.iterator();
            while (it.hasNext()) {
                ((m) it.next()).c(d10, gVar, cVar);
            }
        }

        @Override // p202ob.m
        public void d(long j10, X9.g gVar, c cVar) {
            Iterator it = this.f28709a.iterator();
            while (it.hasNext()) {
                ((m) it.next()).d(j10, gVar, cVar);
            }
        }

        private b(List list) {
            this.f28709a = list;
        }
    }

    static {
        boolean z10;
        try {
            int i10 = p025ba.b.f16982c;
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f28699i = z10;
        f28700j = Pattern.compile("([A-Za-z]){1}([A-Za-z0-9\\_\\-\\./]){0,254}");
        f28701k = t.a().b("noop");
    }

    E(g gVar, f fVar, List list, p124ib.b bVar) {
        this.f28706e = fVar;
        this.f28705d = gVar;
        this.f28707f = (Map) list.stream().collect(Collectors.toMap(Function.identity(), new Function() { // from class: gb.D
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return E.e((a) obj);
            }
        }));
        this.f28708g = bVar.c();
    }

    public static /* synthetic */ j e(p189nb.a aVar) {
        return new j();
    }

    static boolean f(String str) {
        if (str != null && f28700j.matcher(str).matches()) {
            return true;
        }
        Logger logger = f28698h;
        Level level = Level.WARNING;
        if (!logger.isLoggable(level)) {
            return false;
        }
        logger.log(level, "Instrument name \"" + str + "\" is invalid, returning noop instrument. Instrument names must consist of 255 or fewer characters including alphanumeric, _, ., -, /, and start with a letter.", (Throwable) new AssertionError());
        return false;
    }

    @Override // p081fa.r
    public q a(String str) {
        if (f(str)) {
            return f28699i ? AbstractC2031n.d(this, str) : new C.a(this, str);
        }
        return f28701k.a("noop");
    }

    @Override // p081fa.r
    public l b(String str) {
        if (f(str)) {
            return f28699i ? AbstractC2031n.c(this, str) : new z.a(this, str);
        }
        return f28701k.b("noop");
    }

    @Override // p081fa.r
    public p081fa.f c(String str) {
        if (f(str)) {
            return f28699i ? AbstractC2031n.a(this, str) : new v(this, str);
        }
        return f28701k.c("noop");
    }

    @Override // p081fa.r
    public h d(String str) {
        if (f(str)) {
            return f28699i ? AbstractC2031n.b(this, str) : new x.a(this, str);
        }
        return f28701k.d("noop");
    }

    f g() {
        return this.f28706e;
    }

    void h(e eVar) {
        synchronized (this.f28703b) {
            this.f28704c.add(eVar);
        }
    }

    k i(p163lb.e eVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f28707f.entrySet()) {
            p189nb.a aVar = (p189nb.a) entry.getKey();
            j jVar = (j) entry.getValue();
            for (p215pb.j jVar2 : aVar.c().c(eVar, g())) {
                if (InterfaceC2019b.a() != jVar2.d().c()) {
                    arrayList.add((p202ob.a) jVar.b(p202ob.a.c(aVar, jVar2, eVar, this.f28708g)));
                }
            }
        }
        return k.b(this.f28706e, eVar, arrayList);
    }

    m j(p163lb.e eVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f28707f.entrySet()) {
            p189nb.a aVar = (p189nb.a) entry.getKey();
            j jVar = (j) entry.getValue();
            for (p215pb.j jVar2 : aVar.c().c(eVar, g())) {
                if (InterfaceC2019b.a() != jVar2.d().c()) {
                    arrayList.add((p202ob.l) jVar.b(p202ob.l.a(aVar, jVar2, eVar, this.f28705d.c(), this.f28708g)));
                }
            }
        }
        return arrayList.size() == 1 ? (m) arrayList.get(0) : new b(arrayList);
    }

    void k(e eVar) {
        synchronized (this.f28703b) {
            this.f28704c.remove(eVar);
        }
    }

    public String toString() {
        return "SdkMeter{instrumentationScopeInfo=" + this.f28706e + "}";
    }
}
