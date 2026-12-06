package p250s7;

import p263t7.a;

/* JADX INFO: loaded from: classes2.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f35677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f35678d;

    e(g gVar, int i10, int i11) {
        super(gVar);
        this.f35677c = (short) i10;
        this.f35678d = (short) i11;
    }

    @Override // p250s7.g
    void c(a aVar, byte[] bArr) {
        aVar.c(this.f35677c, this.f35678d);
    }

    public String toString() {
        short s10 = this.f35677c;
        short s11 = this.f35678d;
        return "<" + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.f35678d)).substring(1) + '>';
    }
}
