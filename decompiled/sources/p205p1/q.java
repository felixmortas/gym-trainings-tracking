package p205p1;

import java.util.List;
import p191o0.AbstractC2240a;
import p269u0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class q extends g implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f33606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f33607f;

    @Override // p205p1.k
    public int a(long j10) {
        return ((k) AbstractC2240a.e(this.f33606e)).a(j10 - this.f33607f);
    }

    @Override // p205p1.k
    public List b(long j10) {
        return ((k) AbstractC2240a.e(this.f33606e)).b(j10 - this.f33607f);
    }

    @Override // p205p1.k
    public long c(int i10) {
        return ((k) AbstractC2240a.e(this.f33606e)).c(i10) + this.f33607f;
    }

    @Override // p205p1.k
    public int e() {
        return ((k) AbstractC2240a.e(this.f33606e)).e();
    }

    @Override // p269u0.g, p269u0.a
    public void g() {
        super.g();
        this.f33606e = null;
    }

    public void r(long j10, k kVar, long j11) {
        this.f36097b = j10;
        this.f33606e = kVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f33607f = j10;
    }
}
