package p166m1;

import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f32167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f32168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2212t f32169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f32171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f32172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t[] f32174k;

    public s(int i10, int i11, long j10, long j11, long j12, C2212t c2212t, int i12, t[] tVarArr, int i13, long[] jArr, long[] jArr2) {
        this.f32164a = i10;
        this.f32165b = i11;
        this.f32166c = j10;
        this.f32167d = j11;
        this.f32168e = j12;
        this.f32169f = c2212t;
        this.f32170g = i12;
        this.f32174k = tVarArr;
        this.f32173j = i13;
        this.f32171h = jArr;
        this.f32172i = jArr2;
    }

    public t a(int i10) {
        t[] tVarArr = this.f32174k;
        if (tVarArr == null) {
            return null;
        }
        return tVarArr[i10];
    }
}
