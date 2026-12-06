package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.common.collect.AbstractC1768x;
import io.sentry.metrics.MetricsBatchProcessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p152l0.AbstractC2201h;
import p152l0.C2197d;
import p152l0.C2207n;
import p152l0.C2211s;
import p152l0.C2212t;
import p152l0.F;
import p191o0.AbstractC2240a;
import p191o0.C2246g;
import p191o0.InterfaceC2243d;
import p191o0.InterfaceC2252m;
import p295w0.InterfaceC2333a;
import p295w0.InterfaceC2335b;
import p295w0.v1;
import p295w0.x1;
import p308x0.InterfaceC2429x;
import p308x0.InterfaceC2430y;

/* JADX INFO: loaded from: classes.dex */
final class H extends AbstractC2201h implements ExoPlayer {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C1214a f14236A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1216c f14237B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final v0 f14238C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final x0 f14239D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final y0 f14240E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f14241F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private AudioManager f14242G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f14243H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f14244I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f14245J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f14246K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f14247L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f14248M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p282v0.F f14249N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private J0.d0 f14250O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ExoPlayer.c f14251P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f14252Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private l0.F.b f14253R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p152l0.z f14254S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private p152l0.z f14255T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private C2212t f14256U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private C2212t f14257V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private AudioTrack f14258W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Object f14259X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Surface f14260Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private SurfaceHolder f14261Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private R0.l f14262a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final N0.E f14263b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f14264b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final l0.F.b f14265c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private TextureView f14266c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2246g f14267d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f14268d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f14269e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f14270e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p152l0.F f14271f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private p191o0.D f14272f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t0[] f14273g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private p282v0.k f14274g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final N0.D f14275h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private p282v0.k f14276h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC2252m f14277i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f14278i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final U.f f14279j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private C2197d f14280j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final U f14281k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f14282k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p191o0.p f14283l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f14284l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArraySet f14285m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private p178n0.b f14286m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l0.K.b f14287n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f14288n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f14289o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f14290o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f14291p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f14292p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final J0.D.a f14293q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f14294q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC2333a f14295r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f14296r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Looper f14297s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private C2207n f14298s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final O0.d f14299t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private p152l0.T f14300t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f14301u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private p152l0.z f14302u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f14303v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private q0 f14304v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f14305w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f14306w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final InterfaceC2243d f14307x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f14308x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d f14309y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private long f14310y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f14311z;

