package p152l0;

import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: l0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2207n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2207n f31336e = new b(0).e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f31337f = N.I0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f31338g = N.I0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f31339h = N.I0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f31340i = N.I0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31344d;

    /* JADX INFO: renamed from: l0.n$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f31345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f31347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f31348d;

        public b(int i10) {
            this.f31345a = i10;
        }

        public C2207n e() {
            AbstractC2240a.a(this.f31346b <= this.f31347c);
            return new C2207n(this);
        }

        public b f(int i10) {
            this.f31347c = i10;
            return this;
        }

        public b g(int i10) {
            this.f31346b = i10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2207n)) {
            return false;
        }
        C2207n c2207n = (C2207n) obj;
        return this.f31341a == c2207n.f31341a && this.f31342b == c2207n.f31342b && this.f31343c == c2207n.f31343c && N.c(this.f31344d, c2207n.f31344d);
    }

    public int hashCode() {
        int i10 = (((((527 + this.f31341a) * 31) + this.f31342b) * 31) + this.f31343c) * 31;
        String str = this.f31344d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    private C2207n(b bVar) {
        this.f31341a = bVar.f31345a;
        this.f31342b = bVar.f31346b;
        this.f31343c = bVar.f31347c;
        this.f31344d = bVar.f31348d;
    }
}
