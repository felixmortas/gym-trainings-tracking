package p308x0;

import S0.AbstractC0870b;
import S0.AbstractC0871c;
import S0.AbstractC0883o;
import S0.F;
import S0.H;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.uimanager.Spacing;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.c0;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.SentryLockReason;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import p152l0.B;
import p152l0.C2197d;
import p152l0.C2200g;
import p152l0.C2212t;
import p152l0.E;
import p191o0.AbstractC2240a;
import p191o0.C2246g;
import p191o0.InterfaceC2243d;
import p191o0.N;
import p191o0.q;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC2430y {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static boolean f37782n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Object f37783o0 = new Object();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static ExecutorService f37784p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static int f37785q0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private k f37786A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C2197d f37787B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private j f37788C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private j f37789D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private E f37790E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f37791F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ByteBuffer f37792G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f37793H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f37794I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f37795J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f37796K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f37797L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f37798M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f37799N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f37800O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f37801P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f37802Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ByteBuffer f37803R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f37804S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ByteBuffer f37805T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private byte[] f37806U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f37807V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f37808W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f37809X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f37810Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f37811Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37812a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f37813a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p165m0.c f37814b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f37815b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37816c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private C2200g f37817c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f37818d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C2416j f37819d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f37820e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f37821e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1768x f37822f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f37823f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC1768x f37824g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f37825g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2246g f37826h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f37827h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A f37828i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f37829i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque f37830j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Looper f37831j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f37832k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private long f37833k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f37834l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f37835l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f37836m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Handler f37837m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l f37838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l f37839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f37840p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f37841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ExoPlayer.a f37842r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x1 f37843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private InterfaceC2430y.d f37844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f37845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f37846v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p165m0.a f37847w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AudioTrack f37848x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C2411e f37849y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C2415i f37850z;

    private static final class b {
        public static void a(AudioTrack audioTrack, C2416j c2416j) {
            audioTrack.setPreferredDevice(c2416j == null ? null : c2416j.f37974a);
        }
    }

    private static final class c {
        public static void a(AudioTrack audioTrack, x1 x1Var) {
            LogSessionId logSessionIdA = x1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdA);
        }
    }

    public interface d {
        C2417k a(C2212t c2212t, C2197d c2197d);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f37851a = new V.a().h();

        int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f37852a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p165m0.c f37854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f37855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f37856e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f37857f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f37859h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ExoPlayer.a f37860i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C2411e f37853b = C2411e.f37950c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f37858g = e.f37851a;

        public f(Context context) {
            this.f37852a = context;
        }

        public M i() {
            AbstractC2240a.g(!this.f37857f);
            this.f37857f = true;
            if (this.f37854c == null) {
                this.f37854c = new h(new p165m0.b[0]);
            }
            if (this.f37859h == null) {
                this.f37859h = new D(this.f37852a);
            }
            return new M(this);
        }

        public f j(boolean z10) {
            this.f37856e = z10;
            return this;
        }

        public f k(boolean z10) {
            this.f37855d = z10;
            return this;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2212t f37861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f37864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f37865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f37866f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f37867g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f37868h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final p165m0.a f37869i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f37870j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f37871k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f37872l;

        public g(C2212t c2212t, int i10, int i11, int i12, int i13, int i14, int i15, int i16, p165m0.a aVar, boolean z10, boolean z11, boolean z12) {
            this.f37861a = c2212t;
            this.f37862b = i10;
            this.f37863c = i11;
            this.f37864d = i12;
            this.f37865e = i13;
            this.f37866f = i14;
            this.f37867g = i15;
            this.f37868h = i16;
            this.f37869i = aVar;
            this.f37870j = z10;
            this.f37871k = z11;
            this.f37872l = z12;
        }

        private AudioTrack e(C2197d c2197d, int i10) {
            int i11 = N.f33109a;
            if (i11 >= 29) {
                return g(c2197d, i10);
            }
            return i11 >= 21 ? f(c2197d, i10) : h(c2197d, i10);
        }

        private AudioTrack f(C2197d c2197d, int i10) {
            return new AudioTrack(j(c2197d, this.f37872l), N.N(this.f37865e, this.f37866f, this.f37867g), this.f37868h, 1, i10);
        }

        private AudioTrack g(C2197d c2197d, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(j(c2197d, this.f37872l)).setAudioFormat(N.N(this.f37865e, this.f37866f, this.f37867g)).setTransferMode(1).setBufferSizeInBytes(this.f37868h).setSessionId(i10).setOffloadedPlayback(this.f37863c == 1).build();
        }

        private AudioTrack h(C2197d c2197d, int i10) {
            int iR0 = N.r0(c2197d.f31296c);
            return i10 == 0 ? new AudioTrack(iR0, this.f37865e, this.f37866f, this.f37867g, this.f37868h, 1) : new AudioTrack(iR0, this.f37865e, this.f37866f, this.f37867g, this.f37868h, 1, i10);
        }

        private static AudioAttributes j(C2197d c2197d, boolean z10) {
            return z10 ? k() : c2197d.a().f31300a;
        }

        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(C2197d c2197d, int i10) throws InterfaceC2430y.c {
            try {
                AudioTrack audioTrackE = e(c2197d, i10);
                int state = audioTrackE.getState();
                if (state == 1) {
                    return audioTrackE;
                }
                try {
                    audioTrackE.release();
                } catch (Exception unused) {
                }
                throw new InterfaceC2430y.c(state, this.f37865e, this.f37866f, this.f37868h, this.f37861a, m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new InterfaceC2430y.c(0, this.f37865e, this.f37866f, this.f37868h, this.f37861a, m(), e10);
            }
        }

        public InterfaceC2430y.a b() {
            return new InterfaceC2430y.a(this.f37867g, this.f37865e, this.f37866f, this.f37872l, this.f37863c == 1, this.f37868h);
        }

        public boolean c(g gVar) {
            return gVar.f37863c == this.f37863c && gVar.f37867g == this.f37867g && gVar.f37865e == this.f37865e && gVar.f37866f == this.f37866f && gVar.f37864d == this.f37864d && gVar.f37870j == this.f37870j && gVar.f37871k == this.f37871k;
        }

        public g d(int i10) {
            return new g(this.f37861a, this.f37862b, this.f37863c, this.f37864d, this.f37865e, this.f37866f, this.f37867g, i10, this.f37869i, this.f37870j, this.f37871k, this.f37872l);
        }

        public long i(long j10) {
            return N.g1(j10, this.f37865e);
        }

        public long l(long j10) {
            return N.g1(j10, this.f37861a.f31397C);
        }

        public boolean m() {
            return this.f37863c == 1;
        }
    }

    public static class h implements p165m0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p165m0.b[] f37873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Y f37874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p165m0.f f37875c;

        public h(p165m0.b... bVarArr) {
            this(bVarArr, new Y(), new p165m0.f());
        }

        @Override // p165m0.c
        public long a(long j10) {
            return this.f37875c.b() ? this.f37875c.g(j10) : j10;
        }

        @Override // p165m0.c
        public p165m0.b[] b() {
            return this.f37873a;
        }

        @Override // p165m0.c
        public E c(E e10) {
            this.f37875c.i(e10.f31040a);
            this.f37875c.h(e10.f31041b);
            return e10;
        }

        @Override // p165m0.c
        public long d() {
            return this.f37874b.u();
        }

        @Override // p165m0.c
        public boolean e(boolean z10) {
            this.f37874b.D(z10);
            return z10;
        }

        public h(p165m0.b[] bVarArr, Y y10, p165m0.f fVar) {
            p165m0.b[] bVarArr2 = new p165m0.b[bVarArr.length + 2];
            this.f37873a = bVarArr2;
            System.arraycopy(bVarArr, 0, bVarArr2, 0, bVarArr.length);
            this.f37874b = y10;
            this.f37875c = fVar;
            bVarArr2[bVarArr.length] = y10;
            bVarArr2[bVarArr.length + 1] = fVar;
        }
    }

    public static final class i extends RuntimeException {
        private i(String str) {
            super(str);
        }
    }

    private static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f37876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f37877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f37878c;

        private j(E e10, long j10, long j11) {
            this.f37876a = e10;
            this.f37877b = j10;
            this.f37878c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f37879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C2415i f37880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioRouting.OnRoutingChangedListener f37881c = new AudioRouting.OnRoutingChangedListener() { // from class: x0.Q
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f37891a.b(audioRouting);
            }
        };

        public k(AudioTrack audioTrack, C2415i c2415i) {
            this.f37879a = audioTrack;
            this.f37880b = c2415i;
            audioTrack.addOnRoutingChangedListener(this.f37881c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            if (this.f37881c == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.f37880b.i(audioRouting.getRoutedDevice());
        }

        public void c() {
            this.f37879a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) AbstractC2240a.e(this.f37881c));
            this.f37881c = null;
        }
    }

    private static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f37882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Exception f37883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f37884c;

        public l(long j10) {
            this.f37882a = j10;
        }

        public void a() {
            this.f37883b = null;
        }

        public void b(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f37883b == null) {
                this.f37883b = exc;
                this.f37884c = this.f37882a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f37884c) {
                Exception exc2 = this.f37883b;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f37883b;
                a();
                throw exc3;
            }
        }
    }

    private final class m implements A.a {
        private m() {
        }

        @Override // x0.A.a
        public void a(long j10) {
            if (M.this.f37844t != null) {
                M.this.f37844t.a(j10);
            }
        }

        @Override // x0.A.a
        public void b(int i10, long j10) {
            if (M.this.f37844t != null) {
                M.this.f37844t.h(i10, j10, SystemClock.elapsedRealtime() - M.this.f37825g0);
            }
        }

        @Override // x0.A.a
        public void c(long j10) {
            q.h("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // x0.A.a
        public void d(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + M.this.T() + ", " + M.this.U();
            if (M.f37782n0) {
                throw new i(str);
            }
            q.h("DefaultAudioSink", str);
        }

        @Override // x0.A.a
        public void e(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + M.this.T() + ", " + M.this.U();
            if (M.f37782n0) {
                throw new i(str);
            }
            q.h("DefaultAudioSink", str);
        }
    }

    private final class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f37886a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f37887b;

        class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ M f37889a;

            a(M m10) {
                this.f37889a = m10;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(M.this.f37848x) && M.this.f37844t != null && M.this.f37811Z) {
                    M.this.f37844t.k();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(M.this.f37848x)) {
                    M.this.f37810Y = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(M.this.f37848x) && M.this.f37844t != null && M.this.f37811Z) {
                    M.this.f37844t.k();
                }
            }
        }

        public n() {
            this.f37887b = new a(M.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f37886a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new U(handler), this.f37887b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f37887b);
            this.f37886a.removeCallbacksAndMessages(null);
        }
    }

    public static /* synthetic */ void B(AudioTrack audioTrack, final InterfaceC2430y.d dVar, Handler handler, final InterfaceC2430y.a aVar, C2246g c2246g) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: x0.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.d(aVar);
                    }
                });
            }
            c2246g.e();
            synchronized (f37783o0) {
                try {
                    int i10 = f37785q0 - 1;
                    f37785q0 = i10;
                    if (i10 == 0) {
                        f37784p0.shutdown();
                        f37784p0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: x0.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.d(aVar);
                    }
                });
            }
            c2246g.e();
            synchronized (f37783o0) {
                try {
                    int i11 = f37785q0 - 1;
                    f37785q0 = i11;
                    if (i11 == 0) {
                        f37784p0.shutdown();
                        f37784p0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void L(long j10) {
        E eC;
        if (r0()) {
            eC = E.f31037d;
        } else {
            eC = p0() ? this.f37814b.c(this.f37790E) : E.f31037d;
            this.f37790E = eC;
        }
        E e10 = eC;
        this.f37791F = p0() ? this.f37814b.e(this.f37791F) : false;
        this.f37830j.add(new j(e10, Math.max(0L, j10), this.f37846v.i(U())));
        o0();
        InterfaceC2430y.d dVar = this.f37844t;
        if (dVar != null) {
            dVar.b(this.f37791F);
        }
    }

    private long M(long j10) {
        while (!this.f37830j.isEmpty() && j10 >= ((j) this.f37830j.getFirst()).f37878c) {
            this.f37789D = (j) this.f37830j.remove();
        }
        long j11 = j10 - this.f37789D.f37878c;
        if (this.f37830j.isEmpty()) {
            return this.f37789D.f37877b + this.f37814b.a(j11);
        }
        j jVar = (j) this.f37830j.getFirst();
        return jVar.f37877b - N.j0(jVar.f37878c - j10, this.f37789D.f37876a.f31040a);
    }

    private long N(long j10) {
        long jD = this.f37814b.d();
        long jI = j10 + this.f37846v.i(jD);
        long j11 = this.f37833k0;
        if (jD > j11) {
            long jI2 = this.f37846v.i(jD - j11);
            this.f37833k0 = jD;
            V(jI2);
        }
        return jI;
    }

    private AudioTrack O(g gVar) throws InterfaceC2430y.c {
        try {
            AudioTrack audioTrackA = gVar.a(this.f37787B, this.f37815b0);
            ExoPlayer.a aVar = this.f37842r;
            if (aVar == null) {
                return audioTrackA;
            }
            aVar.C(Z(audioTrackA));
            return audioTrackA;
        } catch (InterfaceC2430y.c e10) {
            InterfaceC2430y.d dVar = this.f37844t;
            if (dVar != null) {
                dVar.c(e10);
            }
            throw e10;
        }
    }

    private AudioTrack P() throws InterfaceC2430y.c {
        try {
            return O((g) AbstractC2240a.e(this.f37846v));
        } catch (InterfaceC2430y.c e10) {
            g gVar = this.f37846v;
            if (gVar.f37868h > 1000000) {
                g gVarD = gVar.d(1000000);
                try {
                    AudioTrack audioTrackO = O(gVarD);
                    this.f37846v = gVarD;
                    return audioTrackO;
                } catch (InterfaceC2430y.c e11) {
                    e10.addSuppressed(e11);
                    a0();
                    throw e10;
                }
            }
            a0();
            throw e10;
        }
    }

    private boolean Q() throws Exception {
        ByteBuffer byteBuffer;
        if (this.f37847w.f()) {
            this.f37847w.h();
            f0(Long.MIN_VALUE);
            return this.f37847w.e() && ((byteBuffer = this.f37805T) == null || !byteBuffer.hasRemaining());
        }
        ByteBuffer byteBuffer2 = this.f37805T;
        if (byteBuffer2 == null) {
            return true;
        }
        s0(byteBuffer2, Long.MIN_VALUE);
        return this.f37805T == null;
    }

    private static int R(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        AbstractC2240a.g(minBufferSize != -2);
        return minBufferSize;
    }

    private static int S(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return H.h(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case Spacing.BLOCK /* 9 */:
                    int iM = F.m(N.R(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case Spacing.BLOCK_END /* 10 */:
                    return 1024;
                case Spacing.BLOCK_START /* 11 */:
                case 12:
                    return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                default:
                    switch (i10) {
                        case 14:
                            int iB = AbstractC0870b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return AbstractC0870b.i(byteBuffer, iB) * 16;
                        case SentryLockReason.ANY /* 15 */:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return AbstractC0871c.c(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i10);
                    }
                    break;
            }
            return AbstractC0870b.e(byteBuffer);
        }
        return AbstractC0883o.f(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long T() {
        g gVar = this.f37846v;
        return gVar.f37863c == 0 ? this.f37794I / ((long) gVar.f37862b) : this.f37795J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long U() {
        g gVar = this.f37846v;
        return gVar.f37863c == 0 ? N.l(this.f37796K, gVar.f37864d) : this.f37797L;
    }

    private void V(long j10) {
        this.f37835l0 += j10;
        if (this.f37837m0 == null) {
            this.f37837m0 = new Handler(Looper.myLooper());
        }
        this.f37837m0.removeCallbacksAndMessages(null);
        this.f37837m0.postDelayed(new Runnable() { // from class: x0.J
            @Override // java.lang.Runnable
            public final void run() {
                this.f37778a.b0();
            }
        }, 100L);
    }

    private boolean W() throws InterfaceC2430y.c {
        C2415i c2415i;
        x1 x1Var;
        if (!this.f37826h.d()) {
            return false;
        }
        AudioTrack audioTrackP = P();
        this.f37848x = audioTrackP;
        if (Z(audioTrackP)) {
            g0(this.f37848x);
            g gVar = this.f37846v;
            if (gVar.f37871k) {
                AudioTrack audioTrack = this.f37848x;
                C2212t c2212t = gVar.f37861a;
                audioTrack.setOffloadDelayPadding(c2212t.f31399E, c2212t.f31400F);
            }
        }
        int i10 = N.f33109a;
        if (i10 >= 31 && (x1Var = this.f37843s) != null) {
            c.a(this.f37848x, x1Var);
        }
        this.f37815b0 = this.f37848x.getAudioSessionId();
        A a10 = this.f37828i;
        AudioTrack audioTrack2 = this.f37848x;
        g gVar2 = this.f37846v;
        a10.s(audioTrack2, gVar2.f37863c == 2, gVar2.f37867g, gVar2.f37864d, gVar2.f37868h);
        l0();
        int i11 = this.f37817c0.f31306a;
        if (i11 != 0) {
            this.f37848x.attachAuxEffect(i11);
            this.f37848x.setAuxEffectSendLevel(this.f37817c0.f31307b);
        }
        C2416j c2416j = this.f37819d0;
        if (c2416j != null && i10 >= 23) {
            b.a(this.f37848x, c2416j);
            C2415i c2415i2 = this.f37850z;
            if (c2415i2 != null) {
                c2415i2.i(this.f37819d0.f37974a);
            }
        }
        if (i10 >= 24 && (c2415i = this.f37850z) != null) {
            this.f37786A = new k(this.f37848x, c2415i);
        }
        this.f37800O = true;
        InterfaceC2430y.d dVar = this.f37844t;
        if (dVar != null) {
            dVar.e(this.f37846v.b());
        }
        return true;
    }

    private static boolean X(int i10) {
        return (N.f33109a >= 24 && i10 == -6) || i10 == -32;
    }

    private boolean Y() {
        return this.f37848x != null;
    }

    private static boolean Z(AudioTrack audioTrack) {
        return N.f33109a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private void a0() {
        if (this.f37846v.m()) {
            this.f37827h0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        if (this.f37835l0 >= 300000) {
            this.f37844t.f();
            this.f37835l0 = 0L;
        }
    }

    private void c0() {
        if (this.f37850z != null || this.f37812a == null) {
            return;
        }
        this.f37831j0 = Looper.myLooper();
        C2415i c2415i = new C2415i(this.f37812a, new C2415i.f() { // from class: x0.K
            @Override // p308x0.C2415i.f
            public final void a(C2411e c2411e) {
                this.f37779a.d0(c2411e);
            }
        }, this.f37787B, this.f37819d0);
        this.f37850z = c2415i;
        this.f37849y = c2415i.g();
    }

    private void e0() {
        if (this.f37809X) {
            return;
        }
        this.f37809X = true;
        this.f37828i.g(U());
        if (Z(this.f37848x)) {
            this.f37810Y = false;
        }
        this.f37848x.stop();
        this.f37793H = 0;
    }

    private void f0(long j10) throws Exception {
        ByteBuffer byteBufferD;
        if (!this.f37847w.f()) {
            ByteBuffer byteBuffer = this.f37803R;
            if (byteBuffer == null) {
                byteBuffer = p165m0.b.f31961a;
            }
            s0(byteBuffer, j10);
            return;
        }
        while (!this.f37847w.e()) {
            do {
                byteBufferD = this.f37847w.d();
                if (byteBufferD.hasRemaining()) {
                    s0(byteBufferD, j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f37803R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f37847w.i(this.f37803R);
                    }
                }
            } while (!byteBufferD.hasRemaining());
            return;
        }
    }

    private void g0(AudioTrack audioTrack) {
        if (this.f37836m == null) {
            this.f37836m = new n();
        }
        this.f37836m.a(audioTrack);
    }

    private static void h0(final AudioTrack audioTrack, final C2246g c2246g, final InterfaceC2430y.d dVar, final InterfaceC2430y.a aVar) {
        c2246g.c();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f37783o0) {
            try {
                if (f37784p0 == null) {
                    f37784p0 = N.V0("ExoPlayer:AudioTrackReleaseThread");
                }
                f37785q0++;
                f37784p0.execute(new Runnable() { // from class: x0.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        M.B(audioTrack, dVar, handler, aVar, c2246g);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i0() {
        this.f37794I = 0L;
        this.f37795J = 0L;
        this.f37796K = 0L;
        this.f37797L = 0L;
        this.f37829i0 = false;
        this.f37798M = 0;
        this.f37789D = new j(this.f37790E, 0L, 0L);
        this.f37801P = 0L;
        this.f37788C = null;
        this.f37830j.clear();
        this.f37803R = null;
        this.f37804S = 0;
        this.f37805T = null;
        this.f37809X = false;
        this.f37808W = false;
        this.f37810Y = false;
        this.f37792G = null;
        this.f37793H = 0;
        this.f37820e.n();
        o0();
    }

    private void j0(E e10) {
        j jVar = new j(e10, -9223372036854775807L, -9223372036854775807L);
        if (Y()) {
            this.f37788C = jVar;
        } else {
            this.f37789D = jVar;
        }
    }

    private void k0() {
        if (Y()) {
            try {
                this.f37848x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f37790E.f31040a).setPitch(this.f37790E.f31041b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                q.i("DefaultAudioSink", "Failed to set playback params", e10);
            }
            E e11 = new E(this.f37848x.getPlaybackParams().getSpeed(), this.f37848x.getPlaybackParams().getPitch());
            this.f37790E = e11;
            this.f37828i.t(e11.f31040a);
        }
    }

    private void l0() {
        if (Y()) {
            if (N.f33109a >= 21) {
                m0(this.f37848x, this.f37802Q);
            } else {
                n0(this.f37848x, this.f37802Q);
            }
        }
    }

    private static void m0(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    private static void n0(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    private void o0() {
        p165m0.a aVar = this.f37846v.f37869i;
        this.f37847w = aVar;
        aVar.b();
    }

    private boolean p0() {
        if (this.f37821e0) {
            return false;
        }
        g gVar = this.f37846v;
        return gVar.f37863c == 0 && !q0(gVar.f37861a.f31398D);
    }

    private boolean q0(int i10) {
        return this.f37816c && N.L0(i10);
    }

    private boolean r0() {
        g gVar = this.f37846v;
        return gVar != null && gVar.f37870j && N.f33109a >= 23;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    private void s0(ByteBuffer byteBuffer, long j10) throws Exception {
        M m10;
        ByteBuffer byteBuffer2;
        int iT0;
        InterfaceC2430y.d dVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f37805T;
            boolean z10 = true;
            if (byteBuffer3 != null) {
                AbstractC2240a.a(byteBuffer3 == byteBuffer);
            } else {
                this.f37805T = byteBuffer;
                if (N.f33109a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f37806U;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f37806U = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f37806U, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f37807V = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (N.f33109a < 21) {
                int iC = this.f37828i.c(this.f37796K);
                if (iC > 0) {
                    iT0 = this.f37848x.write(this.f37806U, this.f37807V, Math.min(iRemaining2, iC));
                    if (iT0 > 0) {
                        this.f37807V += iT0;
                        byteBuffer.position(byteBuffer.position() + iT0);
                    }
                } else {
                    iT0 = 0;
                }
                m10 = this;
                byteBuffer2 = byteBuffer;
            } else if (this.f37821e0) {
                AbstractC2240a.g(j10 != -9223372036854775807L);
                if (j10 == Long.MIN_VALUE) {
                    j10 = this.f37823f0;
                } else {
                    this.f37823f0 = j10;
                }
                m10 = this;
                byteBuffer2 = byteBuffer;
                iT0 = m10.u0(this.f37848x, byteBuffer2, iRemaining2, j10);
            } else {
                m10 = this;
                byteBuffer2 = byteBuffer;
                iT0 = t0(m10.f37848x, byteBuffer2, iRemaining2);
            }
            m10.f37825g0 = SystemClock.elapsedRealtime();
            if (iT0 < 0) {
                if (!X(iT0)) {
                    z10 = false;
                } else if (U() <= 0) {
                    if (Z(m10.f37848x)) {
                        a0();
                    } else {
                        z10 = false;
                    }
                }
                InterfaceC2430y.f fVar = new InterfaceC2430y.f(iT0, m10.f37846v.f37861a, z10);
                InterfaceC2430y.d dVar2 = m10.f37844t;
                if (dVar2 != null) {
                    dVar2.c(fVar);
                }
                if (fVar.f38026b) {
                    m10.f37849y = C2411e.f37950c;
                    throw fVar;
                }
                m10.f37839o.b(fVar);
                return;
            }
            m10.f37839o.a();
            if (Z(m10.f37848x)) {
                if (m10.f37797L > 0) {
                    m10.f37829i0 = false;
                }
                if (m10.f37811Z && (dVar = m10.f37844t) != null && iT0 < iRemaining2 && !m10.f37829i0) {
                    dVar.g();
                }
            }
            int i10 = m10.f37846v.f37863c;
            if (i10 == 0) {
                m10.f37796K += (long) iT0;
            }
            if (iT0 == iRemaining2) {
                if (i10 != 0) {
                    AbstractC2240a.g(byteBuffer2 == m10.f37803R);
                    m10.f37797L += ((long) m10.f37798M) * ((long) m10.f37804S);
                }
                m10.f37805T = null;
            }
        }
    }

    private static int t0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    private int u0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (N.f33109a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.f37792G == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f37792G = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f37792G.putInt(1431633921);
        }
        if (this.f37793H == 0) {
            this.f37792G.putInt(4, i10);
            this.f37792G.putLong(8, j10 * 1000);
            this.f37792G.position(0);
            this.f37793H = i10;
        }
        int iRemaining = this.f37792G.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f37792G, iRemaining, 1);
            if (iWrite < 0) {
                this.f37793H = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iT0 = t0(audioTrack, byteBuffer, i10);
        if (iT0 < 0) {
            this.f37793H = 0;
            return iT0;
        }
        this.f37793H -= iT0;
        return iT0;
    }

    @Override // p308x0.InterfaceC2430y
    public void A(boolean z10) {
        this.f37791F = z10;
        j0(r0() ? E.f31037d : this.f37790E);
    }

    @Override // p308x0.InterfaceC2430y
    public boolean a(C2212t c2212t) {
        return z(c2212t) != 0;
    }

    @Override // p308x0.InterfaceC2430y
    public void b(AudioDeviceInfo audioDeviceInfo) {
        this.f37819d0 = audioDeviceInfo == null ? null : new C2416j(audioDeviceInfo);
        C2415i c2415i = this.f37850z;
        if (c2415i != null) {
            c2415i.i(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f37848x;
        if (audioTrack != null) {
            b.a(audioTrack, this.f37819d0);
        }
    }

    @Override // p308x0.InterfaceC2430y
    public boolean c() {
        if (Y()) {
            return this.f37808W && !h();
        }
        return true;
    }

    @Override // p308x0.InterfaceC2430y
    public void d(E e10) {
        this.f37790E = new E(N.o(e10.f31040a, 0.1f, 8.0f), N.o(e10.f31041b, 0.1f, 8.0f));
        if (r0()) {
            k0();
        } else {
            j0(e10);
        }
    }

    public void d0(C2411e c2411e) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f37831j0;
        if (looper == looperMyLooper) {
            if (c2411e.equals(this.f37849y)) {
                return;
            }
            this.f37849y = c2411e;
            InterfaceC2430y.d dVar = this.f37844t;
            if (dVar != null) {
                dVar.i();
                return;
            }
            return;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        throw new IllegalStateException("Current looper (" + (looperMyLooper != null ? looperMyLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
    }

    @Override // p308x0.InterfaceC2430y
    public E e() {
        return this.f37790E;
    }

    @Override // p308x0.InterfaceC2430y
    public void f(float f10) {
        if (this.f37802Q != f10) {
            this.f37802Q = f10;
            l0();
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void flush() {
        k kVar;
        if (Y()) {
            i0();
            if (this.f37828i.i()) {
                this.f37848x.pause();
            }
            if (Z(this.f37848x)) {
                ((n) AbstractC2240a.e(this.f37836m)).b(this.f37848x);
            }
            int i10 = N.f33109a;
            if (i10 < 21 && !this.f37813a0) {
                this.f37815b0 = 0;
            }
            InterfaceC2430y.a aVarB = this.f37846v.b();
            g gVar = this.f37845u;
            if (gVar != null) {
                this.f37846v = gVar;
                this.f37845u = null;
            }
            this.f37828i.q();
            if (i10 >= 24 && (kVar = this.f37786A) != null) {
                kVar.c();
                this.f37786A = null;
            }
            h0(this.f37848x, this.f37826h, this.f37844t, aVarB);
            this.f37848x = null;
        }
        this.f37839o.a();
        this.f37838n.a();
        this.f37833k0 = 0L;
        this.f37835l0 = 0L;
        Handler handler = this.f37837m0;
        if (handler != null) {
            ((Handler) AbstractC2240a.e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void g() {
        this.f37811Z = true;
        if (Y()) {
            this.f37828i.v();
            this.f37848x.play();
        }
    }

    @Override // p308x0.InterfaceC2430y
    public boolean h() {
        if (Y()) {
            return !(N.f33109a >= 29 && this.f37848x.isOffloadedPlayback() && this.f37810Y) && this.f37828i.h(U());
        }
        return false;
    }

    @Override // p308x0.InterfaceC2430y
    public void i(InterfaceC2243d interfaceC2243d) {
        this.f37828i.u(interfaceC2243d);
    }

    @Override // p308x0.InterfaceC2430y
    public void j(int i10) {
        if (this.f37815b0 != i10) {
            this.f37815b0 = i10;
            this.f37813a0 = i10 != 0;
            flush();
        }
    }

    @Override // p308x0.InterfaceC2430y
    public C2417k k(C2212t c2212t) {
        return this.f37827h0 ? C2417k.f37975d : this.f37841q.a(c2212t, this.f37787B);
    }

    @Override // p308x0.InterfaceC2430y
    public void l(int i10) {
        AbstractC2240a.g(N.f33109a >= 29);
        this.f37834l = i10;
    }

    @Override // p308x0.InterfaceC2430y
    public void m() {
        if (this.f37821e0) {
            this.f37821e0 = false;
            flush();
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void n(C2200g c2200g) {
        if (this.f37817c0.equals(c2200g)) {
            return;
        }
        int i10 = c2200g.f31306a;
        float f10 = c2200g.f31307b;
        AudioTrack audioTrack = this.f37848x;
        if (audioTrack != null) {
            if (this.f37817c0.f31306a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f37848x.setAuxEffectSendLevel(f10);
            }
        }
        this.f37817c0 = c2200g;
    }

    @Override // p308x0.InterfaceC2430y
    public void o(x1 x1Var) {
        this.f37843s = x1Var;
    }

    @Override // p308x0.InterfaceC2430y
    public boolean p(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.f37803R;
        AbstractC2240a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f37845u != null) {
            if (!Q()) {
                return false;
            }
            if (this.f37845u.c(this.f37846v)) {
                this.f37846v = this.f37845u;
                this.f37845u = null;
                AudioTrack audioTrack = this.f37848x;
                if (audioTrack != null && Z(audioTrack) && this.f37846v.f37871k) {
                    if (this.f37848x.getPlayState() == 3) {
                        this.f37848x.setOffloadEndOfStream();
                        this.f37828i.a();
                    }
                    AudioTrack audioTrack2 = this.f37848x;
                    C2212t c2212t = this.f37846v.f37861a;
                    audioTrack2.setOffloadDelayPadding(c2212t.f31399E, c2212t.f31400F);
                    this.f37829i0 = true;
                }
            } else {
                e0();
                if (h()) {
                    return false;
                }
                flush();
            }
            L(j10);
        }
        if (!Y()) {
            try {
                if (!W()) {
                    return false;
                }
            } catch (InterfaceC2430y.c e10) {
                if (e10.f38021b) {
                    throw e10;
                }
                this.f37838n.b(e10);
                return false;
            }
        }
        this.f37838n.a();
        if (this.f37800O) {
            this.f37801P = Math.max(0L, j10);
            this.f37799N = false;
            this.f37800O = false;
            if (r0()) {
                k0();
            }
            L(j10);
            if (this.f37811Z) {
                g();
            }
        }
        if (!this.f37828i.k(U())) {
            return false;
        }
        if (this.f37803R == null) {
            AbstractC2240a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.f37846v;
            if (gVar.f37863c != 0 && this.f37798M == 0) {
                int iS = S(gVar.f37867g, byteBuffer);
                this.f37798M = iS;
                if (iS == 0) {
                    return true;
                }
            }
            if (this.f37788C != null) {
                if (!Q()) {
                    return false;
                }
                L(j10);
                this.f37788C = null;
            }
            long jL = this.f37801P + this.f37846v.l(T() - this.f37820e.m());
            if (!this.f37799N && Math.abs(jL - j10) > 200000) {
                InterfaceC2430y.d dVar = this.f37844t;
                if (dVar != null) {
                    dVar.c(new InterfaceC2430y.e(j10, jL));
                }
                this.f37799N = true;
            }
            if (this.f37799N) {
                if (!Q()) {
                    return false;
                }
                long j11 = j10 - jL;
                this.f37801P += j11;
                this.f37799N = false;
                L(j10);
                InterfaceC2430y.d dVar2 = this.f37844t;
                if (dVar2 != null && j11 != 0) {
                    dVar2.j();
                }
            }
            if (this.f37846v.f37863c == 0) {
                this.f37794I += (long) byteBuffer.remaining();
            } else {
                this.f37795J += ((long) this.f37798M) * ((long) i10);
            }
            this.f37803R = byteBuffer;
            this.f37804S = i10;
        }
        f0(j10);
        if (!this.f37803R.hasRemaining()) {
            this.f37803R = null;
            this.f37804S = 0;
            return true;
        }
        if (!this.f37828i.j(U())) {
            return false;
        }
        q.h("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // p308x0.InterfaceC2430y
    public void pause() {
        this.f37811Z = false;
        if (Y()) {
            if (this.f37828i.p() || Z(this.f37848x)) {
                this.f37848x.pause();
            }
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void q() {
        if (!this.f37808W && Y() && Q()) {
            e0();
            this.f37808W = true;
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void r(C2212t c2212t, int i10, int[] iArr) throws InterfaceC2430y.b {
        p165m0.a aVar;
        int i11;
        int i12;
        boolean z10;
        int iIntValue;
        int iIntValue2;
        boolean z11;
        int i13;
        int i14;
        int iA;
        int[] iArr2;
        c0();
        int iN0 = -1;
        if ("audio/raw".equals(c2212t.f31420n)) {
            AbstractC2240a.a(N.M0(c2212t.f31398D));
            iN0 = N.n0(c2212t.f31398D, c2212t.f31396B);
            AbstractC1768x.a aVar2 = new AbstractC1768x.a();
            if (q0(c2212t.f31398D)) {
                aVar2.j(this.f37824g);
            } else {
                aVar2.j(this.f37822f);
                aVar2.i(this.f37814b.b());
            }
            p165m0.a aVar3 = new p165m0.a(aVar2.k());
            if (aVar3.equals(this.f37847w)) {
                aVar3 = this.f37847w;
            }
            this.f37820e.o(c2212t.f31399E, c2212t.f31400F);
            if (N.f33109a < 21 && c2212t.f31396B == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i15 = 0; i15 < 6; i15++) {
                    iArr2[i15] = i15;
                }
            } else {
                iArr2 = iArr;
            }
            this.f37818d.m(iArr2);
            try {
                m0.b.a aVarA = aVar3.a(new m0.b.a(c2212t));
                int i16 = aVarA.f31965c;
                i11 = aVarA.f31963a;
                int iO = N.O(aVarA.f31964b);
                int iN1 = N.n0(i16, aVarA.f31964b);
                i12 = 0;
                iIntValue = i16;
                iIntValue2 = iO;
                z11 = this.f37832k;
                aVar = aVar3;
                i13 = iN1;
                z10 = false;
            } catch (p165m0.b.C0583b e10) {
                throw new InterfaceC2430y.b(e10, c2212t);
            }
        } else {
            aVar = new p165m0.a(AbstractC1768x.w());
            i11 = c2212t.f31397C;
            C2417k c2417kK = this.f37834l != 0 ? k(c2212t) : C2417k.f37975d;
            if (this.f37834l == 0 || !c2417kK.f37976a) {
                Pair pairI = this.f37849y.i(c2212t, this.f37787B);
                if (pairI == null) {
                    throw new InterfaceC2430y.b("Unable to configure passthrough for: " + c2212t, c2212t);
                }
                i12 = 2;
                z10 = false;
                iIntValue = ((Integer) pairI.first).intValue();
                iIntValue2 = ((Integer) pairI.second).intValue();
                z11 = this.f37832k;
            } else {
                int iF = B.f((String) AbstractC2240a.e(c2212t.f31420n), c2212t.f31416j);
                int iO2 = N.O(c2212t.f31396B);
                z10 = c2417kK.f37977b;
                iIntValue = iF;
                iIntValue2 = iO2;
                z11 = true;
                i12 = 1;
            }
            i13 = iN0;
        }
        if (iIntValue == 0) {
            throw new InterfaceC2430y.b("Invalid output encoding (mode=" + i12 + ") for: " + c2212t, c2212t);
        }
        if (iIntValue2 == 0) {
            throw new InterfaceC2430y.b("Invalid output channel config (mode=" + i12 + ") for: " + c2212t, c2212t);
        }
        int i17 = c2212t.f31415i;
        if ("audio/vnd.dts.hd;profile=lbr".equals(c2212t.f31420n) && i17 == -1) {
            i17 = 768000;
        }
        int i18 = i17;
        if (i10 != 0) {
            iA = i10;
            i14 = i11;
        } else {
            i14 = i11;
            iA = this.f37840p.a(R(i11, iIntValue2, iIntValue), iIntValue, i12, i13 != -1 ? i13 : 1, i14, i18, z11 ? 8.0d : 1.0d);
        }
        this.f37827h0 = false;
        boolean z12 = z10;
        int i19 = i12;
        g gVar = new g(c2212t, iN0, i19, i13, i14, iIntValue2, iIntValue, iA, aVar, z11, z12, this.f37821e0);
        if (Y()) {
            this.f37845u = gVar;
        } else {
            this.f37846v = gVar;
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void release() {
        C2415i c2415i = this.f37850z;
        if (c2415i != null) {
            c2415i.j();
        }
    }

    @Override // p308x0.InterfaceC2430y
    public void reset() {
        flush();
        c0 it = this.f37822f.iterator();
        while (it.hasNext()) {
            ((p165m0.b) it.next()).reset();
        }
        c0 it2 = this.f37824g.iterator();
        while (it2.hasNext()) {
            ((p165m0.b) it2.next()).reset();
        }
        p165m0.a aVar = this.f37847w;
        if (aVar != null) {
            aVar.j();
        }
        this.f37811Z = false;
        this.f37827h0 = false;
    }

    @Override // p308x0.InterfaceC2430y
    public void s(C2197d c2197d) {
        if (this.f37787B.equals(c2197d)) {
            return;
        }
        this.f37787B = c2197d;
        if (this.f37821e0) {
            return;
        }
        C2415i c2415i = this.f37850z;
        if (c2415i != null) {
            c2415i.h(c2197d);
        }
        flush();
    }

    @Override // p308x0.InterfaceC2430y
    public void t(InterfaceC2430y.d dVar) {
        this.f37844t = dVar;
    }

    @Override // p308x0.InterfaceC2430y
    public void u(int i10, int i11) {
        g gVar;
        AudioTrack audioTrack = this.f37848x;
        if (audioTrack == null || !Z(audioTrack) || (gVar = this.f37846v) == null || !gVar.f37871k) {
            return;
        }
        this.f37848x.setOffloadDelayPadding(i10, i11);
    }

    @Override // p308x0.InterfaceC2430y
    public long v(boolean z10) {
        if (!Y() || this.f37800O) {
            return Long.MIN_VALUE;
        }
        return N(M(Math.min(this.f37828i.d(z10), this.f37846v.i(U()))));
    }

    @Override // p308x0.InterfaceC2430y
    public void x() {
        this.f37799N = true;
    }

    @Override // p308x0.InterfaceC2430y
    public void y() {
        AbstractC2240a.g(N.f33109a >= 21);
        AbstractC2240a.g(this.f37813a0);
        if (this.f37821e0) {
            return;
        }
        this.f37821e0 = true;
        flush();
    }

    @Override // p308x0.InterfaceC2430y
    public int z(C2212t c2212t) {
        c0();
        if (!"audio/raw".equals(c2212t.f31420n)) {
            return this.f37849y.k(c2212t, this.f37787B) ? 2 : 0;
        }
        if (N.M0(c2212t.f31398D)) {
            int i10 = c2212t.f31398D;
            return (i10 == 2 || (this.f37816c && i10 == 4)) ? 2 : 1;
        }
        q.h("DefaultAudioSink", "Invalid PCM encoding: " + c2212t.f31398D);
        return 0;
    }

    private M(f fVar) {
        Context context = fVar.f37852a;
        this.f37812a = context;
        C2197d c2197d = C2197d.f31288g;
        this.f37787B = c2197d;
        this.f37849y = context != null ? C2411e.e(context, c2197d, null) : fVar.f37853b;
        this.f37814b = fVar.f37854c;
        int i10 = N.f33109a;
        this.f37816c = i10 >= 21 && fVar.f37855d;
        this.f37832k = i10 >= 23 && fVar.f37856e;
        this.f37834l = 0;
        this.f37840p = fVar.f37858g;
        this.f37841q = (d) AbstractC2240a.e(fVar.f37859h);
        C2246g c2246g = new C2246g(InterfaceC2243d.f33130a);
        this.f37826h = c2246g;
        c2246g.e();
        this.f37828i = new A(new m());
        B b10 = new B();
        this.f37818d = b10;
        a0 a0Var = new a0();
        this.f37820e = a0Var;
        this.f37822f = AbstractC1768x.z(new p165m0.g(), b10, a0Var);
        this.f37824g = AbstractC1768x.x(new Z());
        this.f37802Q = 1.0f;
        this.f37815b0 = 0;
        this.f37817c0 = new C2200g(0, 0.0f);
        E e10 = E.f31037d;
        this.f37789D = new j(e10, 0L, 0L);
        this.f37790E = e10;
        this.f37791F = false;
        this.f37830j = new ArrayDeque();
        this.f37838n = new l(100L);
        this.f37839o = new l(100L);
        this.f37842r = fVar.f37860i;
    }
}
