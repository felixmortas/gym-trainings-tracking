package Tb;

/* JADX INFO: loaded from: classes3.dex */
final class Z0 extends Yb.B implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7720e;

    public Z0(long j10, Ab.d dVar) {
        super(dVar.getContext(), dVar);
        this.f7720e = j10;
    }

    @Override // Tb.AbstractC0916a, Tb.C0
    public String l0() {
        return super.l0() + "(timeMillis=" + this.f7720e + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        x(a1.a(this.f7720e, U.b(getContext()), this));
    }
}
