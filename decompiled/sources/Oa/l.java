package Oa;

import Ma.AbstractC0816d;

/* JADX INFO: loaded from: classes2.dex */
final class l extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5549b;

    private l(boolean z10) {
        super(e(z10));
        this.f5549b = z10;
    }

    private static int e(boolean z10) {
        return Ua.a.f8514b.e() + AbstractC0816d.b(z10);
    }

    static Ma.o f(boolean z10) {
        return new l(z10);
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.O0(Ua.a.f8514b, this.f5549b);
    }
}
