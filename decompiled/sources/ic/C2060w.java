package ic;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: ic.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2060w extends C2038b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p097gc.i f29776m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f29777n;

    /* JADX INFO: renamed from: ic.w$a */
    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2060w f29780c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, String str, C2060w c2060w) {
            super(0);
            this.f29778a = i10;
            this.f29779b = str;
            this.f29780c = c2060w;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p097gc.e[] invoke() {
            int i10 = this.f29778a;
            p097gc.e[] eVarArr = new p097gc.e[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                eVarArr[i11] = p097gc.h.d(this.f29779b + com.amazon.a.a.o.c.a.b.f17916a + this.f29780c.f(i11), gc.j.d.f28839a, new p097gc.e[0], null, 8, null);
            }
            return eVarArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2060w(String name, int i10) {
        super(name, null, i10, 2, null);
        kotlin.jvm.internal.q.g(name, "name");
        this.f29776m = gc.i.b.f28835a;
        this.f29777n = p293vb.k.a(new a(i10, name, this));
    }

    private final p097gc.e[] t() {
        return (p097gc.e[]) this.f29777n.getValue();
    }

    @Override // ic.C2038b0, p097gc.e
    public p097gc.i d() {
        return this.f29776m;
    }

    @Override // ic.C2038b0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof p097gc.e)) {
            return false;
        }
        p097gc.e eVar = (p097gc.e) obj;
        return eVar.d() == gc.i.b.f28835a && kotlin.jvm.internal.q.b(i(), eVar.i()) && kotlin.jvm.internal.q.b(Z.a(this), Z.a(eVar));
    }

    @Override // ic.C2038b0, p097gc.e
    public p097gc.e h(int i10) {
        return t()[i10];
    }

    @Override // ic.C2038b0
    public int hashCode() {
        int iHashCode = i().hashCode();
        int iHashCode2 = 1;
        for (String str : p097gc.g.b(this)) {
            int i10 = iHashCode2 * 31;
            iHashCode2 = i10 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // ic.C2038b0
    public String toString() {
        return AbstractC2399p.k0(p097gc.g.b(this), ", ", i() + '(', ")", 0, null, null, 56, null);
    }
}