    private static final class b {
        public static boolean a(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!p191o0.N.R0(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i10 = p191o0.N.f33109a;
                if (i10 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i10 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i10 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i10 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        public static void b(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    private static final class c {
        public static x1 a(Context context, H h10, boolean z10, String str) {
            v1 v1VarX0 = v1.x0(context);
            if (v1VarX0 == null) {
                p191o0.q.h("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new x1(LogSessionId.LOG_SESSION_ID_NONE, str);
            }
            if (z10) {
                h10.X(v1VarX0);
            }
            return new x1(v1VarX0.E0(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d implements Q0.E, InterfaceC2429x, M0.h, F0.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, R0.l.b, C1216c.b, C1214a.b, v0.b, ExoPlayer.a {
        private d() {
        }

        @Override // Q0.E
        public void A(long j10, int i10) {
            H.this.f14295r.A(j10, i10);
        }

        @Override // R0.l.b
        public void B(Surface surface) {
            H.this.t2(null);
        }

        @Override // R0.l.b
        public void D(Surface surface) {
            H.this.t2(surface);
        }

        @Override // androidx.media3.exoplayer.v0.b
        public void E(final int i10, final boolean z10) {
            H.this.f14283l.k(30, new o0.p.a() { // from class: androidx.media3.exoplayer.N
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).N(i10, z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void F(boolean z10) {
            H.this.B2();
        }

        @Override // androidx.media3.exoplayer.C1216c.b
        public void G(float f10) {
            H.this.n2();
        }

        @Override // androidx.media3.exoplayer.C1216c.b
        public void H(int i10) {
            H.this.x2(H.this.L(), i10, H.V1(i10));
        }

        @Override // Q0.E
        public void a(final p152l0.T t10) {
            H.this.f14300t0 = t10;
            H.this.f14283l.k(25, new o0.p.a() { // from class: androidx.media3.exoplayer.O
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).a(t10);
                }
            });
        }

        @Override // p308x0.InterfaceC2429x
        public void b(final boolean z10) {
            if (H.this.f14284l0 == z10) {
                return;
            }
            H.this.f14284l0 = z10;
            H.this.f14283l.k(23, new o0.p.a() { // from class: androidx.media3.exoplayer.P
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).b(z10);
                }
            });
        }

        @Override // p308x0.InterfaceC2429x
        public void c(Exception exc) {
            H.this.f14295r.c(exc);
        }

        @Override // p308x0.InterfaceC2429x
        public void d(InterfaceC2430y.a aVar) {
            H.this.f14295r.d(aVar);
        }

        @Override // p308x0.InterfaceC2429x
        public void e(InterfaceC2430y.a aVar) {
            H.this.f14295r.e(aVar);
        }

        @Override // Q0.E
        public void f(String str) {
            H.this.f14295r.f(str);
        }

        @Override // Q0.E
        public void g(String str, long j10, long j11) {
            H.this.f14295r.g(str, j10, j11);
        }

        @Override // p308x0.InterfaceC2429x
        public void h(String str) {
            H.this.f14295r.h(str);
        }

        @Override // p308x0.InterfaceC2429x
        public void i(String str, long j10, long j11) {
            H.this.f14295r.i(str, j10, j11);
        }

        @Override // androidx.media3.exoplayer.v0.b
        public void j(int i10) {
            final C2207n c2207nN1 = H.N1(H.this.f14238C);
            if (c2207nN1.equals(H.this.f14298s0)) {
                return;
            }
            H.this.f14298s0 = c2207nN1;
            H.this.f14283l.k(29, new o0.p.a() { // from class: androidx.media3.exoplayer.M
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).Q(c2207nN1);
                }
            });
        }

        @Override // androidx.media3.exoplayer.C1214a.b
        public void k() {
            H.this.x2(false, -1, 3);
        }

        @Override // M0.h
        public void l(final List list) {
            H.this.f14283l.k(27, new o0.p.a() { // from class: androidx.media3.exoplayer.L
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).l(list);
                }
            });
        }

        @Override // p308x0.InterfaceC2429x
        public void m(long j10) {
            H.this.f14295r.m(j10);
        }

        @Override // Q0.E
        public void n(Exception exc) {
            H.this.f14295r.n(exc);
        }

        @Override // Q0.E
        public void o(C2212t c2212t, p282v0.l lVar) {
            H.this.f14256U = c2212t;
            H.this.f14295r.o(c2212t, lVar);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            H.this.s2(surfaceTexture);
            H.this.g2(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            H.this.t2(null);
            H.this.g2(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            H.this.g2(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // F0.b
        public void p(final p152l0.A a10) {
            H h10 = H.this;
            h10.f14302u0 = h10.f14302u0.a().M(a10).I();
            p152l0.z zVarJ1 = H.this.J1();
            if (!zVarJ1.equals(H.this.f14254S)) {
                H.this.f14254S = zVarJ1;
                H.this.f14283l.h(14, new o0.p.a() { // from class: androidx.media3.exoplayer.J
                    @Override // o0.p.a
                    public final void invoke(Object obj) {
                        ((l0.F.d) obj).p0(H.this.f14254S);
                    }
                });
            }
            H.this.f14283l.h(28, new o0.p.a() { // from class: androidx.media3.exoplayer.K
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).p(a10);
                }
            });
            H.this.f14283l.f();
        }

        @Override // p308x0.InterfaceC2429x
        public void q(C2212t c2212t, p282v0.l lVar) {
            H.this.f14257V = c2212t;
            H.this.f14295r.q(c2212t, lVar);
        }

        @Override // Q0.E
        public void r(p282v0.k kVar) {
            H.this.f14295r.r(kVar);
            H.this.f14256U = null;
            H.this.f14274g0 = null;
        }

        @Override // M0.h
        public void s(final p178n0.b bVar) {
            H.this.f14286m0 = bVar;
            H.this.f14283l.k(27, new o0.p.a() { // from class: androidx.media3.exoplayer.I
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).s(bVar);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            H.this.g2(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (H.this.f14264b0) {
                H.this.t2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (H.this.f14264b0) {
                H.this.t2(null);
            }
            H.this.g2(0, 0);
        }

        @Override // Q0.E
        public void t(int i10, long j10) {
            H.this.f14295r.t(i10, j10);
        }

        @Override // p308x0.InterfaceC2429x
        public void u(p282v0.k kVar) {
            H.this.f14276h0 = kVar;
            H.this.f14295r.u(kVar);
        }

        @Override // Q0.E
        public void v(Object obj, long j10) {
            H.this.f14295r.v(obj, j10);
            if (H.this.f14259X == obj) {
                H.this.f14283l.k(26, new o0.p.a() { // from class: v0.y
                    @Override // o0.p.a
                    public final void invoke(Object obj2) {
                        ((F.d) obj2).R();
                    }
                });
            }
        }

        @Override // p308x0.InterfaceC2429x
        public void w(p282v0.k kVar) {
            H.this.f14295r.w(kVar);
            H.this.f14257V = null;
            H.this.f14276h0 = null;
        }

        @Override // p308x0.InterfaceC2429x
        public void x(Exception exc) {
            H.this.f14295r.x(exc);
        }

        @Override // Q0.E
        public void y(p282v0.k kVar) {
            H.this.f14274g0 = kVar;
            H.this.f14295r.y(kVar);
        }

        @Override // p308x0.InterfaceC2429x
        public void z(int i10, long j10, long j11) {
            H.this.f14295r.z(i10, j10, j11);
        }
    }

    private static final class e implements Q0.p, R0.a, r0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Q0.p f14313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private R0.a f14314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Q0.p f14315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private R0.a f14316d;

        private e() {
        }

        @Override // R0.a
        public void a(long j10, float[] fArr) {
            R0.a aVar = this.f14316d;
            if (aVar != null) {
                aVar.a(j10, fArr);
            }
            R0.a aVar2 = this.f14314b;
            if (aVar2 != null) {
                aVar2.a(j10, fArr);
            }
        }

        @Override // Q0.p
        public void d(long j10, long j11, C2212t c2212t, MediaFormat mediaFormat) {
            long j12;
            long j13;
            C2212t c2212t2;
            MediaFormat mediaFormat2;
            Q0.p pVar = this.f14315c;
            if (pVar != null) {
                pVar.d(j10, j11, c2212t, mediaFormat);
                mediaFormat2 = mediaFormat;
                c2212t2 = c2212t;
                j13 = j11;
                j12 = j10;
            } else {
                j12 = j10;
                j13 = j11;
                c2212t2 = c2212t;
                mediaFormat2 = mediaFormat;
            }
            Q0.p pVar2 = this.f14313a;
            if (pVar2 != null) {
                pVar2.d(j12, j13, c2212t2, mediaFormat2);
            }
        }

        @Override // R0.a
        public void e() {
            R0.a aVar = this.f14316d;
            if (aVar != null) {
                aVar.e();
            }
            R0.a aVar2 = this.f14314b;
            if (aVar2 != null) {
                aVar2.e();
            }
        }

        @Override // androidx.media3.exoplayer.r0.b
        public void v(int i10, Object obj) {
            if (i10 == 7) {
                this.f14313a = (Q0.p) obj;
                return;
            }
            if (i10 == 8) {
                this.f14314b = (R0.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            R0.l lVar = (R0.l) obj;
            if (lVar == null) {
                this.f14315c = null;
                this.f14316d = null;
            } else {
                this.f14315c = lVar.getVideoFrameMetadataListener();
                this.f14316d = lVar.getCameraMotionListener();
            }
        }
    }

    private static final class f implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f14317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final J0.D f14318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p152l0.K f14319c;

        public f(Object obj, J0.A a10) {
            this.f14317a = obj;
            this.f14318b = a10;
            this.f14319c = a10.Y();
        }

        @Override // androidx.media3.exoplayer.b0
        public Object a() {
            return this.f14317a;
        }

        @Override // androidx.media3.exoplayer.b0
        public p152l0.K b() {
            return this.f14319c;
        }

        public void c(p152l0.K k10) {
            this.f14319c = k10;
        }
    }

    private final class g extends AudioDeviceCallback {
        private g() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (H.this.b2() && H.this.f14304v0.f14992n == 3) {
                H h10 = H.this;
                h10.z2(h10.f14304v0.f14990l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (H.this.b2()) {
                return;
            }
            H h10 = H.this;
            h10.z2(h10.f14304v0.f14990l, 1, 3);
        }
    }

    static {
        p152l0.y.a("media3.exoplayer");
    }

    public H(ExoPlayer.b bVar, p152l0.F f10) {
        boolean z10;
        C2246g c2246g = new C2246g();
        this.f14267d = c2246g;
        try {
            p191o0.q.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p191o0.N.f33113e + "]");
            Context applicationContext = bVar.f14206a.getApplicationContext();
            this.f14269e = applicationContext;
            InterfaceC2333a interfaceC2333a = (InterfaceC2333a) bVar.f14214i.apply(bVar.f14207b);
            this.f14295r = interfaceC2333a;
            this.f14292p0 = bVar.f14216k;
            this.f14280j0 = bVar.f14217l;
            this.f14268d0 = bVar.f14223r;
            this.f14270e0 = bVar.f14224s;
            this.f14284l0 = bVar.f14221p;
            this.f14241F = bVar.f14198A;
            d dVar = new d();
            this.f14309y = dVar;
            e eVar = new e();
            this.f14311z = eVar;
            Handler handler = new Handler(bVar.f14215j);
            t0[] t0VarArrA = ((p282v0.E) bVar.f14209d.get()).a(handler, dVar, dVar, dVar, dVar);
            this.f14273g = t0VarArrA;
            AbstractC2240a.g(t0VarArrA.length > 0);
            N0.D d10 = (N0.D) bVar.f14211f.get();
            this.f14275h = d10;
            this.f14293q = (J0.D.a) bVar.f14210e.get();
            O0.d dVar2 = (O0.d) bVar.f14213h.get();
            this.f14299t = dVar2;
            this.f14291p = bVar.f14225t;
            this.f14249N = bVar.f14226u;
            this.f14301u = bVar.f14227v;
            this.f14303v = bVar.f14228w;
            this.f14305w = bVar.f14229x;
            this.f14252Q = bVar.f14199B;
            Looper looper = bVar.f14215j;
            this.f14297s = looper;
            InterfaceC2243d interfaceC2243d = bVar.f14207b;
            this.f14307x = interfaceC2243d;
            p152l0.F f11 = f10 == null ? this : f10;
            this.f14271f = f11;
            boolean z11 = bVar.f14203F;
            this.f14243H = z11;
            this.f14283l = new p191o0.p(looper, interfaceC2243d, new o0.p.b() { // from class: androidx.media3.exoplayer.r
                @Override // o0.p.b
                public final void a(Object obj, C2211s c2211s) {
                    ((l0.F.d) obj).M(this.f14999a.f14271f, new l0.F.c(c2211s));
                }
            });
            this.f14285m = new CopyOnWriteArraySet();
            this.f14289o = new ArrayList();
            this.f14250O = new J0.d0.a(0);
            this.f14251P = ExoPlayer.c.f14232b;
            N0.E e10 = new N0.E(new p282v0.D[t0VarArrA.length], new N0.x[t0VarArrA.length], p152l0.O.f31230b, null);
            this.f14263b = e10;
            this.f14287n = new l0.K.b();
            l0.F.b bVarE = new l0.F.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).d(29, d10.h()).d(23, bVar.f14222q).d(25, bVar.f14222q).d(33, bVar.f14222q).d(26, bVar.f14222q).d(34, bVar.f14222q).e();
            this.f14265c = bVarE;
            this.f14253R = new l0.F.b.a().b(bVarE).a(4).a(10).e();
            this.f14277i = interfaceC2243d.e(looper, null);
            U.f fVar = new U.f() { // from class: androidx.media3.exoplayer.s
                @Override // androidx.media3.exoplayer.U.f
                public final void a(U.e eVar2) {
                    H h10 = this.f15015a;
                    h10.f14277i.i(new Runnable() { // from class: androidx.media3.exoplayer.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            h10.a2(eVar2);
                        }
                    });
                }
            };
            this.f14279j = fVar;
            this.f14304v0 = q0.k(e10);
            interfaceC2333a.d0(f11, looper);
            int i10 = p191o0.N.f33109a;
            U u10 = new U(t0VarArrA, d10, e10, (V) bVar.f14212g.get(), dVar2, this.f14244I, this.f14245J, interfaceC2333a, this.f14249N, bVar.f14230y, bVar.f14231z, this.f14252Q, bVar.f14205H, looper, interfaceC2243d, fVar, i10 < 31 ? new x1(bVar.f14204G) : c.a(applicationContext, this, bVar.f14200C, bVar.f14204G), bVar.f14201D, this.f14251P);
            this.f14281k = u10;
            this.f14282k0 = 1.0f;
            this.f14244I = 0;
            p152l0.z zVar = p152l0.z.f31630H;
            this.f14254S = zVar;
            this.f14255T = zVar;
            this.f14302u0 = zVar;
            this.f14306w0 = -1;
            if (i10 < 21) {
                z10 = false;
                this.f14278i0 = c2(0);
            } else {
                z10 = false;
                this.f14278i0 = p191o0.N.K(applicationContext);
            }
            this.f14286m0 = p178n0.b.f32375c;
            this.f14288n0 = true;
            l(interfaceC2333a);
            dVar2.i(new Handler(looper), interfaceC2333a);
            H1(dVar);
            long j10 = bVar.f14208c;
            if (j10 > 0) {
                u10.B(j10);
            }
            C1214a c1214a = new C1214a(bVar.f14206a, handler, dVar);
            this.f14236A = c1214a;
            c1214a.b(bVar.f14220o);
            C1216c c1216c = new C1216c(bVar.f14206a, handler, dVar);
            this.f14237B = c1216c;
            c1216c.m(bVar.f14218m ? this.f14280j0 : null);
            if (z11 && i10 >= 23) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f14242G = audioManager;
                b.b(audioManager, new g(), new Handler(looper));
            }
            if (bVar.f14222q) {
                v0 v0Var = new v0(bVar.f14206a, handler, dVar);
                this.f14238C = v0Var;
                v0Var.h(p191o0.N.r0(this.f14280j0.f31296c));
            } else {
                this.f14238C = null;
            }
            x0 x0Var = new x0(bVar.f14206a);
            this.f14239D = x0Var;
            x0Var.a(bVar.f14219n != 0 ? true : z10);
            y0 y0Var = new y0(bVar.f14206a);
            this.f14240E = y0Var;
            y0Var.a(bVar.f14219n == 2 ? true : z10);
            this.f14298s0 = N1(this.f14238C);
            this.f14300t0 = p152l0.T.f31243e;
            this.f14272f0 = p191o0.D.f33092c;
            d10.l(this.f14280j0);
            l2(1, 10, Integer.valueOf(this.f14278i0));
            l2(2, 10, Integer.valueOf(this.f14278i0));
            l2(1, 3, this.f14280j0);
            l2(2, 4, Integer.valueOf(this.f14268d0));
            l2(2, 5, Integer.valueOf(this.f14270e0));
            l2(1, 9, Boolean.valueOf(this.f14284l0));
            l2(2, 7, eVar);
            l2(6, 8, eVar);
            m2(16, Integer.valueOf(this.f14292p0));
            c2246g.e();
        } catch (Throwable th) {
            this.f14267d.e();
            throw th;
        }
    }

    private void A2(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B2() {
        int iC0 = c0();
        if (iC0 != 1) {
            if (iC0 == 2 || iC0 == 3) {
                this.f14239D.b(L() && !d2());
                this.f14240E.b(L());
                return;
            } else if (iC0 != 4) {
                throw new IllegalStateException();
            }
        }
        this.f14239D.b(false);
        this.f14240E.b(false);
    }

    private void C2() {
        this.f14267d.b();
        if (Thread.currentThread() != D().getThread()) {
            String strH = p191o0.N.H("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), D().getThread().getName());
            if (this.f14288n0) {
                throw new IllegalStateException(strH);
            }
            p191o0.q.i("ExoPlayerImpl", strH, this.f14290o0 ? null : new IllegalStateException());
            this.f14290o0 = true;
        }
    }

    public static /* synthetic */ void I0(int i10, l0.F.e eVar, l0.F.e eVar2, l0.F.d dVar) {
        dVar.Y(i10);
        dVar.q0(eVar, eVar2, i10);
    }

    private List I1(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            p0.c cVar = new p0.c((J0.D) list.get(i11), this.f14291p);
            arrayList.add(cVar);
            this.f14289o.add(i11 + i10, new f(cVar.f14973b, cVar.f14972a));
        }
        this.f14250O = this.f14250O.g(i10, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p152l0.z J1() {
        p152l0.K kC = C();
        if (kC.q()) {
            return this.f14302u0;
        }
        return this.f14302u0.a().K(kC.n(e0(), this.f31308a).f31106c.f31497e).I();
    }

    private int M1(boolean z10, int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (!this.f14243H) {
            return 0;
        }
        if (!z10 || b2()) {
            return (z10 || this.f14304v0.f14992n != 3) ? 0 : 3;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C2207n N1(v0 v0Var) {
        return new C2207n.b(0).g(v0Var != null ? v0Var.d() : 0).f(v0Var != null ? v0Var.c() : 0).e();
    }

    private p152l0.K O1() {
        return new s0(this.f14289o, this.f14250O);
    }

    private r0 P1(r0.b bVar) {
        int iT1 = T1(this.f14304v0);
        U u10 = this.f14281k;
        p152l0.K k10 = this.f14304v0.f14979a;
        if (iT1 == -1) {
            iT1 = 0;
        }
        return new r0(u10, bVar, k10, iT1, this.f14307x, u10.I());
    }

    public static /* synthetic */ void Q0(q0 q0Var, l0.F.d dVar) {
        dVar.C(q0Var.f14985g);
        dVar.c0(q0Var.f14985g);
    }

    private Pair Q1(q0 q0Var, q0 q0Var2, boolean z10, int i10, boolean z11, boolean z12) {
        p152l0.K k10 = q0Var2.f14979a;
        p152l0.K k11 = q0Var.f14979a;
        if (k11.q() && k10.q()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (k11.q() != k10.q()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (k10.n(k10.h(q0Var2.f14980b.f3729a, this.f14287n).f31083c, this.f31308a).f31104a.equals(k11.n(k11.h(q0Var.f14980b.f3729a, this.f14287n).f31083c, this.f31308a).f31104a)) {
            if (z10 && i10 == 0 && q0Var2.f14980b.f3732d < q0Var.f14980b.f3732d) {
                return new Pair(Boolean.TRUE, 0);
            }
            return (z10 && i10 == 1 && z12) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i11));
    }

    private long R1(q0 q0Var) {
        if (!q0Var.f14980b.b()) {
            return p191o0.N.A1(S1(q0Var));
        }
        q0Var.f14979a.h(q0Var.f14980b.f3729a, this.f14287n);
        return q0Var.f14981c == -9223372036854775807L ? q0Var.f14979a.n(T1(q0Var), this.f31308a).b() : this.f14287n.n() + p191o0.N.A1(q0Var.f14981c);
    }

    private long S1(q0 q0Var) {
        if (q0Var.f14979a.q()) {
            return p191o0.N.U0(this.f14310y0);
        }
        long jM = q0Var.f14994p ? q0Var.m() : q0Var.f14997s;
        return q0Var.f14980b.b() ? jM : h2(q0Var.f14979a, q0Var.f14980b, jM);
    }

    private int T1(q0 q0Var) {
        return q0Var.f14979a.q() ? this.f14306w0 : q0Var.f14979a.h(q0Var.f14980b.f3729a, this.f14287n).f31083c;
    }

    private Pair U1(p152l0.K k10, p152l0.K k11, int i10, long j10) {
        if (k10.q() || k11.q()) {
            boolean z10 = !k10.q() && k11.q();
            return f2(k11, z10 ? -1 : i10, z10 ? -9223372036854775807L : j10);
        }
        Pair pairJ = k10.j(this.f31308a, this.f14287n, i10, p191o0.N.U0(j10));
        Object obj = ((Pair) p191o0.N.i(pairJ)).first;
        if (k11.b(obj) != -1) {
            return pairJ;
        }
        int iH0 = U.H0(this.f31308a, this.f14287n, this.f14244I, this.f14245J, obj, k10, k11);
        return iH0 != -1 ? f2(k11, iH0, k11.n(iH0, this.f31308a).b()) : f2(k11, -1, -9223372036854775807L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int V1(int i10) {
        return i10 == -1 ? 2 : 1;
    }

    private l0.F.e X1(long j10) {
        Object obj;
        int iB;
        p152l0.x xVar;
        Object obj2;
        int iE0 = e0();
        if (this.f14304v0.f14979a.q()) {
            obj = null;
            iB = -1;
            xVar = null;
            obj2 = null;
        } else {
            q0 q0Var = this.f14304v0;
            Object obj3 = q0Var.f14980b.f3729a;
            q0Var.f14979a.h(obj3, this.f14287n);
            iB = this.f14304v0.f14979a.b(obj3);
            obj2 = obj3;
            obj = this.f14304v0.f14979a.n(iE0, this.f31308a).f31104a;
            xVar = this.f31308a.f31106c;
        }
        int i10 = iB;
        long jA1 = p191o0.N.A1(j10);
        long jA2 = this.f14304v0.f14980b.b() ? p191o0.N.A1(Z1(this.f14304v0)) : jA1;
        J0.D.b bVar = this.f14304v0.f14980b;
        return new l0.F.e(obj, iE0, xVar, obj2, i10, jA1, jA2, bVar.f3730b, bVar.f3731c);
    }

    private l0.F.e Y1(int i10, q0 q0Var, int i11) {
        int i12;
        Object obj;
        p152l0.x xVar;
        Object obj2;
        int i13;
        long jZ1;
        long jZ2;
        l0.K.b bVar = new l0.K.b();
        if (q0Var.f14979a.q()) {
            i12 = i11;
            obj = null;
            xVar = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = q0Var.f14980b.f3729a;
            q0Var.f14979a.h(obj3, bVar);
            int i14 = bVar.f31083c;
            int iB = q0Var.f14979a.b(obj3);
            Object obj4 = q0Var.f14979a.n(i14, this.f31308a).f31104a;
            xVar = this.f31308a.f31106c;
            obj2 = obj3;
            i13 = iB;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (q0Var.f14980b.b()) {
                J0.D.b bVar2 = q0Var.f14980b;
                jZ1 = bVar.b(bVar2.f3730b, bVar2.f3731c);
                jZ2 = Z1(q0Var);
            } else {
                jZ1 = q0Var.f14980b.f3733e != -1 ? Z1(this.f14304v0) : bVar.f31085e + bVar.f31084d;
                jZ2 = jZ1;
            }
        } else if (q0Var.f14980b.b()) {
            jZ1 = q0Var.f14997s;
            jZ2 = Z1(q0Var);
        } else {
            jZ1 = bVar.f31085e + q0Var.f14997s;
            jZ2 = jZ1;
        }
        long jA1 = p191o0.N.A1(jZ1);
        long jA2 = p191o0.N.A1(jZ2);
        J0.D.b bVar3 = q0Var.f14980b;
        return new l0.F.e(obj, i12, xVar, obj2, i13, jA1, jA2, bVar3.f3730b, bVar3.f3731c);
    }

    private static long Z1(q0 q0Var) {
        l0.K.c cVar = new l0.K.c();
        l0.K.b bVar = new l0.K.b();
        q0Var.f14979a.h(q0Var.f14980b.f3729a, bVar);
        return q0Var.f14981c == -9223372036854775807L ? q0Var.f14979a.n(bVar.f31083c, cVar).c() : bVar.o() + q0Var.f14981c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a2(U.e eVar) {
        boolean z10;
        long jH2;
        int i10 = this.f14246K - eVar.f14395c;
        this.f14246K = i10;
        boolean z11 = true;
        if (eVar.f14396d) {
            this.f14247L = eVar.f14397e;
            this.f14248M = true;
        }
        if (i10 == 0) {
            p152l0.K k10 = eVar.f14394b.f14979a;
            if (!this.f14304v0.f14979a.q() && k10.q()) {
                this.f14306w0 = -1;
                this.f14310y0 = 0L;
                this.f14308x0 = 0;
            }
            if (!k10.q()) {
                List listF = ((s0) k10).F();
                AbstractC2240a.g(listF.size() == this.f14289o.size());
                for (int i11 = 0; i11 < listF.size(); i11++) {
                    ((f) this.f14289o.get(i11)).c((p152l0.K) listF.get(i11));
                }
            }
            long j10 = -9223372036854775807L;
            if (this.f14248M) {
                if (eVar.f14394b.f14980b.equals(this.f14304v0.f14980b) && eVar.f14394b.f14982d == this.f14304v0.f14997s) {
                    z11 = false;
                }
                if (z11) {
                    if (k10.q() || eVar.f14394b.f14980b.b()) {
                        jH2 = eVar.f14394b.f14982d;
                    } else {
                        q0 q0Var = eVar.f14394b;
                        jH2 = h2(k10, q0Var.f14980b, q0Var.f14982d);
                    }
                    j10 = jH2;
                }
                z10 = z11;
            } else {
                z10 = false;
            }
            this.f14248M = false;
            y2(eVar.f14394b, 1, z10, this.f14247L, j10, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b2() {
        AudioManager audioManager = this.f14242G;
        if (audioManager == null || p191o0.N.f33109a < 23) {
            return true;
        }
        return b.a(this.f14269e, audioManager.getDevices(2));
    }

    private int c2(int i10) {
        AudioTrack audioTrack = this.f14258W;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i10) {
            this.f14258W.release();
            this.f14258W = null;
        }
        if (this.f14258W == null) {
            this.f14258W = new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
        }
        return this.f14258W.getAudioSessionId();
    }

    private q0 e2(q0 q0Var, p152l0.K k10, Pair pair) {
        AbstractC2240a.a(k10.q() || pair != null);
        p152l0.K k11 = q0Var.f14979a;
        long jR1 = R1(q0Var);
        q0 q0VarJ = q0Var.j(k10);
        if (k10.q()) {
            J0.D.b bVarL = q0.l();
            long jU0 = p191o0.N.U0(this.f14310y0);
            q0 q0VarC = q0VarJ.d(bVarL, jU0, jU0, jU0, 0L, J0.l0.f4044d, this.f14263b, AbstractC1768x.w()).c(bVarL);
            q0VarC.f14995q = q0VarC.f14997s;
            return q0VarC;
        }
        Object obj = q0VarJ.f14980b.f3729a;
        boolean zEquals = obj.equals(((Pair) p191o0.N.i(pair)).first);
        J0.D.b bVar = !zEquals ? new J0.D.b(pair.first) : q0VarJ.f14980b;
        long jLongValue = ((Long) pair.second).longValue();
        long jU1 = p191o0.N.U0(jR1);
        if (!k11.q()) {
            jU1 -= k11.h(obj, this.f14287n).o();
        }
        if (!zEquals || jLongValue < jU1) {
            J0.D.b bVar2 = bVar;
            AbstractC2240a.g(!bVar2.b());
            q0 q0VarC2 = q0VarJ.d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? J0.l0.f4044d : q0VarJ.f14986h, !zEquals ? this.f14263b : q0VarJ.f14987i, !zEquals ? AbstractC1768x.w() : q0VarJ.f14988j).c(bVar2);
            q0VarC2.f14995q = jLongValue;
            return q0VarC2;
        }
        if (jLongValue != jU1) {
            J0.D.b bVar3 = bVar;
            AbstractC2240a.g(!bVar3.b());
            long jMax = Math.max(0L, q0VarJ.f14996r - (jLongValue - jU1));
            long j10 = q0VarJ.f14995q;
            if (q0VarJ.f14989k.equals(q0VarJ.f14980b)) {
                j10 = jLongValue + jMax;
            }
            q0 q0VarD = q0VarJ.d(bVar3, jLongValue, jLongValue, jLongValue, jMax, q0VarJ.f14986h, q0VarJ.f14987i, q0VarJ.f14988j);
            q0VarD.f14995q = j10;
            return q0VarD;
        }
        int iB = k10.b(q0VarJ.f14989k.f3729a);
        if (iB != -1 && k10.f(iB, this.f14287n).f31083c == k10.h(bVar.f3729a, this.f14287n).f31083c) {
            return q0VarJ;
        }
        k10.h(bVar.f3729a, this.f14287n);
        long jB = bVar.b() ? this.f14287n.b(bVar.f3730b, bVar.f3731c) : this.f14287n.f31084d;
        J0.D.b bVar4 = bVar;
        q0 q0VarC3 = q0VarJ.d(bVar4, q0VarJ.f14997s, q0VarJ.f14997s, q0VarJ.f14982d, jB - q0VarJ.f14997s, q0VarJ.f14986h, q0VarJ.f14987i, q0VarJ.f14988j).c(bVar4);
        q0VarC3.f14995q = jB;
        return q0VarC3;
    }

    private Pair f2(p152l0.K k10, int i10, long j10) {
        if (k10.q()) {
            this.f14306w0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f14310y0 = j10;
            this.f14308x0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= k10.p()) {
            i10 = k10.a(this.f14245J);
            j10 = k10.n(i10, this.f31308a).b();
        }
        return k10.j(this.f31308a, this.f14287n, i10, p191o0.N.U0(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g2(final int i10, final int i11) {
        if (i10 == this.f14272f0.b() && i11 == this.f14272f0.a()) {
            return;
        }
        this.f14272f0 = new p191o0.D(i10, i11);
        this.f14283l.k(24, new o0.p.a() { // from class: androidx.media3.exoplayer.o
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((l0.F.d) obj).U(i10, i11);
            }
        });
        l2(2, 14, new p191o0.D(i10, i11));
    }

    private long h2(p152l0.K k10, J0.D.b bVar, long j10) {
        k10.h(bVar.f3729a, this.f14287n);
        return j10 + this.f14287n.o();
    }

    private q0 i2(q0 q0Var, int i10, int i11) {
        int iT1 = T1(q0Var);
        long jR1 = R1(q0Var);
        p152l0.K k10 = q0Var.f14979a;
        int size = this.f14289o.size();
        this.f14246K++;
        j2(i10, i11);
        p152l0.K kO1 = O1();
        q0 q0VarE2 = e2(q0Var, kO1, U1(k10, kO1, iT1, jR1));
        int i12 = q0VarE2.f14983e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iT1 >= q0VarE2.f14979a.p()) {
            q0VarE2 = q0VarE2.h(4);
        }
        this.f14281k.v0(i10, i11, this.f14250O);
        return q0VarE2;
    }

    private void j2(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f14289o.remove(i12);
        }
        this.f14250O = this.f14250O.a(i10, i11);
    }

    private void k2() {
        if (this.f14262a0 != null) {
            P1(this.f14311z).n(MetricsBatchProcessor.MAX_QUEUE_SIZE).m(null).l();
            this.f14262a0.g(this.f14309y);
            this.f14262a0 = null;
        }
        TextureView textureView = this.f14266c0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f14309y) {
                p191o0.q.h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f14266c0.setSurfaceTextureListener(null);
            }
            this.f14266c0 = null;
        }
        SurfaceHolder surfaceHolder = this.f14261Z;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f14309y);
            this.f14261Z = null;
        }
    }

    private void l2(int i10, int i11, Object obj) {
        for (t0 t0Var : this.f14273g) {
            if (i10 == -1 || t0Var.g() == i10) {
                P1(t0Var).n(i11).m(obj).l();
            }
        }
    }

    private void m2(int i10, Object obj) {
        l2(-1, i10, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n2() {
        l2(1, 2, Float.valueOf(this.f14282k0 * this.f14237B.g()));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    private void q2(List list, int i10, long j10, boolean z10) {
        long j11;
        int i11;
        int i12;
        q0 q0VarH;
        boolean z11;
        int iA = i10;
        int iT1 = T1(this.f14304v0);
        long jP0 = p0();
        this.f14246K++;
        if (!this.f14289o.isEmpty()) {
            j2(0, this.f14289o.size());
        }
        List listI1 = I1(0, list);
        p152l0.K kO1 = O1();
        if (!kO1.q() && iA >= kO1.p()) {
            throw new p152l0.v(kO1, iA, j10);
        }
        if (!z10) {
            if (iA == -1) {
                i11 = iT1;
                j11 = jP0;
            } else {
                j11 = j10;
            }
            q0 q0VarE2 = e2(this.f14304v0, kO1, f2(kO1, i11, j11));
            i12 = q0VarE2.f14983e;
            if (i11 != -1 && i12 != 1) {
                if (!kO1.q() || i11 >= kO1.p()) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            q0VarH = q0VarE2.h(i12);
            this.f14281k.W0(listI1, i11, p191o0.N.U0(j11), this.f14250O);
            if (!this.f14304v0.f14980b.f3729a.equals(q0VarH.f14980b.f3729a) || this.f14304v0.f14979a.q()) {
                z11 = false;
            } else {
                z11 = true;
            }
            y2(q0VarH, 0, z11, 4, S1(q0VarH), -1, false);
        }
        iA = kO1.a(this.f14245J);
        j11 = -9223372036854775807L;
        i11 = iA;
        q0 q0VarE3 = e2(this.f14304v0, kO1, f2(kO1, i11, j11));
        i12 = q0VarE3.f14983e;
        if (i11 != -1) {
            if (kO1.q()) {
                i12 = 4;
            } else {
                i12 = 4;
            }
        }
        q0VarH = q0VarE3.h(i12);
        this.f14281k.W0(listI1, i11, p191o0.N.U0(j11), this.f14250O);
        if (this.f14304v0.f14980b.f3729a.equals(q0VarH.f14980b.f3729a)) {
            z11 = false;
        } else {
            z11 = false;
        }
        y2(q0VarH, 0, z11, 4, S1(q0VarH), -1, false);
    }

    private void r2(SurfaceHolder surfaceHolder) {
        this.f14264b0 = false;
        this.f14261Z = surfaceHolder;
        surfaceHolder.addCallback(this.f14309y);
        Surface surface = this.f14261Z.getSurface();
        if (surface == null || !surface.isValid()) {
            g2(0, 0);
        } else {
            Rect surfaceFrame = this.f14261Z.getSurfaceFrame();
            g2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        t2(surface);
        this.f14260Y = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t2(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (t0 t0Var : this.f14273g) {
            if (t0Var.g() == 2) {
                arrayList.add(P1(t0Var).n(1).m(obj).l());
            }
        }
        Object obj2 = this.f14259X;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((r0) it.next()).a(this.f14241F);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z10 = true;
            }
            Object obj3 = this.f14259X;
            Surface surface = this.f14260Y;
            if (obj3 == surface) {
                surface.release();
                this.f14260Y = null;
            }
        }
        this.f14259X = obj;
        if (z10) {
            v2(C1221h.f(new p282v0.z(3), 1003));
        }
    }

    private void v2(C1221h c1221h) {
        q0 q0Var = this.f14304v0;
        q0 q0VarC = q0Var.c(q0Var.f14980b);
        q0VarC.f14995q = q0VarC.f14997s;
        q0VarC.f14996r = 0L;
        q0 q0VarH = q0VarC.h(1);
        if (c1221h != null) {
            q0VarH = q0VarH.f(c1221h);
        }
        this.f14246K++;
        this.f14281k.r1();
        y2(q0VarH, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void w2() {
        l0.F.b bVar = this.f14253R;
        l0.F.b bVarQ = p191o0.N.Q(this.f14271f, this.f14265c);
        this.f14253R = bVarQ;
        if (bVarQ.equals(bVar)) {
            return;
        }
        this.f14283l.h(13, new o0.p.a() { // from class: androidx.media3.exoplayer.x
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((l0.F.d) obj).P(this.f15099a.f14253R);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x2(boolean z10, int i10, int i11) {
        boolean z11 = z10 && i10 != -1;
        int iM1 = M1(z11, i10);
        q0 q0Var = this.f14304v0;
        if (q0Var.f14990l == z11 && q0Var.f14992n == iM1 && q0Var.f14991m == i11) {
            return;
        }
        z2(z11, i11, iM1);
    }

    private void y2(final q0 q0Var, final int i10, boolean z10, final int i11, long j10, int i12, boolean z11) {
        q0 q0Var2 = this.f14304v0;
        this.f14304v0 = q0Var;
        boolean zEquals = q0Var2.f14979a.equals(q0Var.f14979a);
        Pair pairQ1 = Q1(q0Var, q0Var2, z10, i11, !zEquals, z11);
        boolean zBooleanValue = ((Boolean) pairQ1.first).booleanValue();
        final int iIntValue = ((Integer) pairQ1.second).intValue();
        final p152l0.x xVar = null;
        if (zBooleanValue) {
            if (!q0Var.f14979a.q()) {
                xVar = q0Var.f14979a.n(q0Var.f14979a.h(q0Var.f14980b.f3729a, this.f14287n).f31083c, this.f31308a).f31106c;
            }
            this.f14302u0 = p152l0.z.f31630H;
        }
        if (zBooleanValue || !q0Var2.f14988j.equals(q0Var.f14988j)) {
            this.f14302u0 = this.f14302u0.a().L(q0Var.f14988j).I();
        }
        p152l0.z zVarJ1 = J1();
        boolean zEquals2 = zVarJ1.equals(this.f14254S);
        this.f14254S = zVarJ1;
        boolean z12 = q0Var2.f14990l != q0Var.f14990l;
        boolean z13 = q0Var2.f14983e != q0Var.f14983e;
        if (z13 || z12) {
            B2();
        }
        boolean z14 = q0Var2.f14985g;
        boolean z15 = q0Var.f14985g;
        boolean z16 = z14 != z15;
        if (z16) {
            A2(z15);
        }
        if (!zEquals) {
            this.f14283l.h(0, new o0.p.a() { // from class: androidx.media3.exoplayer.i
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    l0.F.d dVar = (l0.F.d) obj;
                    dVar.f0(q0Var.f14979a, i10);
                }
            });
        }
        if (z10) {
            final l0.F.e eVarY1 = Y1(i11, q0Var2, i12);
            final l0.F.e eVarX1 = X1(j10);
            this.f14283l.h(11, new o0.p.a() { // from class: androidx.media3.exoplayer.C
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    H.I0(i11, eVarY1, eVarX1, (l0.F.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f14283l.h(1, new o0.p.a() { // from class: androidx.media3.exoplayer.D
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).i0(xVar, iIntValue);
                }
            });
        }
        if (q0Var2.f14984f != q0Var.f14984f) {
            this.f14283l.h(10, new o0.p.a() { // from class: androidx.media3.exoplayer.E
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).l0(q0Var.f14984f);
                }
            });
            if (q0Var.f14984f != null) {
                this.f14283l.h(10, new o0.p.a() { // from class: androidx.media3.exoplayer.F
                    @Override // o0.p.a
                    public final void invoke(Object obj) {
                        ((l0.F.d) obj).T(q0Var.f14984f);
                    }
                });
            }
        }
        N0.E e10 = q0Var2.f14987i;
        N0.E e11 = q0Var.f14987i;
        if (e10 != e11) {
            this.f14275h.i(e11.f4953e);
            this.f14283l.h(2, new o0.p.a() { // from class: androidx.media3.exoplayer.G
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).r0(q0Var.f14987i.f4952d);
                }
            });
        }
        if (!zEquals2) {
            final p152l0.z zVar = this.f14254S;
            this.f14283l.h(14, new o0.p.a() { // from class: androidx.media3.exoplayer.j
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).p0(zVar);
                }
            });
        }
        if (z16) {
            this.f14283l.h(3, new o0.p.a() { // from class: androidx.media3.exoplayer.k
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    H.Q0(q0Var, (l0.F.d) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f14283l.h(-1, new o0.p.a() { // from class: androidx.media3.exoplayer.l
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    q0 q0Var3 = q0Var;
                    ((l0.F.d) obj).k0(q0Var3.f14990l, q0Var3.f14983e);
                }
            });
        }
        if (z13) {
            this.f14283l.h(4, new o0.p.a() { // from class: androidx.media3.exoplayer.m
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).F(q0Var.f14983e);
                }
            });
        }
        if (z12 || q0Var2.f14991m != q0Var.f14991m) {
            this.f14283l.h(5, new o0.p.a() { // from class: androidx.media3.exoplayer.t
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    q0 q0Var3 = q0Var;
                    ((l0.F.d) obj).o0(q0Var3.f14990l, q0Var3.f14991m);
                }
            });
        }
        if (q0Var2.f14992n != q0Var.f14992n) {
            this.f14283l.h(6, new o0.p.a() { // from class: androidx.media3.exoplayer.z
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).B(q0Var.f14992n);
                }
            });
        }
        if (q0Var2.n() != q0Var.n()) {
            this.f14283l.h(7, new o0.p.a() { // from class: androidx.media3.exoplayer.A
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).s0(q0Var.n());
                }
            });
        }
        if (!q0Var2.f14993o.equals(q0Var.f14993o)) {
            this.f14283l.h(12, new o0.p.a() { // from class: androidx.media3.exoplayer.B
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).j(q0Var.f14993o);
                }
            });
        }
        w2();
        this.f14283l.f();
        if (q0Var2.f14994p != q0Var.f14994p) {
            Iterator it = this.f14285m.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.a) it.next()).F(q0Var.f14994p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z2(boolean z10, int i10, int i11) {
        this.f14246K++;
        q0 q0VarA = this.f14304v0;
        if (q0VarA.f14994p) {
            q0VarA = q0VarA.a();
        }
        q0 q0VarE = q0VarA.e(z10, i10, i11);
        this.f14281k.Z0(z10, i10, i11);
        y2(q0VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p152l0.F
    public int A() {
        C2();
        return this.f14304v0.f14992n;
    }

    @Override // p152l0.F
    public long B() {
        C2();
        if (!h()) {
            return P();
        }
        q0 q0Var = this.f14304v0;
        J0.D.b bVar = q0Var.f14980b;
        q0Var.f14979a.h(bVar.f3729a, this.f14287n);
        return p191o0.N.A1(this.f14287n.b(bVar.f3730b, bVar.f3731c));
    }

    @Override // p152l0.F
    public p152l0.K C() {
        C2();
        return this.f14304v0.f14979a;
    }

    @Override // p152l0.F
    public Looper D() {
        return this.f14297s;
    }

    @Override // p152l0.F
    public p152l0.N E() {
        C2();
        return this.f14275h.c();
    }

    @Override // p152l0.F
    public void G(TextureView textureView) {
        C2();
        if (textureView == null) {
            K1();
            return;
        }
        k2();
        this.f14266c0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            p191o0.q.h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f14309y);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            t2(null);
            g2(0, 0);
        } else {
            s2(surfaceTexture);
            g2(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int H(int i10) {
        C2();
        return this.f14273g[i10].g();
    }

    public void H1(ExoPlayer.a aVar) {
        this.f14285m.add(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void J(InterfaceC2335b interfaceC2335b) {
        C2();
        this.f14295r.E((InterfaceC2335b) AbstractC2240a.e(interfaceC2335b));
    }

    @Override // p152l0.F
    public l0.F.b K() {
        C2();
        return this.f14253R;
    }

    public void K1() {
        C2();
        k2();
        t2(null);
        g2(0, 0);
    }

    @Override // p152l0.F
    public boolean L() {
        C2();
        return this.f14304v0.f14990l;
    }

    public void L1(SurfaceHolder surfaceHolder) {
        C2();
        if (surfaceHolder == null || surfaceHolder != this.f14261Z) {
            return;
        }
        K1();
    }

    @Override // p152l0.F
    public void M(final boolean z10) {
        C2();
        if (this.f14245J != z10) {
            this.f14245J = z10;
            this.f14281k.h1(z10);
            this.f14283l.h(9, new o0.p.a() { // from class: androidx.media3.exoplayer.w
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).J(z10);
                }
            });
            w2();
            this.f14283l.f();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int N() {
        C2();
        return this.f14273g.length;
    }

    @Override // p152l0.F
    public long O() {
        C2();
        return this.f14305w;
    }

    @Override // p152l0.F
    public int Q() {
        C2();
        if (this.f14304v0.f14979a.q()) {
            return this.f14308x0;
        }
        q0 q0Var = this.f14304v0;
        return q0Var.f14979a.b(q0Var.f14980b.f3729a);
    }

    @Override // p152l0.F
    public void R(TextureView textureView) {
        C2();
        if (textureView == null || textureView != this.f14266c0) {
            return;
        }
        K1();
    }

    @Override // p152l0.F
    public p152l0.T S() {
        C2();
        return this.f14300t0;
    }

    @Override // p152l0.F
    public void T(final p152l0.N n10) {
        C2();
        if (!this.f14275h.h() || n10.equals(this.f14275h.c())) {
            return;
        }
        this.f14275h.m(n10);
        this.f14283l.k(19, new o0.p.a() { // from class: androidx.media3.exoplayer.y
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((l0.F.d) obj).O(n10);
            }
        });
    }

    @Override // p152l0.F
    public int V() {
        C2();
        if (h()) {
            return this.f14304v0.f14980b.f3731c;
        }
        return -1;
    }

    @Override // p152l0.F
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public C1221h r() {
        C2();
        return this.f14304v0.f14984f;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void X(InterfaceC2335b interfaceC2335b) {
        this.f14295r.m0((InterfaceC2335b) AbstractC2240a.e(interfaceC2335b));
    }

    @Override // p152l0.F
    public long Y() {
        C2();
        return this.f14303v;
    }

    @Override // p152l0.F
    public long Z() {
        C2();
        return R1(this.f14304v0);
    }

    @Override // p152l0.F
    public void a() {
        C2();
        boolean zL = L();
        int iP = this.f14237B.p(zL, 2);
        x2(zL, iP, V1(iP));
        q0 q0Var = this.f14304v0;
        if (q0Var.f14983e != 1) {
            return;
        }
        q0 q0VarF = q0Var.f(null);
        q0 q0VarH = q0VarF.h(q0VarF.f14979a.q() ? 4 : 2);
        this.f14246K++;
        this.f14281k.p0();
        y2(q0VarH, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p152l0.F
    public long a0() {
        C2();
        if (!h()) {
            return k0();
        }
        q0 q0Var = this.f14304v0;
        return q0Var.f14989k.equals(q0Var.f14980b) ? p191o0.N.A1(this.f14304v0.f14995q) : B();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public C2212t b() {
        C2();
        return this.f14256U;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public N0.B c() {
        C2();
        return new N0.B(this.f14304v0.f14987i.f4951c);
    }

    @Override // p152l0.F
    public int c0() {
        C2();
        return this.f14304v0.f14983e;
    }

    @Override // p152l0.F
    public void d(p152l0.E e10) {
        C2();
        if (e10 == null) {
            e10 = p152l0.E.f31037d;
        }
        if (this.f14304v0.f14993o.equals(e10)) {
            return;
        }
        q0 q0VarG = this.f14304v0.g(e10);
        this.f14246K++;
        this.f14281k.b1(e10);
        y2(q0VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public boolean d2() {
        C2();
        return this.f14304v0.f14994p;
    }

    @Override // p152l0.F
    public p152l0.E e() {
        C2();
        return this.f14304v0.f14993o;
    }

    @Override // p152l0.F
    public int e0() {
        C2();
        int iT1 = T1(this.f14304v0);
        if (iT1 == -1) {
            return 0;
        }
        return iT1;
    }

    @Override // p152l0.F
    public void f(float f10) {
        C2();
        final float fO = p191o0.N.o(f10, 0.0f, 1.0f);
        if (this.f14282k0 == fO) {
            return;
        }
        this.f14282k0 = fO;
        n2();
        this.f14283l.k(22, new o0.p.a() { // from class: androidx.media3.exoplayer.n
            @Override // o0.p.a
            public final void invoke(Object obj) {
                ((l0.F.d) obj).g0(fO);
            }
        });
    }

    @Override // p152l0.F
    public void f0(final int i10) {
        C2();
        if (this.f14244I != i10) {
            this.f14244I = i10;
            this.f14281k.e1(i10);
            this.f14283l.h(8, new o0.p.a() { // from class: androidx.media3.exoplayer.q
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).n0(i10);
                }
            });
            w2();
            this.f14283l.f();
        }
    }

    @Override // p152l0.F
    public void g0(SurfaceView surfaceView) {
        C2();
        L1(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // p152l0.F
    public boolean h() {
        C2();
        return this.f14304v0.f14980b.b();
    }

    @Override // p152l0.F
    public int h0() {
        C2();
        return this.f14244I;
    }

    @Override // p152l0.F
    public long i() {
        C2();
        return p191o0.N.A1(this.f14304v0.f14996r);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void i0(J0.D d10, long j10) {
        C2();
        o2(Collections.singletonList(d10), 0, j10);
    }

    @Override // p152l0.F
    public boolean j0() {
        C2();
        return this.f14245J;
    }

    @Override // p152l0.F
    public long k0() {
        C2();
        if (this.f14304v0.f14979a.q()) {
            return this.f14310y0;
        }
        q0 q0Var = this.f14304v0;
        if (q0Var.f14989k.f3732d != q0Var.f14980b.f3732d) {
            return q0Var.f14979a.n(e0(), this.f31308a).d();
        }
        long j10 = q0Var.f14995q;
        if (this.f14304v0.f14989k.b()) {
            q0 q0Var2 = this.f14304v0;
            l0.K.b bVarH = q0Var2.f14979a.h(q0Var2.f14989k.f3729a, this.f14287n);
            long jF = bVarH.f(this.f14304v0.f14989k.f3730b);
            j10 = jF == Long.MIN_VALUE ? bVarH.f31084d : jF;
        }
        q0 q0Var3 = this.f14304v0;
        return p191o0.N.A1(h2(q0Var3.f14979a, q0Var3.f14989k, j10));
    }

    @Override // p152l0.F
    public void l(l0.F.d dVar) {
        this.f14283l.c((l0.F.d) AbstractC2240a.e(dVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void l0(J0.D d10, boolean z10) {
        C2();
        p2(Collections.singletonList(d10), z10);
    }

    @Override // p152l0.F
    public void m(final C2197d c2197d, boolean z10) {
        C2();
        if (this.f14296r0) {
            return;
        }
        if (!p191o0.N.c(this.f14280j0, c2197d)) {
            this.f14280j0 = c2197d;
            l2(1, 3, c2197d);
            v0 v0Var = this.f14238C;
            if (v0Var != null) {
                v0Var.h(p191o0.N.r0(c2197d.f31296c));
            }
            this.f14283l.h(20, new o0.p.a() { // from class: androidx.media3.exoplayer.u
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).W(c2197d);
                }
            });
        }
        this.f14237B.m(z10 ? c2197d : null);
        this.f14275h.l(c2197d);
        boolean zL = L();
        int iP = this.f14237B.p(zL, c0());
        x2(zL, iP, V1(iP));
        this.f14283l.f();
    }

    @Override // p152l0.F
    public void o(SurfaceView surfaceView) {
        C2();
        if (surfaceView instanceof Q0.o) {
            k2();
            t2(surfaceView);
            r2(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof R0.l)) {
                u2(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            k2();
            this.f14262a0 = (R0.l) surfaceView;
            P1(this.f14311z).n(MetricsBatchProcessor.MAX_QUEUE_SIZE).m(this.f14262a0).l();
            this.f14262a0.d(this.f14309y);
            t2(this.f14262a0.getVideoSurface());
            r2(surfaceView.getHolder());
        }
    }

    @Override // p152l0.F
    public p152l0.z o0() {
        C2();
        return this.f14254S;
    }

    public void o2(List list, int i10, long j10) {
        C2();
        q2(list, i10, j10, false);
    }

    @Override // p152l0.F
    public void p(int i10, int i11) {
        C2();
        AbstractC2240a.a(i10 >= 0 && i11 >= i10);
        int size = this.f14289o.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        q0 q0VarI2 = i2(this.f14304v0, i10, iMin);
        y2(q0VarI2, 0, !q0VarI2.f14980b.f3729a.equals(this.f14304v0.f14980b.f3729a), 4, S1(q0VarI2), -1, false);
    }

    @Override // p152l0.F
    public long p0() {
        C2();
        return p191o0.N.A1(S1(this.f14304v0));
    }

    public void p2(List list, boolean z10) {
        C2();
        q2(list, -1, -9223372036854775807L, z10);
    }

    @Override // p152l0.F
    public long q0() {
        C2();
        return this.f14301u;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void release() {
        AudioTrack audioTrack;
        p191o0.q.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p191o0.N.f33113e + "] [" + p152l0.y.b() + "]");
        C2();
        if (p191o0.N.f33109a < 21 && (audioTrack = this.f14258W) != null) {
            audioTrack.release();
            this.f14258W = null;
        }
        this.f14236A.b(false);
        v0 v0Var = this.f14238C;
        if (v0Var != null) {
            v0Var.g();
        }
        this.f14239D.b(false);
        this.f14240E.b(false);
        this.f14237B.i();
        if (!this.f14281k.r0()) {
            this.f14283l.k(10, new o0.p.a() { // from class: androidx.media3.exoplayer.p
                @Override // o0.p.a
                public final void invoke(Object obj) {
                    ((l0.F.d) obj).T(C1221h.f(new p282v0.z(1), 1003));
                }
            });
        }
        this.f14283l.i();
        this.f14277i.e(null);
        this.f14299t.h(this.f14295r);
        q0 q0Var = this.f14304v0;
        if (q0Var.f14994p) {
            this.f14304v0 = q0Var.a();
        }
        q0 q0VarH = this.f14304v0.h(1);
        this.f14304v0 = q0VarH;
        q0 q0VarC = q0VarH.c(q0VarH.f14980b);
        this.f14304v0 = q0VarC;
        q0VarC.f14995q = q0VarC.f14997s;
        this.f14304v0.f14996r = 0L;
        this.f14295r.release();
        this.f14275h.j();
        k2();
        Surface surface = this.f14260Y;
        if (surface != null) {
            surface.release();
            this.f14260Y = null;
        }
        if (this.f14294q0) {
            android.support.v4.media.session.b.a(AbstractC2240a.e(null));
            throw null;
        }
        this.f14286m0 = p178n0.b.f32375c;
        this.f14296r0 = true;
    }

    @Override // p152l0.F
    public void s(boolean z10) {
        C2();
        int iP = this.f14237B.p(z10, c0());
        x2(z10, iP, V1(iP));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        C2();
        l2(4, 15, imageOutput);
    }

    @Override // p152l0.F
    public void stop() {
        C2();
        this.f14237B.p(L(), 1);
        v2(null);
        this.f14286m0 = new p178n0.b(AbstractC1768x.w(), this.f14304v0.f14997s);
    }

    @Override // p152l0.F
    public void t(l0.F.d dVar) {
        C2();
        this.f14283l.j((l0.F.d) AbstractC2240a.e(dVar));
    }

    @Override // p152l0.F
    public p152l0.O u() {
        C2();
        return this.f14304v0.f14987i.f4952d;
    }

    public void u2(SurfaceHolder surfaceHolder) {
        C2();
        if (surfaceHolder == null) {
            K1();
            return;
        }
        k2();
        this.f14264b0 = true;
        this.f14261Z = surfaceHolder;
        surfaceHolder.addCallback(this.f14309y);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            t2(null);
            g2(0, 0);
        } else {
            t2(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            g2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // p152l0.F
    public p178n0.b w() {
        C2();
        return this.f14286m0;
    }

    @Override // p152l0.F
    public int x() {
        C2();
        if (h()) {
            return this.f14304v0.f14980b.f3730b;
        }
        return -1;
    }

    @Override // p152l0.AbstractC2201h
    public void x0(int i10, long j10, int i11, boolean z10) {
        C2();
        if (i10 == -1) {
            return;
        }
        AbstractC2240a.a(i10 >= 0);
        p152l0.K k10 = this.f14304v0.f14979a;
        if (k10.q() || i10 < k10.p()) {
            this.f14295r.H();
            this.f14246K++;
            if (h()) {
                p191o0.q.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                U.e eVar = new U.e(this.f14304v0);
                eVar.b(1);
                this.f14279j.a(eVar);
                return;
            }
            q0 q0VarH = this.f14304v0;
            int i12 = q0VarH.f14983e;
            if (i12 == 3 || (i12 == 4 && !k10.q())) {
                q0VarH = this.f14304v0.h(2);
            }
            int iE0 = e0();
            q0 q0VarE2 = e2(q0VarH, k10, f2(k10, i10, j10));
            this.f14281k.J0(k10, i10, p191o0.N.U0(j10));
            y2(q0VarE2, 0, true, 1, S1(q0VarE2), iE0, z10);
        }
    }
}
