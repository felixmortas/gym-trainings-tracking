package Yb;

import Tb.S0;

/* JADX INFO: loaded from: classes3.dex */
final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.g f9907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f9908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S0[] f9909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9910d;

    public N(Ab.g gVar, int i10) {
        this.f9907a = gVar;
        this.f9908b = new Object[i10];
        this.f9909c = new S0[i10];
    }

    public final void a(S0 s10, Object obj) {
        Object[] objArr = this.f9908b;
        int i10 = this.f9910d;
        objArr[i10] = obj;
        S0[] s0Arr = this.f9909c;
        this.f9910d = i10 + 1;
        kotlin.jvm.internal.q.e(s10, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        s0Arr[i10] = s10;
    }

    public final void b(Ab.g gVar) {
        int length = this.f9909c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            S0 s10 = this.f9909c[length];
            kotlin.jvm.internal.q.d(s10);
            s10.j0(gVar, this.f9908b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
