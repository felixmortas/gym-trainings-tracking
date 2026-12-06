package P0;

import J0.B;
import J0.C0807y;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amazon.a.a.o.b.f;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.common.collect.AbstractC1768x;
import io.sentry.protocol.SentryThread;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import p152l0.A;
import p152l0.C2197d;
import p152l0.C2212t;
import p152l0.D;
import p152l0.E;
import p152l0.F;
import p152l0.K;
import p152l0.O;
import p152l0.T;
import p152l0.x;
import p191o0.N;
import p191o0.q;
import p282v0.k;
import p282v0.l;
import p295w0.InterfaceC2335b;
import p308x0.InterfaceC2430y;

/* JADX INFO: loaded from: classes.dex */
public class a implements InterfaceC2335b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final NumberFormat f5627e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K.c f5629b = new K.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K.b f5630c = new K.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f5631d = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f5627e = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public a(String str) {
        this.f5628a = str;
    }

    private static String A0(int i10) {
        if (i10 == 1) {
            return "IDLE";
        }
        if (i10 == 2) {
            return "BUFFERING";
        }
        if (i10 != 3) {
            return i10 != 4 ? "?" : "ENDED";
        }
        return "READY";
    }

    private static String B0(long j10) {
        return j10 == -9223372036854775807L ? "?" : f5627e.format(j10 / 1000.0f);
    }

    private static String C0(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    private static String D(int i10) {
        switch (i10) {
            case 0:
                return "AUTO_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "SKIP";
            case 4:
                return "REMOVE";
            case 5:
                return "INTERNAL";
            case 6:
                return "SILENCE_SKIP";
            default:
                return "?";
        }
    }

    private static String D0(boolean z10) {
        return z10 ? "[X]" : "[ ]";
    }

    private void F0(InterfaceC2335b.a aVar, String str) {
        E0(Z(aVar, str, null, null));
    }

    private void G0(InterfaceC2335b.a aVar, String str, String str2) {
        E0(Z(aVar, str, str2, null));
    }

    private void I0(InterfaceC2335b.a aVar, String str, String str2, Throwable th) {
        H0(Z(aVar, str, str2, th));
    }

    private void J0(InterfaceC2335b.a aVar, String str, Throwable th) {
        H0(Z(aVar, str, null, th));
    }

    private void K0(InterfaceC2335b.a aVar, String str, Exception exc) {
        I0(aVar, "internalError", str, exc);
    }

    private void L0(A a10, String str) {
        for (int i10 = 0; i10 < a10.w(); i10++) {
            E0(str + a10.v(i10));
        }
    }

    private String Z(InterfaceC2335b.a aVar, String str, String str2, Throwable th) {
        String str3 = str + " [" + h0(aVar);
        if (th instanceof D) {
            str3 = str3 + ", errorCode=" + ((D) th).a();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String strE = q.e(th);
        if (!TextUtils.isEmpty(strE)) {
            str3 = str3 + "\n  " + strE.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\n  ") + '\n';
        }
        return str3 + "]";
    }

    private String h0(InterfaceC2335b.a aVar) {
        String str = "window=" + aVar.f37261c;
        if (aVar.f37262d != null) {
            str = str + ", period=" + aVar.f37260b.b(aVar.f37262d.f3729a);
            if (aVar.f37262d.b()) {
                str = (str + ", adGroup=" + aVar.f37262d.f3730b) + ", ad=" + aVar.f37262d.f3731c;
            }
        }
        return "eventTime=" + B0(aVar.f37259a - this.f5631d) + ", mediaPos=" + B0(aVar.f37263e) + ", " + str;
    }

    private static String k(InterfaceC2430y.a aVar) {
        return aVar.f38013a + f.f17904a + aVar.f38015c + f.f17904a + aVar.f38014b + f.f17904a + aVar.f38016d + f.f17904a + aVar.f38017e + f.f17904a + aVar.f38018f;
    }

    private static String w0(int i10) {
        if (i10 == 0) {
            return "REPEAT";
        }
        if (i10 == 1) {
            return "AUTO";
        }
        if (i10 != 2) {
            return i10 != 3 ? "?" : "PLAYLIST_CHANGED";
        }
        return "SEEK";
    }

    private static String x0(int i10) {
        if (i10 == 1) {
            return "USER_REQUEST";
        }
        if (i10 == 2) {
            return "AUDIO_FOCUS_LOSS";
        }
        if (i10 == 3) {
            return "AUDIO_BECOMING_NOISY";
        }
        if (i10 != 4) {
            return i10 != 5 ? "?" : "END_OF_MEDIA_ITEM";
        }
        return "REMOTE";
    }

    private static String y0(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        return "NONE";
    }

    private static String z0(int i10) {
        if (i10 == 0) {
            return "OFF";
        }
        if (i10 != 1) {
            return i10 != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    @Override // p295w0.InterfaceC2335b
    public void B(InterfaceC2335b.a aVar, C2212t c2212t, l lVar) {
        G0(aVar, "videoInputFormat", C2212t.g(c2212t));
    }

    @Override // p295w0.InterfaceC2335b
    public void E(InterfaceC2335b.a aVar, boolean z10) {
        G0(aVar, "loading", Boolean.toString(z10));
    }

    protected void E0(String str) {
        q.b(this.f5628a, str);
    }

    @Override // p295w0.InterfaceC2335b
    public void F(InterfaceC2335b.a aVar, k kVar) {
        F0(aVar, "audioDisabled");
    }

    @Override // p295w0.InterfaceC2335b
    public void G(InterfaceC2335b.a aVar, String str, long j10, long j11) {
        G0(aVar, "videoDecoderInitialized", str);
    }

    protected void H0(String str) {
        q.c(this.f5628a, str);
    }

    @Override // p295w0.InterfaceC2335b
    public void N(InterfaceC2335b.a aVar, String str) {
        G0(aVar, "audioDecoderReleased", str);
    }

    @Override // p295w0.InterfaceC2335b
    public void R(InterfaceC2335b.a aVar, B b10) {
        G0(aVar, "downstreamFormat", C2212t.g(b10.f3723c));
    }

    @Override // p295w0.InterfaceC2335b
    public void U(InterfaceC2335b.a aVar, E e10) {
        G0(aVar, "playbackParameters", e10.toString());
    }

    @Override // p295w0.InterfaceC2335b
    public void W(InterfaceC2335b.a aVar, int i10) {
        G0(aVar, "playbackSuppressionReason", y0(i10));
    }

    @Override // p295w0.InterfaceC2335b
    public void X(InterfaceC2335b.a aVar, String str) {
        G0(aVar, "videoDecoderReleased", str);
    }

    @Override // p295w0.InterfaceC2335b
    public void Y(InterfaceC2335b.a aVar, int i10) {
        G0(aVar, "repeatMode", z0(i10));
    }

    @Override // p295w0.InterfaceC2335b
    public void a(InterfaceC2335b.a aVar, k kVar) {
        F0(aVar, "videoDisabled");
    }

    @Override // p295w0.InterfaceC2335b
    public void a0(InterfaceC2335b.a aVar, k kVar) {
        F0(aVar, "audioEnabled");
    }

    @Override // p295w0.InterfaceC2335b
    public void b(InterfaceC2335b.a aVar, C0807y c0807y, B b10, IOException iOException, boolean z10) {
        K0(aVar, "loadError", iOException);
    }

    @Override // p295w0.InterfaceC2335b
    public void b0(InterfaceC2335b.a aVar, boolean z10) {
        G0(aVar, "shuffleModeEnabled", Boolean.toString(z10));
    }

    @Override // p295w0.InterfaceC2335b
    public void c(InterfaceC2335b.a aVar, Object obj, long j10) {
        G0(aVar, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // p295w0.InterfaceC2335b
    public void c0(InterfaceC2335b.a aVar, int i10) {
        G0(aVar, SentryThread.JsonKeys.STATE, A0(i10));
    }

    @Override // p295w0.InterfaceC2335b
    public void d(InterfaceC2335b.a aVar, boolean z10) {
        G0(aVar, "skipSilenceEnabled", Boolean.toString(z10));
    }

    @Override // p295w0.InterfaceC2335b
    public void e0(InterfaceC2335b.a aVar, C2212t c2212t, l lVar) {
        G0(aVar, "audioInputFormat", C2212t.g(c2212t));
    }

    @Override // p295w0.InterfaceC2335b
    public void f0(InterfaceC2335b.a aVar, String str, long j10, long j11) {
        G0(aVar, "audioDecoderInitialized", str);
    }

    @Override // p295w0.InterfaceC2335b
    public void g(InterfaceC2335b.a aVar, B b10) {
        G0(aVar, "upstreamDiscarded", C2212t.g(b10.f3723c));
    }

    @Override // p295w0.InterfaceC2335b
    public void g0(InterfaceC2335b.a aVar) {
        F0(aVar, "drmKeysLoaded");
    }

    @Override // p295w0.InterfaceC2335b
    public void h(InterfaceC2335b.a aVar, boolean z10) {
        G0(aVar, "isPlaying", Boolean.toString(z10));
    }

    @Override // p295w0.InterfaceC2335b
    public void i(InterfaceC2335b.a aVar, k kVar) {
        F0(aVar, "videoEnabled");
    }

    @Override // p295w0.InterfaceC2335b
    public void i0(InterfaceC2335b.a aVar, int i10, long j10) {
        G0(aVar, "droppedFrames", Integer.toString(i10));
    }

    @Override // p295w0.InterfaceC2335b
    public void j(InterfaceC2335b.a aVar, InterfaceC2430y.a aVar2) {
        G0(aVar, "audioTrackInit", k(aVar2));
    }

    @Override // p295w0.InterfaceC2335b
    public void j0(InterfaceC2335b.a aVar, boolean z10, int i10) {
        G0(aVar, "playWhenReady", z10 + ", " + x0(i10));
    }

    @Override // p295w0.InterfaceC2335b
    public void k0(InterfaceC2335b.a aVar, int i10, long j10, long j11) {
        I0(aVar, "audioTrackUnderrun", i10 + ", " + j10 + ", " + j11, null);
    }

    @Override // p295w0.InterfaceC2335b
    public void l(InterfaceC2335b.a aVar, int i10, int i11) {
        G0(aVar, "surfaceSize", i10 + ", " + i11);
    }

    @Override // p295w0.InterfaceC2335b
    public void l0(InterfaceC2335b.a aVar, x xVar, int i10) {
        E0("mediaItem [" + h0(aVar) + ", reason=" + w0(i10) + "]");
    }

    @Override // p295w0.InterfaceC2335b
    public void m(InterfaceC2335b.a aVar, InterfaceC2430y.a aVar2) {
        G0(aVar, "audioTrackReleased", k(aVar2));
    }

    @Override // p295w0.InterfaceC2335b
    public void m0(InterfaceC2335b.a aVar) {
        F0(aVar, "drmSessionReleased");
    }

    @Override // p295w0.InterfaceC2335b
    public void n(InterfaceC2335b.a aVar, float f10) {
        G0(aVar, "volume", Float.toString(f10));
    }

    @Override // p295w0.InterfaceC2335b
    public void n0(InterfaceC2335b.a aVar, F.e eVar, F.e eVar2, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("reason=");
        sb2.append(D(i10));
        sb2.append(", PositionInfo:old [");
        sb2.append("mediaItem=");
        sb2.append(eVar.f31058c);
        sb2.append(", period=");
        sb2.append(eVar.f31061f);
        sb2.append(", pos=");
        sb2.append(eVar.f31062g);
        if (eVar.f31064i != -1) {
            sb2.append(", contentPos=");
            sb2.append(eVar.f31063h);
            sb2.append(", adGroup=");
            sb2.append(eVar.f31064i);
            sb2.append(", ad=");
            sb2.append(eVar.f31065j);
        }
        sb2.append("], PositionInfo:new [");
        sb2.append("mediaItem=");
        sb2.append(eVar2.f31058c);
        sb2.append(", period=");
        sb2.append(eVar2.f31061f);
        sb2.append(", pos=");
        sb2.append(eVar2.f31062g);
        if (eVar2.f31064i != -1) {
            sb2.append(", contentPos=");
            sb2.append(eVar2.f31063h);
            sb2.append(", adGroup=");
            sb2.append(eVar2.f31064i);
            sb2.append(", ad=");
            sb2.append(eVar2.f31065j);
        }
        sb2.append("]");
        G0(aVar, "positionDiscontinuity", sb2.toString());
    }

    @Override // p295w0.InterfaceC2335b
    public void o0(InterfaceC2335b.a aVar, C2197d c2197d) {
        G0(aVar, "audioAttributes", c2197d.f31294a + f.f17904a + c2197d.f31295b + f.f17904a + c2197d.f31296c + f.f17904a + c2197d.f31297d);
    }

    @Override // p295w0.InterfaceC2335b
    public void q0(InterfaceC2335b.a aVar) {
        F0(aVar, "drmKeysRestored");
    }

    @Override // p295w0.InterfaceC2335b
    public void r0(InterfaceC2335b.a aVar, int i10) {
        int i11 = aVar.f37260b.i();
        int iP = aVar.f37260b.p();
        E0("timeline [" + h0(aVar) + ", periodCount=" + i11 + ", windowCount=" + iP + ", reason=" + C0(i10));
        for (int i12 = 0; i12 < Math.min(i11, 3); i12++) {
            aVar.f37260b.f(i12, this.f5630c);
            E0("  period [" + B0(this.f5630c.j()) + "]");
        }
        if (i11 > 3) {
            E0("  ...");
        }
        for (int i13 = 0; i13 < Math.min(iP, 3); i13++) {
            aVar.f37260b.n(i13, this.f5629b);
            E0("  window [" + B0(this.f5629b.d()) + ", seekable=" + this.f5629b.f31111h + ", dynamic=" + this.f5629b.f31112i + "]");
        }
        if (iP > 3) {
            E0("  ...");
        }
        E0("]");
    }

    @Override // p295w0.InterfaceC2335b
    public void s0(InterfaceC2335b.a aVar, D d10) {
        J0(aVar, "playerFailed", d10);
    }

    @Override // p295w0.InterfaceC2335b
    public void t(InterfaceC2335b.a aVar) {
        F0(aVar, "drmKeysRemoved");
    }

    @Override // p295w0.InterfaceC2335b
    public void t0(InterfaceC2335b.a aVar, A a10) {
        E0("metadata [" + h0(aVar));
        L0(a10, "  ");
        E0("]");
    }

    @Override // p295w0.InterfaceC2335b
    public void u(InterfaceC2335b.a aVar, Exception exc) {
        K0(aVar, "drmSessionManagerError", exc);
    }

    @Override // p295w0.InterfaceC2335b
    public void v(InterfaceC2335b.a aVar, int i10) {
        G0(aVar, "drmSessionAcquired", "state=" + i10);
    }

    @Override // p295w0.InterfaceC2335b
    public void x(InterfaceC2335b.a aVar, T t10) {
        G0(aVar, "videoSize", t10.f31248a + ", " + t10.f31249b);
    }

    @Override // p295w0.InterfaceC2335b
    public void z(InterfaceC2335b.a aVar, O o10) {
        A a10;
        E0("tracks [" + h0(aVar));
        AbstractC1768x abstractC1768xA = o10.a();
        for (int i10 = 0; i10 < abstractC1768xA.size(); i10++) {
            O.a aVar2 = (O.a) abstractC1768xA.get(i10);
            E0("  group [");
            for (int i11 = 0; i11 < aVar2.f31237a; i11++) {
                E0("    " + D0(aVar2.h(i11)) + " Track:" + i11 + ", " + C2212t.g(aVar2.b(i11)) + ", supported=" + N.f0(aVar2.c(i11)));
            }
            E0("  ]");
        }
        boolean z10 = false;
        for (int i12 = 0; !z10 && i12 < abstractC1768xA.size(); i12++) {
            O.a aVar3 = (O.a) abstractC1768xA.get(i12);
            for (int i13 = 0; !z10 && i13 < aVar3.f31237a; i13++) {
                if (aVar3.h(i13) && (a10 = aVar3.b(i13).f31417k) != null && a10.w() > 0) {
                    E0("  Metadata [");
                    L0(a10, "    ");
                    E0("  ]");
                    z10 = true;
                }
            }
        }
        E0("]");
    }

    @Override // p295w0.InterfaceC2335b
    public void O(InterfaceC2335b.a aVar, C0807y c0807y, B b10) {
    }

    @Override // p295w0.InterfaceC2335b
    public void s(InterfaceC2335b.a aVar, C0807y c0807y, B b10) {
    }

    @Override // p295w0.InterfaceC2335b
    public void w(InterfaceC2335b.a aVar, C0807y c0807y, B b10) {
    }

    @Override // p295w0.InterfaceC2335b
    public void S(InterfaceC2335b.a aVar, int i10, long j10, long j11) {
    }
}
