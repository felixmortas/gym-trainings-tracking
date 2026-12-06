package p322y1;

import S0.AbstractC0874f;
import S0.O;
import S0.r;
import java.util.List;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f38466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f38467b;

    public F(List list) {
        this.f38466a = list;
        this.f38467b = new O[list.size()];
    }

    public void a(long j10, B b10) {
        AbstractC0874f.a(j10, b10, this.f38467b);
    }

    public void b(r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f38467b.length; i10++) {
            dVar.a();
            O oB = rVar.b(dVar.c(), 3);
            C2212t c2212t = (C2212t) this.f38466a.get(i10);
            String str = c2212t.f31420n;
            AbstractC2240a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strB = c2212t.f31407a;
            if (strB == null) {
                strB = dVar.b();
            }
            oB.d(new C2212t.b().a0(strB).o0(str).q0(c2212t.f31411e).e0(c2212t.f31410d).L(c2212t.f31401G).b0(c2212t.f31423q).K());
            this.f38467b[i10] = oB;
        }
    }
}
