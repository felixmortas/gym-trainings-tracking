package Oa;

import Ma.AbstractC0816d;

/* JADX INFO: loaded from: classes2.dex */
final class w extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5578b;

    private w(long j10) {
        super(e(j10));
        this.f5578b = j10;
    }

    private static int e(long j10) {
        return Ua.a.f8515c.e() + AbstractC0816d.i(j10);
    }

    static Ma.o f(long j10) {
        return new w(j10);
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.s1(Ua.a.f8515c, this.f5578b);
    }
}
