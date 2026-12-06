package p182n4;

import p221q4.b;
import p324y3.d;
import p324y3.e;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f32465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G f32466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f32467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f32468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final F f32469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final G f32470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final F f32471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final G f32472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f32473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f32474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f32475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f32476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f32477m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private F f32478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private G f32479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private F f32480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f32481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private F f32482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private G f32483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private F f32484g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private G f32485h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f32486i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f32487j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f32488k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f32489l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f32490m;

        public C m() {
            return new C(this);
        }

        private a() {
        }
    }

    public static a n() {
        return new a();
    }

    public int a() {
        return this.f32475k;
    }

    public int b() {
        return this.f32474j;
    }

    public F c() {
        return this.f32465a;
    }

    public G d() {
        return this.f32466b;
    }

    public String e() {
        return this.f32473i;
    }

    public F f() {
        return this.f32467c;
    }

    public F g() {
        return this.f32469e;
    }

    public G h() {
        return this.f32470f;
    }

    public d i() {
        return this.f32468d;
    }

    public F j() {
        return this.f32471g;
    }

    public G k() {
        return this.f32472h;
    }

    public boolean l() {
        return this.f32477m;
    }

    public boolean m() {
        return this.f32476l;
    }

    private C(a aVar) {
        if (b.d()) {
            b.a("PoolConfig()");
        }
        this.f32465a = aVar.f32478a == null ? n.a() : aVar.f32478a;
        this.f32466b = aVar.f32479b == null ? A.h() : aVar.f32479b;
        this.f32467c = aVar.f32480c == null ? p.b() : aVar.f32480c;
        this.f32468d = aVar.f32481d == null ? e.b() : aVar.f32481d;
        this.f32469e = aVar.f32482e == null ? q.a() : aVar.f32482e;
        this.f32470f = aVar.f32483f == null ? A.h() : aVar.f32483f;
        this.f32471g = aVar.f32484g == null ? o.a() : aVar.f32484g;
        this.f32472h = aVar.f32485h == null ? A.h() : aVar.f32485h;
        this.f32473i = aVar.f32486i == null ? "legacy" : aVar.f32486i;
        this.f32474j = aVar.f32487j;
        this.f32475k = aVar.f32488k > 0 ? aVar.f32488k : 4194304;
        this.f32476l = aVar.f32489l;
        if (b.d()) {
            b.b();
        }
        this.f32477m = aVar.f32490m;
    }
}
