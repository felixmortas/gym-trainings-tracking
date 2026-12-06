package p215pb;

import p096gb.InterfaceC2019b;
import p096gb.s;
import p137jb.b;
import p163lb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements InterfaceC2019b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final InterfaceC2019b f34574a = new h();

    private h() {
    }

    public static InterfaceC2019b h() {
        return f34574a;
    }

    @Override // p137jb.b
    public boolean b(e eVar) {
        s sVarF = eVar.f();
        return sVarF == s.OBSERVABLE_GAUGE || sVarF == s.GAUGE;
    }

    public String toString() {
        return "LastValueAggregation";
    }
}
