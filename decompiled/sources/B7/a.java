package B7;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a[] f744f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f746a;

    static {
        a aVar = L;
        a aVar2 = M;
        a aVar3 = Q;
        f744f = new a[]{aVar2, aVar, H, aVar3};
    }

    a(int i10) {
        this.f746a = i10;
    }

    public int a() {
        return this.f746a;
    }
}
