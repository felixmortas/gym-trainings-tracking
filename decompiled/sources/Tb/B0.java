package Tb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class B0 extends C implements InterfaceC0917a0, InterfaceC0947p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0 f7660d;

    @Override // Tb.InterfaceC0947p0
    public boolean b() {
        return true;
    }

    @Override // Tb.InterfaceC0947p0
    public H0 c() {
        return null;
    }

    @Override // Tb.InterfaceC0917a0
    public void dispose() {
        v().u0(this);
    }

    @Override // Yb.q
    public String toString() {
        return N.a(this) + '@' + N.b(this) + "[job@" + N.b(v()) + ']';
    }

    public final C0 v() {
        C0 c10 = this.f7660d;
        if (c10 != null) {
            return c10;
        }
        kotlin.jvm.internal.q.v("job");
        return null;
    }

    public final void w(C0 c10) {
        this.f7660d = c10;
    }
}
