package A2;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f260a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f261b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class f266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p323y2.i f268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class f270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p323y2.f f273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f277r;

    g() {
    }

    void a() {
        this.f262c = null;
        this.f263d = null;
        this.f273n = null;
        this.f266g = null;
        this.f270k = null;
        this.f268i = null;
        this.f274o = null;
        this.f269j = null;
        this.f275p = null;
        this.f260a.clear();
        this.f271l = false;
        this.f261b.clear();
        this.f272m = false;
    }

    B2.b b() {
        return this.f262c.b();
    }

    List c() {
        if (!this.f272m) {
            this.f272m = true;
            this.f261b.clear();
            List listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                E2.n.a aVar = (E2.n.a) listG.get(i10);
                if (!this.f261b.contains(aVar.f1929a)) {
                    this.f261b.add(aVar.f1929a);
                }
                for (int i11 = 0; i11 < aVar.f1930b.size(); i11++) {
                    if (!this.f261b.contains(aVar.f1930b.get(i11))) {
                        this.f261b.add(aVar.f1930b.get(i11));
                    }
                }
            }
        }
        return this.f261b;
    }

    C2.a d() {
        return this.f267h.a();
    }

    j e() {
        return this.f275p;
    }

    int f() {
        return this.f265f;
    }

    List g() {
        if (!this.f271l) {
            this.f271l = true;
            this.f260a.clear();
            List listI = this.f262c.i().i(this.f263d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                E2.n.a aVarB = ((E2.n) listI.get(i10)).b(this.f263d, this.f264e, this.f265f, this.f268i);
                if (aVarB != null) {
                    this.f260a.add(aVarB);
                }
            }
        }
        return this.f260a;
    }

    t h(Class cls) {
        return this.f262c.i().h(cls, this.f266g, this.f270k);
    }

    Class i() {
        return this.f263d.getClass();
    }

    List j(File file) {
        return this.f262c.i().i(file);
    }

    p323y2.i k() {
        return this.f268i;
    }

    com.bumptech.glide.h l() {
        return this.f274o;
    }

    List m() {
        return this.f262c.i().j(this.f263d.getClass(), this.f266g, this.f270k);
    }

    p323y2.l n(v vVar) {
        return this.f262c.i().k(vVar);
    }

    com.bumptech.glide.load.data.e o(Object obj) {
        return this.f262c.i().l(obj);
    }

    p323y2.f p() {
        return this.f273n;
    }

    p323y2.d q(Object obj) {
        return this.f262c.i().m(obj);
    }

    Class r() {
        return this.f270k;
    }

    p323y2.m s(Class cls) {
        p323y2.m mVar = (p323y2.m) this.f269j.get(cls);
        if (mVar == null) {
            for (Map.Entry entry : this.f269j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (p323y2.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f269j.isEmpty() || !this.f276q) {
            return G2.n.a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f264e;
    }

    boolean u(Class cls) {
        return h(cls) != null;
    }

    void v(com.bumptech.glide.e eVar, Object obj, p323y2.f fVar, int i10, int i11, j jVar, Class cls, Class cls2, com.bumptech.glide.h hVar, p323y2.i iVar, Map map, boolean z10, boolean z11, h.e eVar2) {
        this.f262c = eVar;
        this.f263d = obj;
        this.f273n = fVar;
        this.f264e = i10;
        this.f265f = i11;
        this.f275p = jVar;
        this.f266g = cls;
        this.f267h = eVar2;
        this.f270k = cls2;
        this.f274o = hVar;
        this.f268i = iVar;
        this.f269j = map;
        this.f276q = z10;
        this.f277r = z11;
    }

    boolean w(v vVar) {
        return this.f262c.i().n(vVar);
    }

    boolean x() {
        return this.f277r;
    }

    boolean y(p323y2.f fVar) {
        List listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((E2.n.a) listG.get(i10)).f1929a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}
