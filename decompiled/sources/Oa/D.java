package Oa;

import Ma.AbstractC0816d;

/* JADX INFO: loaded from: classes2.dex */
final class D extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5535b;

    private D(byte[] bArr) {
        super(e(bArr));
        this.f5535b = bArr;
    }

    private static int e(byte[] bArr) {
        if (bArr.length == 0) {
            return 0;
        }
        return Ua.a.f8513a.e() + AbstractC0816d.c(bArr);
    }

    static Ma.o f(String str) {
        return new D(Ma.n.q(str));
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        byte[] bArr = this.f5535b;
        if (bArr.length == 0) {
            return;
        }
        wVar.A1(Ua.a.f8513a, bArr);
    }
}
