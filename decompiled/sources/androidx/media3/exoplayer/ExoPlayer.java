package androidx.media3.exoplayer;

import O0.i;
import S0.C0880l;
import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.C1219f;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import p152l0.C2197d;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;
import p295w0.C2367r0;
import p295w0.InterfaceC2335b;

/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends p152l0.F {

    public interface a {
        default void C(boolean z10) {
        }

        void F(boolean z10);
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f14232b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14233a;

        public c(long j10) {
            this.f14233a = j10;
        }
    }

    int H(int i10);

    void J(InterfaceC2335b interfaceC2335b);

    int N();

    void X(InterfaceC2335b interfaceC2335b);

    C2212t b();

    N0.B c();

    void i0(J0.D d10, long j10);

    void l0(J0.D d10, boolean z10);

    void release();

    void setImageOutput(ImageOutput imageOutput);

    public static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        long f14198A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f14199B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f14200C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        Looper f14201D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        boolean f14202E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f14203F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        String f14204G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        boolean f14205H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f14206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InterfaceC2243d f14207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f14208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        K6.r f14209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        K6.r f14210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        K6.r f14211f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        K6.r f14212g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        K6.r f14213h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        K6.f f14214i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f14215j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f14216k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        C2197d f14217l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f14218m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f14219n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f14220o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f14221p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f14222q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f14223r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f14224s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f14225t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        p282v0.F f14226u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        long f14227v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f14228w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f14229x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        p282v0.B f14230y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        long f14231z;

        public b(final Context context, final p282v0.E e10) {
            this(context, new K6.r() { // from class: v0.r
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.f(e10);
                }
            }, new K6.r() { // from class: v0.s
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.a(context);
                }
            });
            AbstractC2240a.e(e10);
        }

        public static /* synthetic */ J0.D.a a(Context context) {
            return new J0.r(context, new C0880l());
        }

        public static /* synthetic */ V b(V v10) {
            return v10;
        }

        public static /* synthetic */ J0.D.a c(J0.D.a aVar) {
            return aVar;
        }

        public static /* synthetic */ N0.D e(N0.D d10) {
            return d10;
        }

        public static /* synthetic */ p282v0.E f(p282v0.E e10) {
            return e10;
        }

        public static /* synthetic */ O0.d g(O0.d dVar) {
            return dVar;
        }

        public static /* synthetic */ N0.D h(Context context) {
            return new N0.n(context);
        }

        public ExoPlayer i() {
            AbstractC2240a.g(!this.f14202E);
            this.f14202E = true;
            return new H(this, null);
        }

        public b j(final O0.d dVar) {
            AbstractC2240a.g(!this.f14202E);
            AbstractC2240a.e(dVar);
            this.f14213h = new K6.r() { // from class: v0.o
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.g(dVar);
                }
            };
            return this;
        }

        public b k(final V v10) {
            AbstractC2240a.g(!this.f14202E);
            AbstractC2240a.e(v10);
            this.f14212g = new K6.r() { // from class: v0.n
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.b(v10);
                }
            };
            return this;
        }

        public b l(final J0.D.a aVar) {
            AbstractC2240a.g(!this.f14202E);
            AbstractC2240a.e(aVar);
            this.f14210e = new K6.r() { // from class: v0.q
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.c(aVar);
                }
            };
            return this;
        }

        public b m(final N0.D d10) {
            AbstractC2240a.g(!this.f14202E);
            AbstractC2240a.e(d10);
            this.f14211f = new K6.r() { // from class: v0.p
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.e(d10);
                }
            };
            return this;
        }

        private b(final Context context, K6.r rVar, K6.r rVar2) {
            this(context, rVar, rVar2, new K6.r() { // from class: v0.t
                @Override // K6.r
                public final Object get() {
                    return ExoPlayer.b.h(context);
                }
            }, new K6.r() { // from class: v0.u
                @Override // K6.r
                public final Object get() {
                    return new C1219f();
                }
            }, new K6.r() { // from class: v0.v
                @Override // K6.r
                public final Object get() {
                    return i.n(context);
                }
            }, new K6.f() { // from class: v0.w
                @Override // K6.f
                public final Object apply(Object obj) {
                    return new C2367r0((InterfaceC2243d) obj);
                }
            });
        }

        private b(Context context, K6.r rVar, K6.r rVar2, K6.r rVar3, K6.r rVar4, K6.r rVar5, K6.f fVar) {
            this.f14206a = (Context) AbstractC2240a.e(context);
            this.f14209d = rVar;
            this.f14210e = rVar2;
            this.f14211f = rVar3;
            this.f14212g = rVar4;
            this.f14213h = rVar5;
            this.f14214i = fVar;
            this.f14215j = p191o0.N.Y();
            this.f14217l = C2197d.f31288g;
            this.f14219n = 0;
            this.f14223r = 1;
            this.f14224s = 0;
            this.f14225t = true;
            this.f14226u = p282v0.F.f36301g;
            this.f14227v = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;
            this.f14228w = 15000L;
            this.f14229x = 3000L;
            this.f14230y = new C1218e.b().a();
            this.f14207b = InterfaceC2243d.f33130a;
            this.f14231z = 500L;
            this.f14198A = HTTPTimeoutManager.REDUCED_TIMEOUT_MS;
            this.f14200C = true;
            this.f14204G = "";
            this.f14216k = -1000;
        }
    }
}
