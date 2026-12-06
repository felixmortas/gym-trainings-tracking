package S0;

import java.util.Arrays;

/* JADX INFO: renamed from: S0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0875g implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f6710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f6711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f6712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f6713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f6714f;

    public C0875g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f6710b = iArr;
        this.f6711c = jArr;
        this.f6712d = jArr2;
        this.f6713e = jArr3;
        int length = iArr.length;
        this.f6709a = length;
        if (length > 0) {
            this.f6714f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f6714f = 0L;
        }
    }

    public int a(long j10) {
        return p191o0.N.h(this.f6713e, j10, true, true);
    }

    @Override // S0.J
    public J.a e(long j10) {
        int iA = a(j10);
        K k10 = new K(this.f6713e[iA], this.f6711c[iA]);
        if (k10.f6607a >= j10 || iA == this.f6709a - 1) {
            return new J.a(k10);
        }
        int i10 = iA + 1;
        return new J.a(k10, new K(this.f6713e[i10], this.f6711c[i10]));
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // S0.J
    public long l() {
        return this.f6714f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f6709a + ", sizes=" + Arrays.toString(this.f6710b) + ", offsets=" + Arrays.toString(this.f6711c) + ", timeUs=" + Arrays.toString(this.f6713e) + ", durationsUs=" + Arrays.toString(this.f6712d) + ")";
    }
}
