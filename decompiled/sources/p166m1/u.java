package p166m1;

import S0.InterfaceC0885q;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f32180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32185f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f32191l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f32193n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f32195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f32196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32197r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f32186g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f32187h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f32188i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f32189j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f32190k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f32192m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final B f32194o = new B();

    public void a(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.readFully(this.f32194o.e(), 0, this.f32194o.g());
        this.f32194o.U(0);
        this.f32195p = false;
    }

    public void b(B b10) {
        b10.l(this.f32194o.e(), 0, this.f32194o.g());
        this.f32194o.U(0);
        this.f32195p = false;
    }

    public long c(int i10) {
        return this.f32189j[i10];
    }

    public void d(int i10) {
        this.f32194o.Q(i10);
        this.f32191l = true;
        this.f32195p = true;
    }

    public void e(int i10, int i11) {
        this.f32184e = i10;
        this.f32185f = i11;
        if (this.f32187h.length < i10) {
            this.f32186g = new long[i10];
            this.f32187h = new int[i10];
        }
        if (this.f32188i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f32188i = new int[i12];
            this.f32189j = new long[i12];
            this.f32190k = new boolean[i12];
            this.f32192m = new boolean[i12];
        }
    }

    public void f() {
        this.f32184e = 0;
        this.f32196q = 0L;
        this.f32197r = false;
        this.f32191l = false;
        this.f32195p = false;
        this.f32193n = null;
    }

    public boolean g(int i10) {
        return this.f32191l && this.f32192m[i10];
    }
}
