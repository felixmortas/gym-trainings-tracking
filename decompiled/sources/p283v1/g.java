package p283v1;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f36393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36395e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f36401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f36402l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f36405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f36406p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f36408r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36396f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36397g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f36398h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f36399i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f36400j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f36403m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f36404n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f36407q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f36409s = Float.MAX_VALUE;

    private g r(g gVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f36393c && gVar.f36393c) {
                w(gVar.f36392b);
            }
            if (this.f36398h == -1) {
                this.f36398h = gVar.f36398h;
            }
            if (this.f36399i == -1) {
                this.f36399i = gVar.f36399i;
            }
            if (this.f36391a == null && (str = gVar.f36391a) != null) {
                this.f36391a = str;
            }
            if (this.f36396f == -1) {
                this.f36396f = gVar.f36396f;
            }
            if (this.f36397g == -1) {
                this.f36397g = gVar.f36397g;
            }
            if (this.f36404n == -1) {
                this.f36404n = gVar.f36404n;
            }
            if (this.f36405o == null && (alignment2 = gVar.f36405o) != null) {
                this.f36405o = alignment2;
            }
            if (this.f36406p == null && (alignment = gVar.f36406p) != null) {
                this.f36406p = alignment;
            }
            if (this.f36407q == -1) {
                this.f36407q = gVar.f36407q;
            }
            if (this.f36400j == -1) {
                this.f36400j = gVar.f36400j;
                this.f36401k = gVar.f36401k;
            }
            if (this.f36408r == null) {
                this.f36408r = gVar.f36408r;
            }
            if (this.f36409s == Float.MAX_VALUE) {
                this.f36409s = gVar.f36409s;
            }
            if (z10 && !this.f36395e && gVar.f36395e) {
                u(gVar.f36394d);
            }
            if (z10 && this.f36403m == -1 && (i10 = gVar.f36403m) != -1) {
                this.f36403m = i10;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f36402l = str;
        return this;
    }

    public g B(boolean z10) {
        this.f36399i = z10 ? 1 : 0;
        return this;
    }

    public g C(boolean z10) {
        this.f36396f = z10 ? 1 : 0;
        return this;
    }

    public g D(Layout.Alignment alignment) {
        this.f36406p = alignment;
        return this;
    }

    public g E(int i10) {
        this.f36404n = i10;
        return this;
    }

    public g F(int i10) {
        this.f36403m = i10;
        return this;
    }

    public g G(float f10) {
        this.f36409s = f10;
        return this;
    }

    public g H(Layout.Alignment alignment) {
        this.f36405o = alignment;
        return this;
    }

    public g I(boolean z10) {
        this.f36407q = z10 ? 1 : 0;
        return this;
    }

    public g J(b bVar) {
        this.f36408r = bVar;
        return this;
    }

    public g K(boolean z10) {
        this.f36397g = z10 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return r(gVar, true);
    }

    public int b() {
        if (this.f36395e) {
            return this.f36394d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f36393c) {
            return this.f36392b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.f36391a;
    }

    public float e() {
        return this.f36401k;
    }

    public int f() {
        return this.f36400j;
    }

    public String g() {
        return this.f36402l;
    }

    public Layout.Alignment h() {
        return this.f36406p;
    }

    public int i() {
        return this.f36404n;
    }

    public int j() {
        return this.f36403m;
    }

    public float k() {
        return this.f36409s;
    }

    public int l() {
        int i10 = this.f36398h;
        if (i10 == -1 && this.f36399i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f36399i == 1 ? 2 : 0);
    }

    public Layout.Alignment m() {
        return this.f36405o;
    }

    public boolean n() {
        return this.f36407q == 1;
    }

    public b o() {
        return this.f36408r;
    }

    public boolean p() {
        return this.f36395e;
    }

    public boolean q() {
        return this.f36393c;
    }

    public boolean s() {
        return this.f36396f == 1;
    }

    public boolean t() {
        return this.f36397g == 1;
    }

    public g u(int i10) {
        this.f36394d = i10;
        this.f36395e = true;
        return this;
    }

    public g v(boolean z10) {
        this.f36398h = z10 ? 1 : 0;
        return this;
    }

    public g w(int i10) {
        this.f36392b = i10;
        this.f36393c = true;
        return this;
    }

    public g x(String str) {
        this.f36391a = str;
        return this;
    }

    public g y(float f10) {
        this.f36401k = f10;
        return this;
    }

    public g z(int i10) {
        this.f36400j = i10;
        return this;
    }
}
