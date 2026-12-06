package p020b5;

import p034c5.a;

/* JADX INFO: loaded from: classes2.dex */
class j extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f16908h = e.a("IHDR");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f16909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f16910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f16911g = new byte[5];

    j() {
    }

    @Override // p020b5.e
    void b(a aVar) {
        this.f16909e = aVar.c();
        this.f16910f = aVar.c();
        byte[] bArr = this.f16911g;
        aVar.read(bArr, 0, bArr.length);
    }
}
