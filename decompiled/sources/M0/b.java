package M0;

import p205p1.j;
import p205p1.k;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
final class b extends j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s f4653p;

    public b(String str, s sVar) {
        super(str);
        this.f4653p = sVar;
    }

    @Override // p205p1.j
    protected k B(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f4653p.reset();
        }
        return this.f4653p.b(bArr, 0, i10);
    }
}
