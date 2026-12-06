package kc;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
class M extends AbstractC2156c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.v f30886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f30887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p097gc.e f30888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f30890j;

    public /* synthetic */ M(jc.b bVar, jc.v vVar, String str, p097gc.e eVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, vVar, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : eVar);
    }

    private final boolean u0(p097gc.e eVar, int i10) {
        boolean z10 = (d().f().i() || eVar.j(i10) || !eVar.h(i10).b()) ? false : true;
        this.f30890j = z10;
        return z10;
    }

    private final boolean v0(p097gc.e eVar, int i10, String str) {
        jc.b bVarD = d();
        if (!eVar.j(i10)) {
            return false;
        }
        p097gc.e eVarH = eVar.h(i10);
        if (!eVarH.b() && (e0(str) instanceof jc.t)) {
            return true;
        }
        if (!kotlin.jvm.internal.q.b(eVarH.d(), gc.i.b.f28835a) || (eVarH.b() && (e0(str) instanceof jc.t))) {
            return false;
        }
        jc.i iVarE0 = e0(str);
        jc.y yVar = iVarE0 instanceof jc.y ? (jc.y) iVarE0 : null;
        String strF = yVar != null ? jc.j.f(yVar) : null;
        return strF != null && G.h(eVarH, bVarD, strF) == -3;
    }

    @Override // kc.AbstractC2156c, p111hc.e
    public boolean B() {
        return !this.f30890j && super.B();
    }

    @Override // ic.S
    protected String a0(p097gc.e descriptor, int i10) {
        Object next;
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        G.l(descriptor, d());
        String strF = descriptor.f(i10);
        if (!this.f30948e.n() || s0().keySet().contains(strF)) {
            return strF;
        }
        Map mapE = G.e(d(), descriptor);
        Iterator<T> it = s0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) mapE.get((String) next);
            if (num != null && num.intValue() == i10) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strF;
    }

    @Override // kc.AbstractC2156c, p111hc.e
    public p111hc.c b(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        if (descriptor != this.f30888h) {
            return super.b(descriptor);
        }
        jc.b bVarD = d();
        jc.i iVarF0 = f0();
        p097gc.e eVar = this.f30888h;
        if (iVarF0 instanceof jc.v) {
            return new M(bVarD, (jc.v) iVarF0, this.f30887g, eVar);
        }
        throw F.e(-1, "Expected " + kotlin.jvm.internal.K.b(jc.v.class) + " as the serialized body of " + eVar.i() + ", but had " + kotlin.jvm.internal.K.b(iVarF0.getClass()));
    }

    @Override // kc.AbstractC2156c, p111hc.c
    public void c(p097gc.e descriptor) {
        Set setL;
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        if (this.f30948e.j() || (descriptor.d() instanceof p097gc.c)) {
            return;
        }
        G.l(descriptor, d());
        if (this.f30948e.n()) {
            Set setA = ic.I.a(descriptor);
            Map map = (Map) jc.A.a(d()).a(descriptor, G.f());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = p306wb.U.e();
            }
            setL = p306wb.U.l(setA, setKeySet);
        } else {
            setL = ic.I.a(descriptor);
        }
        for (String str : s0().keySet()) {
            if (!setL.contains(str) && !kotlin.jvm.internal.q.b(str, this.f30887g)) {
                throw F.g(str, s0().toString());
            }
        }
    }

    @Override // kc.AbstractC2156c
    protected jc.i e0(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        return (jc.i) p306wb.L.i(s0(), tag);
    }

    @Override // p111hc.c
    public int q(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        while (this.f30889i < descriptor.e()) {
            int i10 = this.f30889i;
            this.f30889i = i10 + 1;
            String strV = V(descriptor, i10);
            int i11 = this.f30889i - 1;
            this.f30890j = false;
            if (s0().containsKey(strV) || u0(descriptor, i11)) {
                if (!this.f30948e.f() || !v0(descriptor, i11, strV)) {
                    return i11;
                }
            }
        }
        return -1;
    }

    @Override // kc.AbstractC2156c
    /* JADX INFO: renamed from: w0 */
    public jc.v s0() {
        return this.f30886f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(jc.b json, jc.v value, String str, p097gc.e eVar) {
        super(json, value, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(value, "value");
        this.f30886f = value;
        this.f30887g = str;
        this.f30888h = eVar;
    }
}
