package p193o2;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f33206l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f33207m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final double f33208n = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f33211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f33215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f33216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f33217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f33218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0601b f33219k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final double a() {
            return b.f33208n;
        }

        public final int b() {
            return b.f33207m;
        }

        public final b c(ReadableMap readableMap) {
            b bVar = new b();
            if (readableMap != null) {
                bVar.o(p219q2.b.e(readableMap, "cacheSizeMB", b()));
                bVar.v(p219q2.b.e(readableMap, "minBufferMs", b()));
                bVar.r(p219q2.b.e(readableMap, "maxBufferMs", b()));
                bVar.n(p219q2.b.e(readableMap, "bufferForPlaybackMs", b()));
                bVar.m(p219q2.b.e(readableMap, "bufferForPlaybackAfterRebufferMs", b()));
                bVar.s(p219q2.b.c(readableMap, "maxHeapAllocationPercent", a()));
                bVar.t(p219q2.b.c(readableMap, "minBackBufferMemoryReservePercent", a()));
                bVar.u(p219q2.b.c(readableMap, "minBufferMemoryReservePercent", a()));
                bVar.l(p219q2.b.e(readableMap, "backBufferDurationMs", b()));
                bVar.p(p219q2.b.e(readableMap, "initialBitrate", b()));
                bVar.q(C0601b.f33220f.a(readableMap.getMap("live")));
            }
            return bVar;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: o2.b$b, reason: collision with other inner class name */
    public static final class C0601b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f33220f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f33221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f33222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f33223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f33224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f33225e;

        /* JADX INFO: renamed from: o2.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final C0601b a(ReadableMap readableMap) {
                C0601b c0601b = new C0601b();
                a aVar = b.f33206l;
                c0601b.g(p219q2.b.d(readableMap, "maxPlaybackSpeed", (float) aVar.a()));
                c0601b.i(p219q2.b.d(readableMap, "minPlaybackSpeed", (float) aVar.a()));
                c0601b.f(p219q2.b.e(readableMap, "maxOffsetMs", aVar.b()));
                c0601b.h(p219q2.b.e(readableMap, "minOffsetMs", aVar.b()));
                c0601b.j(p219q2.b.e(readableMap, "targetOffsetMs", aVar.b()));
                return c0601b;
            }

            private a() {
            }
        }

        public C0601b() {
            a aVar = b.f33206l;
            this.f33221a = (float) aVar.a();
            this.f33222b = (float) aVar.a();
            this.f33223c = aVar.b();
            this.f33224d = aVar.b();
            this.f33225e = aVar.b();
        }

        public final long a() {
            return this.f33223c;
        }

        public final float b() {
            return this.f33221a;
        }

        public final long c() {
            return this.f33224d;
        }

        public final float d() {
            return this.f33222b;
        }

        public final long e() {
            return this.f33225e;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof C0601b)) {
                C0601b c0601b = (C0601b) obj;
                if (this.f33221a == c0601b.f33221a && this.f33222b == c0601b.f33222b && this.f33223c == c0601b.f33223c && this.f33224d == c0601b.f33224d && this.f33225e == c0601b.f33225e) {
                    return true;
                }
            }
            return false;
        }

        public final void f(long j10) {
            this.f33223c = j10;
        }

        public final void g(float f10) {
            this.f33221a = f10;
        }

        public final void h(long j10) {
            this.f33224d = j10;
        }

        public final void i(float f10) {
            this.f33222b = f10;
        }

        public final void j(long j10) {
            this.f33225e = j10;
        }
    }

    public b() {
        int i10 = f33207m;
        this.f33209a = i10;
        this.f33210b = i10;
        this.f33211c = i10;
        this.f33212d = i10;
        this.f33213e = i10;
        this.f33214f = i10;
        double d10 = f33208n;
        this.f33215g = d10;
        this.f33216h = d10;
        this.f33217i = d10;
        this.f33218j = i10;
        this.f33219k = new C0601b();
    }

    public final int c() {
        return this.f33214f;
    }

    public final int d() {
        return this.f33213e;
    }

    public final int e() {
        return this.f33212d;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (this.f33209a == bVar.f33209a && this.f33210b == bVar.f33210b && this.f33211c == bVar.f33211c && this.f33212d == bVar.f33212d && this.f33213e == bVar.f33213e && this.f33214f == bVar.f33214f && this.f33215g == bVar.f33215g && this.f33216h == bVar.f33216h && this.f33217i == bVar.f33217i && this.f33218j == bVar.f33218j && q.b(this.f33219k, bVar.f33219k)) {
                return true;
            }
        }
        return false;
    }

    public final int f() {
        return this.f33209a;
    }

    public final int g() {
        return this.f33218j;
    }

    public final C0601b h() {
        return this.f33219k;
    }

    public final int i() {
        return this.f33211c;
    }

    public final double j() {
        return this.f33215g;
    }

    public final int k() {
        return this.f33210b;
    }

    public final void l(int i10) {
        this.f33214f = i10;
    }

    public final void m(int i10) {
        this.f33213e = i10;
    }

    public final void n(int i10) {
        this.f33212d = i10;
    }

    public final void o(int i10) {
        this.f33209a = i10;
    }

    public final void p(int i10) {
        this.f33218j = i10;
    }

    public final void q(C0601b c0601b) {
        q.g(c0601b, "<set-?>");
        this.f33219k = c0601b;
    }

    public final void r(int i10) {
        this.f33211c = i10;
    }

    public final void s(double d10) {
        this.f33215g = d10;
    }

    public final void t(double d10) {
        this.f33216h = d10;
    }

    public final void u(double d10) {
        this.f33217i = d10;
    }

    public final void v(int i10) {
        this.f33210b = i10;
    }
}
