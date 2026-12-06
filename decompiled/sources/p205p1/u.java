package p205p1;

import S0.J;
import S0.O;
import S0.r;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class u implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f33616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a f33617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f33618c = new SparseArray();

    public u(r rVar, s.a aVar) {
        this.f33616a = rVar;
        this.f33617b = aVar;
    }

    public void a() {
        for (int i10 = 0; i10 < this.f33618c.size(); i10++) {
            ((w) this.f33618c.valueAt(i10)).j();
        }
    }

    @Override // S0.r
    public O b(int i10, int i11) {
        if (i11 != 3) {
            return this.f33616a.b(i10, i11);
        }
        w wVar = (w) this.f33618c.get(i10);
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(this.f33616a.b(i10, i11), this.f33617b);
        this.f33618c.put(i10, wVar2);
        return wVar2;
    }

    @Override // S0.r
    public void j(J j10) {
        this.f33616a.j(j10);
    }

    @Override // S0.r
    public void r() {
        this.f33616a.r();
    }
}
