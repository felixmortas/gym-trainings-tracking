package V2;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private N f8610b = N.SUCCESS;

    public final int a() {
        return this.f8609a;
    }

    public final N b() {
        return this.f8610b;
    }

    public final void c(int i10) {
        this.f8609a = i10;
    }

    public final void d(N n10) {
        kotlin.jvm.internal.q.g(n10, "<set-?>");
        this.f8610b = n10;
    }
}
