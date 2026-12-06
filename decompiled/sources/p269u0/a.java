package p269u0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36074a;

    public final void f(int i10) {
        this.f36074a = i10 | this.f36074a;
    }

    public void g() {
        this.f36074a = 0;
    }

    protected final boolean h(int i10) {
        return (this.f36074a & i10) == i10;
    }

    public final boolean i() {
        return h(268435456);
    }

    public final boolean k() {
        return h(4);
    }

    public final boolean l() {
        return h(134217728);
    }

    public final boolean m() {
        return h(1);
    }

    public final boolean n() {
        return h(536870912);
    }

    public final void p(int i10) {
        this.f36074a = i10;
    }
}
