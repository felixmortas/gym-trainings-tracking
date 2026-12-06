package L0;

import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4337l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f4338m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f4339n;

    public a(p230r0.g gVar, p230r0.k kVar, C2212t c2212t, int i10, Object obj, long j10, long j11, long j12, long j13, long j14) {
        super(gVar, kVar, c2212t, i10, obj, j10, j11, j14);
        this.f4336k = j12;
        this.f4337l = j13;
    }

    public final int h(int i10) {
        return ((int[]) AbstractC2240a.i(this.f4339n))[i10];
    }

    protected final c i() {
        return (c) AbstractC2240a.i(this.f4338m);
    }

    public void j(c cVar) {
        this.f4338m = cVar;
        this.f4339n = cVar.a();
    }
}
