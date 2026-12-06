package p166m1;

import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f32198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f32200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f32201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f32203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f32204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f32205h;

    public v(s sVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        AbstractC2240a.a(iArr.length == jArr2.length);
        AbstractC2240a.a(jArr.length == jArr2.length);
        AbstractC2240a.a(iArr2.length == jArr2.length);
        this.f32198a = sVar;
        this.f32200c = jArr;
        this.f32201d = iArr;
        this.f32202e = i10;
        this.f32203f = jArr2;
        this.f32204g = iArr2;
        this.f32205h = j10;
        this.f32199b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j10) {
        for (int iH = N.h(this.f32203f, j10, true, false); iH >= 0; iH--) {
            if ((this.f32204g[iH] & 1) != 0) {
                return iH;
            }
        }
        return -1;
    }

    public int b(long j10) {
        for (int iD = N.d(this.f32203f, j10, true, false); iD < this.f32203f.length; iD++) {
            if ((this.f32204g[iD] & 1) != 0) {
                return iD;
            }
        }
        return -1;
    }
}
