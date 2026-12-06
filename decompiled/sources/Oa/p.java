package Oa;

import Ma.AbstractC0816d;

/* JADX INFO: loaded from: classes2.dex */
final class p extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f5553b;

    private p(double d10) {
        super(e(d10));
        this.f5553b = d10;
    }

    private static int e(double d10) {
        return Ua.a.f8516d.e() + AbstractC0816d.d(d10);
    }

    static Ma.o f(double d10) {
        return new p(d10);
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.W0(Ua.a.f8516d, this.f5553b);
    }
}
