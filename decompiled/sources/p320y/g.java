package p320y;

/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38394m;

    public g(m mVar) {
        super(mVar);
        if (mVar instanceof j) {
            this.f38377e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f38377e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p320y.f
    public void d(int i10) {
        if (this.f38382j) {
            return;
        }
        this.f38382j = true;
        this.f38379g = i10;
        for (d dVar : this.f38383k) {
            dVar.a(dVar);
        }
    }
}
