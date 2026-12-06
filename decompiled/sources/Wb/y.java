package Wb;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends Xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9249a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ab.d f9250b;

    @Override // Xb.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(w wVar) {
        if (this.f9249a >= 0) {
            return false;
        }
        this.f9249a = wVar.Z();
        return true;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Ab.d[] b(w wVar) {
        long j10 = this.f9249a;
        this.f9249a = -1L;
        this.f9250b = null;
        return wVar.Y(j10);
    }
}
