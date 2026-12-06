package U0;

import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7806d;

    private c(int i10, int i11, int i12, int i13) {
        this.f7803a = i10;
        this.f7804b = i11;
        this.f7805c = i12;
        this.f7806d = i13;
    }

    public static c b(B b10) {
        int iU = b10.u();
        b10.V(8);
        int iU2 = b10.u();
        int iU3 = b10.u();
        b10.V(4);
        int iU4 = b10.u();
        b10.V(12);
        return new c(iU, iU2, iU3, iU4);
    }

    public boolean a() {
        return (this.f7804b & 16) == 16;
    }

    @Override // U0.a
    public int getType() {
        return 1751742049;
    }
}
