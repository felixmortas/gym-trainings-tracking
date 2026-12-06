package p295w0;

import A0.C0676h;
import A0.InterfaceC0681m;
import E0.l;
import E0.t;
import J0.B;
import J0.C0807y;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.exoplayer.C1221h;
import com.facebook.react.uimanager.Spacing;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.c0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p152l0.C;
import p152l0.C2208o;
import p152l0.C2212t;
import p152l0.D;
import p152l0.F;
import p152l0.K;
import p152l0.O;
import p152l0.T;
import p152l0.x;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.v;
import p230r0.p;
import p230r0.s;
import p230r0.u;
import p282v0.k;
import p308x0.InterfaceC2430y;

/* JADX INFO: loaded from: classes.dex */
public final class v1 implements InterfaceC2335b, w1.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f37382A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1 f37384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PlaybackSession f37385c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f37391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PlaybackMetrics.Builder f37392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f37393k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private D f37396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f37397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f37398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f37399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C2212t f37400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C2212t f37401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C2212t f37402t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f37403u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f37404v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f37405w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f37406x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f37407y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f37408z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final K.c f37387e = new K.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K.b f37388f = new K.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f37390h = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f37389g = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f37386d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f37394l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f37395m = 0;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37410b;

        public a(int i10, int i11) {
            this.f37409a = i10;
            this.f37410b = i11;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2212t f37411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f37413c;

        public b(C2212t c2212t, int i10, String str) {
            this.f37411a = c2212t;
            this.f37412b = i10;
            this.f37413c = str;
        }
    }

    private v1(Context context, PlaybackSession playbackSession) {
        this.f37383a = context.getApplicationContext();
        this.f37385c = playbackSession;
        C2371t0 c2371t0 = new C2371t0();
        this.f37384b = c2371t0;
        c2371t0.e(this);
    }

    private static C2208o A0(AbstractC1768x abstractC1768x) {
        C2208o c2208o;
        c0 it = abstractC1768x.iterator();
        while (it.hasNext()) {
            O.a aVar = (O.a) it.next();
            for (int i10 = 0; i10 < aVar.f31237a; i10++) {
                if (aVar.h(i10) && (c2208o = aVar.b(i10).f31424r) != null) {
                    return c2208o;
                }
            }
        }
        return null;
    }

    private static int B0(C2208o c2208o) {
        for (int i10 = 0; i10 < c2208o.f31352d; i10++) {
            UUID uuid = c2208o.w(i10).f31354b;
            if (uuid.equals(AbstractC2202i.f31312d)) {
                return 3;
            }
            if (uuid.equals(AbstractC2202i.f31313e)) {
                return 2;
            }
            if (uuid.equals(AbstractC2202i.f31311c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a C0(D d10, Context context, boolean z10) {
        int i10;
        boolean z11;
        if (d10.f31034a == 1001) {
            return new a(20, 0);
        }
        if (d10 instanceof C1221h) {
            C1221h c1221h = (C1221h) d10;
            z11 = c1221h.f14713j == 1;
            i10 = c1221h.f14717n;
        } else {
            i10 = 0;
            z11 = false;
        }
        Throwable th = (Throwable) AbstractC2240a.e(d10.getCause());
        if (!(th instanceof IOException)) {
            if (z11 && (i10 == 0 || i10 == 1)) {
                return new a(35, 0);
            }
            if (z11 && i10 == 3) {
                return new a(15, 0);
            }
            if (z11 && i10 == 2) {
                return new a(23, 0);
            }
            if (th instanceof t.d) {
                return new a(13, N.e0(((t.d) th).f1843d));
            }
            if (th instanceof l) {
                return new a(14, ((l) th).f1759c);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof InterfaceC2430y.c) {
                return new a(17, ((InterfaceC2430y.c) th).f38020a);
            }
            if (th instanceof InterfaceC2430y.f) {
                return new a(18, ((InterfaceC2430y.f) th).f38025a);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(z0(errorCode), errorCode);
        }
        if (th instanceof u) {
            return new a(5, ((u) th).f35000d);
        }
        if ((th instanceof p230r0.t) || (th instanceof C)) {
            return new a(z10 ? 10 : 11, 0);
        }
        boolean z12 = th instanceof s;
        if (z12 || (th instanceof r0.D.a)) {
            if (v.d(context).f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z12 && ((s) th).f34998c == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (d10.f31034a == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof InterfaceC0681m.a)) {
            if (!(th instanceof p.c) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) AbstractC2240a.e(th.getCause())).getCause();
            return (N.f33109a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) AbstractC2240a.e(th.getCause());
        int i11 = N.f33109a;
        if (i11 >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
            int iE0 = N.e0(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(z0(iE0), iE0);
        }
        if (i11 >= 23 && (th2 instanceof MediaDrmResetException)) {
            return new a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th2 instanceof A0.N) {
            return new a(23, 0);
        }
        return th2 instanceof C0676h.e ? new a(28, 0) : new a(30, 0);
    }

    private static Pair D0(String str) {
        String[] strArrR1 = N.r1(str, "-");
        return Pair.create(strArrR1[0], strArrR1.length >= 2 ? strArrR1[1] : null);
    }

    private static int F0(Context context) {
        switch (v.d(context).f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case Spacing.BLOCK /* 9 */:
                return 8;
            case Spacing.BLOCK_END /* 10 */:
                return 7;
        }
    }

    private static int G0(x xVar) {
        x.h hVar = xVar.f31494b;
        if (hVar == null) {
            return 0;
        }
        int iG0 = N.G0(hVar.f31587a, hVar.f31588b);
        if (iG0 == 0) {
            return 3;
        }
        if (iG0 != 1) {
            return iG0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int H0(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void I0(InterfaceC2335b.C0649b c0649b) {
        for (int i10 = 0; i10 < c0649b.d(); i10++) {
            int iB = c0649b.b(i10);
            InterfaceC2335b.a aVarC = c0649b.c(iB);
            if (iB == 0) {
                this.f37384b.b(aVarC);
            } else if (iB == 11) {
                this.f37384b.f(aVarC, this.f37393k);
            } else {
                this.f37384b.g(aVarC);
            }
        }
    }

    private void J0(long j10) {
        int iF0 = F0(this.f37383a);
        if (iF0 != this.f37395m) {
            this.f37395m = iF0;
            this.f37385c.reportNetworkEvent(F0.a().setNetworkType(iF0).setTimeSinceCreatedMillis(j10 - this.f37386d).build());
        }
    }

    private void K0(long j10) {
        D d10 = this.f37396n;
        if (d10 == null) {
            return;
        }
        a aVarC0 = C0(d10, this.f37383a, this.f37404v == 4);
        this.f37385c.reportPlaybackErrorEvent(b1.a().setTimeSinceCreatedMillis(j10 - this.f37386d).setErrorCode(aVarC0.f37409a).setSubErrorCode(aVarC0.f37410b).setException(d10).build());
        this.f37382A = true;
        this.f37396n = null;
    }

    private void L0(F f10, InterfaceC2335b.C0649b c0649b, long j10) {
        if (f10.c0() != 2) {
            this.f37403u = false;
        }
        if (f10.r() == null) {
            this.f37405w = false;
        } else if (c0649b.a(10)) {
            this.f37405w = true;
        }
        int iT0 = T0(f10);
        if (this.f37394l != iT0) {
            this.f37394l = iT0;
            this.f37382A = true;
            this.f37385c.reportPlaybackStateEvent(m1.a().setState(this.f37394l).setTimeSinceCreatedMillis(j10 - this.f37386d).build());
        }
    }

    private void M0(F f10, InterfaceC2335b.C0649b c0649b, long j10) {
        if (c0649b.a(2)) {
            O oU = f10.u();
            boolean zC = oU.c(2);
            boolean zC2 = oU.c(1);
            boolean zC3 = oU.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    R0(j10, null, 0);
                }
                if (!zC2) {
                    N0(j10, null, 0);
                }
                if (!zC3) {
                    P0(j10, null, 0);
                }
            }
        }
        if (w0(this.f37397o)) {
            b bVar = this.f37397o;
            C2212t c2212t = bVar.f37411a;
            if (c2212t.f31427u != -1) {
                R0(j10, c2212t, bVar.f37412b);
                this.f37397o = null;
            }
        }
        if (w0(this.f37398p)) {
            b bVar2 = this.f37398p;
            N0(j10, bVar2.f37411a, bVar2.f37412b);
            this.f37398p = null;
        }
        if (w0(this.f37399q)) {
            b bVar3 = this.f37399q;
            P0(j10, bVar3.f37411a, bVar3.f37412b);
            this.f37399q = null;
        }
    }

    private void N0(long j10, C2212t c2212t, int i10) {
        if (N.c(this.f37401s, c2212t)) {
            return;
        }
        if (this.f37401s == null && i10 == 0) {
            i10 = 1;
        }
        this.f37401s = c2212t;
        S0(0, j10, c2212t, i10);
    }

    private void O0(F f10, InterfaceC2335b.C0649b c0649b) {
        C2208o c2208oA0;
        if (c0649b.a(0)) {
            InterfaceC2335b.a aVarC = c0649b.c(0);
            if (this.f37392j != null) {
                Q0(aVarC.f37260b, aVarC.f37262d);
            }
        }
        if (c0649b.a(2) && this.f37392j != null && (c2208oA0 = A0(f10.u().a())) != null) {
            N0.a(N.i(this.f37392j)).setDrmType(B0(c2208oA0));
        }
        if (c0649b.a(1011)) {
            this.f37408z++;
        }
    }

    private void P0(long j10, C2212t c2212t, int i10) {
        if (N.c(this.f37402t, c2212t)) {
            return;
        }
        if (this.f37402t == null && i10 == 0) {
            i10 = 1;
        }
        this.f37402t = c2212t;
        S0(2, j10, c2212t, i10);
    }

    private void Q0(K k10, J0.D.b bVar) {
        int iB;
        PlaybackMetrics.Builder builder = this.f37392j;
        if (bVar == null || (iB = k10.b(bVar.f3729a)) == -1) {
            return;
        }
        k10.f(iB, this.f37388f);
        k10.n(this.f37388f.f31083c, this.f37387e);
        builder.setStreamType(G0(this.f37387e.f31106c));
        K.c cVar = this.f37387e;
        if (cVar.f31116m != -9223372036854775807L && !cVar.f31114k && !cVar.f31112i && !cVar.f()) {
            builder.setMediaDurationMillis(this.f37387e.d());
        }
        builder.setPlaybackType(this.f37387e.f() ? 2 : 1);
        this.f37382A = true;
    }

    private void R0(long j10, C2212t c2212t, int i10) {
        if (N.c(this.f37400r, c2212t)) {
            return;
        }
        if (this.f37400r == null && i10 == 0) {
            i10 = 1;
        }
        this.f37400r = c2212t;
        S0(1, j10, c2212t, i10);
    }

    private void S0(int i10, long j10, C2212t c2212t, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = AbstractC2373u0.a(i10).setTimeSinceCreatedMillis(j10 - this.f37386d);
        if (c2212t != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(H0(i11));
            String str = c2212t.f31419m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c2212t.f31420n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c2212t.f31416j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = c2212t.f31415i;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = c2212t.f31426t;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = c2212t.f31427u;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = c2212t.f31396B;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = c2212t.f31397C;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = c2212t.f31410d;
            if (str4 != null) {
                Pair pairD0 = D0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairD0.first);
                Object obj = pairD0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = c2212t.f31428v;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f37382A = true;
        this.f37385c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    private int T0(F f10) {
        int iC0 = f10.c0();
        if (this.f37403u) {
            return 5;
        }
        if (this.f37405w) {
            return 13;
        }
        if (iC0 == 4) {
            return 11;
        }
        if (iC0 == 2) {
            int i10 = this.f37394l;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                return 2;
            }
            if (f10.L()) {
                return f10.A() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iC0 == 3) {
            if (f10.L()) {
                return f10.A() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iC0 != 1 || this.f37394l == 0) {
            return this.f37394l;
        }
        return 12;
    }

    private boolean w0(b bVar) {
        return bVar != null && bVar.f37413c.equals(this.f37384b.a());
    }

    public static v1 x0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = q1.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new v1(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void y0() {
        PlaybackMetrics.Builder builder = this.f37392j;
        if (builder != null && this.f37382A) {
            builder.setAudioUnderrunCount(this.f37408z);
            this.f37392j.setVideoFramesDropped(this.f37406x);
            this.f37392j.setVideoFramesPlayed(this.f37407y);
            Long l10 = (Long) this.f37389g.get(this.f37391i);
            this.f37392j.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.f37390h.get(this.f37391i);
            this.f37392j.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f37392j.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            this.f37385c.reportPlaybackMetrics(this.f37392j.build());
        }
        this.f37392j = null;
        this.f37391i = null;
        this.f37408z = 0;
        this.f37406x = 0;
        this.f37407y = 0;
        this.f37400r = null;
        this.f37401s = null;
        this.f37402t = null;
        this.f37382A = false;
    }

    private static int z0(int i10) {
        switch (N.d0(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    public LogSessionId E0() {
        return this.f37385c.getSessionId();
    }

    @Override // p295w0.InterfaceC2335b
    public void K(F f10, InterfaceC2335b.C0649b c0649b) {
        if (c0649b.d() == 0) {
            return;
        }
        I0(c0649b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        O0(f10, c0649b);
        K0(jElapsedRealtime);
        M0(f10, c0649b, jElapsedRealtime);
        J0(jElapsedRealtime);
        L0(f10, c0649b, jElapsedRealtime);
        if (c0649b.a(1028)) {
            this.f37384b.c(c0649b.c(1028));
        }
    }

    @Override // p295w0.InterfaceC2335b
    public void R(InterfaceC2335b.a aVar, B b10) {
        if (aVar.f37262d == null) {
            return;
        }
        b bVar = new b((C2212t) AbstractC2240a.e(b10.f3723c), b10.f3724d, this.f37384b.d(aVar.f37260b, (J0.D.b) AbstractC2240a.e(aVar.f37262d)));
        int i10 = b10.f3722b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f37398p = bVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f37399q = bVar;
                return;
            }
        }
        this.f37397o = bVar;
    }

    @Override // p295w0.InterfaceC2335b
    public void S(InterfaceC2335b.a aVar, int i10, long j10, long j11) {
        J0.D.b bVar = aVar.f37262d;
        if (bVar != null) {
            String strD = this.f37384b.d(aVar.f37260b, (J0.D.b) AbstractC2240a.e(bVar));
            Long l10 = (Long) this.f37390h.get(strD);
            Long l11 = (Long) this.f37389g.get(strD);
            this.f37390h.put(strD, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f37389g.put(strD, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // p295w0.InterfaceC2335b
    public void a(InterfaceC2335b.a aVar, k kVar) {
        this.f37406x += kVar.f36318g;
        this.f37407y += kVar.f36316e;
    }

    @Override // p295w0.InterfaceC2335b
    public void b(InterfaceC2335b.a aVar, C0807y c0807y, B b10, IOException iOException, boolean z10) {
        this.f37404v = b10.f3721a;
    }

    @Override // w0.w1.a
    public void h0(InterfaceC2335b.a aVar, String str, boolean z10) {
        J0.D.b bVar = aVar.f37262d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f37391i)) {
            y0();
        }
        this.f37389g.remove(str);
        this.f37390h.remove(str);
    }

    @Override // w0.w1.a
    public void k(InterfaceC2335b.a aVar, String str) {
        J0.D.b bVar = aVar.f37262d;
        if (bVar == null || !bVar.b()) {
            y0();
            this.f37391i = str;
            this.f37392j = Q0.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.1");
            Q0(aVar.f37260b, aVar.f37262d);
        }
    }

    @Override // p295w0.InterfaceC2335b
    public void n0(InterfaceC2335b.a aVar, F.e eVar, F.e eVar2, int i10) {
        if (i10 == 1) {
            this.f37403u = true;
        }
        this.f37393k = i10;
    }

    @Override // p295w0.InterfaceC2335b
    public void s0(InterfaceC2335b.a aVar, D d10) {
        this.f37396n = d10;
    }

    @Override // p295w0.InterfaceC2335b
    public void x(InterfaceC2335b.a aVar, T t10) {
        b bVar = this.f37397o;
        if (bVar != null) {
            C2212t c2212t = bVar.f37411a;
            if (c2212t.f31427u == -1) {
                this.f37397o = new b(c2212t.a().v0(t10.f31248a).Y(t10.f31249b).K(), bVar.f37412b, bVar.f37413c);
            }
        }
    }

    @Override // w0.w1.a
    public void Z(InterfaceC2335b.a aVar, String str) {
    }

    @Override // w0.w1.a
    public void D(InterfaceC2335b.a aVar, String str, String str2) {
    }
}
