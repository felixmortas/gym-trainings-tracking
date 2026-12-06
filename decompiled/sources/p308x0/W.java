package p308x0;

import E0.F;
import E0.j;
import E0.m;
import E0.t;
import E0.w;
import S0.S;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.media3.exoplayer.C1221h;
import androidx.media3.exoplayer.t0;
import androidx.media3.exoplayer.u0;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import p152l0.B;
import p152l0.C2197d;
import p152l0.C2200g;
import p152l0.C2212t;
import p152l0.E;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;
import p269u0.f;
import p282v0.A;
import p282v0.C;
import p282v0.l;

/* JADX INFO: loaded from: classes.dex */
public class W extends t implements C {

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private final Context f37907O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private final InterfaceC2429x.a f37908P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private final InterfaceC2430y f37909Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f37910R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f37911S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private boolean f37912T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private C2212t f37913U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private C2212t f37914V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private long f37915W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private boolean f37916X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f37917Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private boolean f37918Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f37919a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f37920b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private long f37921c1;

    private static final class b {
        public static void a(InterfaceC2430y interfaceC2430y, Object obj) {
            interfaceC2430y.b((AudioDeviceInfo) obj);
        }
    }

    private final class c implements InterfaceC2430y.d {
        private c() {
        }

        @Override // p308x0.InterfaceC2430y.d
        public void a(long j10) {
            W.this.f37908P0.v(j10);
        }

        @Override // p308x0.InterfaceC2430y.d
        public void b(boolean z10) {
            W.this.f37908P0.w(z10);
        }

        @Override // p308x0.InterfaceC2430y.d
        public void c(Exception exc) {
            q.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            W.this.f37908P0.n(exc);
        }

        @Override // p308x0.InterfaceC2430y.d
        public void d(InterfaceC2430y.a aVar) {
            W.this.f37908P0.p(aVar);
        }

        @Override // p308x0.InterfaceC2430y.d
        public void e(InterfaceC2430y.a aVar) {
            W.this.f37908P0.o(aVar);
        }

        @Override // p308x0.InterfaceC2430y.d
        public void f() {
            W.this.f37918Z0 = true;
        }

        @Override // p308x0.InterfaceC2430y.d
        public void g() {
            t0.a aVarA1 = W.this.a1();
            if (aVarA1 != null) {
                aVarA1.a();
            }
        }

        @Override // p308x0.InterfaceC2430y.d
        public void h(int i10, long j10, long j11) {
            W.this.f37908P0.x(i10, j10, j11);
        }

        @Override // p308x0.InterfaceC2430y.d
        public void i() {
            W.this.g0();
        }

        @Override // p308x0.InterfaceC2430y.d
        public void j() {
            W.this.l2();
        }

        @Override // p308x0.InterfaceC2430y.d
        public void k() {
            t0.a aVarA1 = W.this.a1();
            if (aVarA1 != null) {
                aVarA1.b();
            }
        }
    }

    public W(Context context, j.b bVar, w wVar, boolean z10, Handler handler, InterfaceC2429x interfaceC2429x, InterfaceC2430y interfaceC2430y) {
        super(1, bVar, wVar, z10, 44100.0f);
        this.f37907O0 = context.getApplicationContext();
        this.f37909Q0 = interfaceC2430y;
        this.f37919a1 = -1000;
        this.f37908P0 = new InterfaceC2429x.a(handler, interfaceC2429x);
        this.f37921c1 = -9223372036854775807L;
        interfaceC2430y.t(new c());
    }

    private static boolean d2(String str) {
        if (N.f33109a >= 24 || !"OMX.SEC.aac.dec".equals(str) || !"samsung".equals(N.f33111c)) {
            return false;
        }
        String str2 = N.f33110b;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    private static boolean e2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean f2() {
        if (N.f33109a != 23) {
            return false;
        }
        String str = N.f33112d;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    private int g2(C2212t c2212t) {
        C2417k c2417kK = this.f37909Q0.k(c2212t);
        if (!c2417kK.f37976a) {
            return 0;
        }
        int i10 = c2417kK.f37977b ? 1536 : 512;
        return c2417kK.f37978c ? i10 | CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE : i10;
    }

    private int h2(m mVar, C2212t c2212t) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(mVar.f1760a) || (i10 = N.f33109a) >= 24 || (i10 == 23 && N.Q0(this.f37907O0))) {
            return c2212t.f31421o;
        }
        return -1;
    }

    private static List j2(w wVar, C2212t c2212t, boolean z10, InterfaceC2430y interfaceC2430y) {
        m mVarX;
        if (c2212t.f31420n == null) {
            return AbstractC1768x.w();
        }
        return (!interfaceC2430y.a(c2212t) || (mVarX = F.x()) == null) ? F.v(wVar, c2212t, z10, false) : AbstractC1768x.x(mVarX);
    }

    private void m2() {
        j jVarN0 = N0();
        if (jVarN0 != null && N.f33109a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f37919a1));
            jVarN0.b(bundle);
        }
    }

    private void n2() {
        long jV = this.f37909Q0.v(c());
        if (jV != Long.MIN_VALUE) {
            if (!this.f37916X0) {
                jV = Math.max(this.f37915W0, jV);
            }
            this.f37915W0 = jV;
            this.f37916X0 = false;
        }
    }

    @Override // E0.t
    protected boolean A1(long j10, long j11, j jVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C2212t c2212t) throws C1221h {
        AbstractC2240a.e(byteBuffer);
        this.f37921c1 = -9223372036854775807L;
        if (this.f37914V0 != null && (i11 & 2) != 0) {
            ((j) AbstractC2240a.e(jVar)).n(i10, false);
            return true;
        }
        if (z10) {
            if (jVar != null) {
                jVar.n(i10, false);
            }
            this.f1791J0.f36317f += i12;
            this.f37909Q0.x();
            return true;
        }
        try {
            if (!this.f37909Q0.p(byteBuffer, j12, i12)) {
                this.f37921c1 = j12;
                return false;
            }
            if (jVar != null) {
                jVar.n(i10, false);
            }
            this.f1791J0.f36316e += i12;
            return true;
        } catch (InterfaceC2430y.c e10) {
            throw S(e10, this.f37913U0, e10.f38021b, (!h1() || U().f36295a == 0) ? 5001 : 5004);
        } catch (InterfaceC2430y.f e11) {
            throw S(e11, c2212t, e11.f38026b, (!h1() || U().f36295a == 0) ? 5002 : 5003);
        }
    }

    @Override // E0.t
    protected void F1() throws C1221h {
        try {
            this.f37909Q0.q();
            if (V0() != -9223372036854775807L) {
                this.f37921c1 = V0();
            }
        } catch (InterfaceC2430y.f e10) {
            throw S(e10, e10.f38027c, e10.f38026b, h1() ? 5003 : 5002);
        }
    }

    @Override // p282v0.C
    public long H() {
        if (getState() == 2) {
            n2();
        }
        return this.f37915W0;
    }

    @Override // E0.t
    protected float R0(float f10, C2212t c2212t, C2212t[] c2212tArr) {
        int iMax = -1;
        for (C2212t c2212t2 : c2212tArr) {
            int i10 = c2212t2.f31397C;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // E0.t
    protected boolean S1(C2212t c2212t) {
        if (U().f36295a != 0) {
            int iG2 = g2(c2212t);
            if ((iG2 & 512) != 0) {
                if (U().f36295a == 2 || (iG2 & 1024) != 0) {
                    return true;
                }
                if (c2212t.f31399E == 0 && c2212t.f31400F == 0) {
                    return true;
                }
            }
        }
        return this.f37909Q0.a(c2212t);
    }

    @Override // E0.t
    protected List T0(w wVar, C2212t c2212t, boolean z10) {
        return F.w(j2(wVar, c2212t, z10, this.f37909Q0), c2212t);
    }

    @Override // E0.t
    protected int T1(w wVar, C2212t c2212t) {
        int i10;
        boolean z10;
        if (!B.o(c2212t.f31420n)) {
            return u0.s(0);
        }
        int i11 = N.f33109a >= 21 ? 32 : 0;
        boolean z11 = true;
        boolean z12 = c2212t.f31405K != 0;
        boolean zU1 = t.U1(c2212t);
        int i12 = 8;
        if (!zU1 || (z12 && F.x() == null)) {
            i10 = 0;
        } else {
            int iG2 = g2(c2212t);
            if (this.f37909Q0.a(c2212t)) {
                return u0.o(4, 8, i11, iG2);
            }
            i10 = iG2;
        }
        if ("audio/raw".equals(c2212t.f31420n) && !this.f37909Q0.a(c2212t)) {
            return u0.s(1);
        }
        if (!this.f37909Q0.a(N.m0(2, c2212t.f31396B, c2212t.f31397C))) {
            return u0.s(1);
        }
        List listJ2 = j2(wVar, c2212t, false, this.f37909Q0);
        if (listJ2.isEmpty()) {
            return u0.s(1);
        }
        if (!zU1) {
            return u0.s(2);
        }
        m mVar = (m) listJ2.get(0);
        boolean zM = mVar.m(c2212t);
        if (!zM) {
            int i13 = 1;
            while (true) {
                if (i13 >= listJ2.size()) {
                    z10 = true;
                    z11 = zM;
                    break;
                }
                m mVar2 = (m) listJ2.get(i13);
                if (mVar2.m(c2212t)) {
                    z10 = false;
                    mVar = mVar2;
                    break;
                }
                i13++;
            }
        } else {
            z10 = true;
            z11 = zM;
            break;
        }
        int i14 = z11 ? 4 : 3;
        if (z11 && mVar.p(c2212t)) {
            i12 = 16;
        }
        return u0.C(i14, i12, i11, mVar.f1767h ? 64 : 0, z10 ? CipherStorageKeystoreAesGcm.IV.TAG_LENGTH : 0, i10);
    }

    @Override // E0.t
    public long U0(boolean z10, long j10, long j11) {
        long j12 = this.f37921c1;
        if (j12 == -9223372036854775807L) {
            return super.U0(z10, j10, j11);
        }
        long jU0 = (long) (((j12 - j10) / (e() != null ? e().f31040a : 1.0f)) / 2.0f);
        if (this.f37920b1) {
            jU0 -= N.U0(T().c()) - j11;
        }
        return Math.max(10000L, jU0);
    }

    @Override // E0.t
    protected j.a W0(m mVar, C2212t c2212t, MediaCrypto mediaCrypto, float f10) {
        this.f37910R0 = i2(mVar, c2212t, Z());
        this.f37911S0 = d2(mVar.f1760a);
        this.f37912T0 = e2(mVar.f1760a);
        MediaFormat mediaFormatK2 = k2(c2212t, mVar.f1762c, this.f37910R0, f10);
        this.f37914V0 = (!"audio/raw".equals(mVar.f1761b) || "audio/raw".equals(c2212t.f31420n)) ? null : c2212t;
        return j.a.a(mVar, mediaFormatK2, c2212t, mediaCrypto);
    }

    @Override // E0.t, androidx.media3.exoplayer.t0
    public boolean b() {
        return this.f37909Q0.h() || super.b();
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        this.f37917Y0 = true;
        this.f37913U0 = null;
        try {
            this.f37909Q0.flush();
            try {
                super.b0();
            } finally {
                this.f37908P0.s(this.f1791J0);
            }
        } catch (Throwable th) {
            try {
                super.b0();
                throw th;
            } finally {
                this.f37908P0.s(this.f1791J0);
            }
        }
    }

    @Override // E0.t
    protected void b1(f fVar) {
        C2212t c2212t;
        if (N.f33109a < 29 || (c2212t = fVar.f36087b) == null || !Objects.equals(c2212t.f31420n, "audio/opus") || !h1()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(fVar.f36092g);
        int i10 = ((C2212t) AbstractC2240a.e(fVar.f36087b)).f31399E;
        if (byteBuffer.remaining() == 8) {
            this.f37909Q0.u(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.t0
    public boolean c() {
        return super.c() && this.f37909Q0.c();
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void c0(boolean z10, boolean z11) {
        super.c0(z10, z11);
        this.f37908P0.t(this.f1791J0);
        if (U().f36296b) {
            this.f37909Q0.y();
        } else {
            this.f37909Q0.m();
        }
        this.f37909Q0.o(Y());
        this.f37909Q0.i(T());
    }

    @Override // p282v0.C
    public void d(E e10) {
        this.f37909Q0.d(e10);
    }

    @Override // p282v0.C
    public E e() {
        return this.f37909Q0.e();
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) throws C1221h {
        super.e0(j10, z10);
        this.f37909Q0.flush();
        this.f37915W0 = j10;
        this.f37918Z0 = false;
        this.f37916X0 = true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void f0() {
        this.f37909Q0.release();
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void h0() {
        this.f37918Z0 = false;
        try {
            super.h0();
        } finally {
            if (this.f37917Y0) {
                this.f37917Y0 = false;
                this.f37909Q0.reset();
            }
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void i0() {
        super.i0();
        this.f37909Q0.g();
        this.f37920b1 = true;
    }

    protected int i2(m mVar, C2212t c2212t, C2212t[] c2212tArr) {
        int iH2 = h2(mVar, c2212t);
        if (c2212tArr.length == 1) {
            return iH2;
        }
        for (C2212t c2212t2 : c2212tArr) {
            if (mVar.e(c2212t, c2212t2).f36327d != 0) {
                iH2 = Math.max(iH2, h2(mVar, c2212t2));
            }
        }
        return iH2;
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void j0() {
        n2();
        this.f37920b1 = false;
        this.f37909Q0.pause();
        super.j0();
    }

    protected MediaFormat k2(C2212t c2212t, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c2212t.f31396B);
        mediaFormat.setInteger("sample-rate", c2212t.f31397C);
        p191o0.t.e(mediaFormat, c2212t.f31423q);
        p191o0.t.d(mediaFormat, "max-input-size", i10);
        int i11 = N.f33109a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f && !f2()) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (i11 <= 28 && "audio/ac4".equals(c2212t.f31420n)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.f37909Q0.z(N.m0(4, c2212t.f31396B, c2212t.f31397C)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f37919a1));
        }
        return mediaFormat;
    }

    protected void l2() {
        this.f37916X0 = true;
    }

    @Override // E0.t
    protected void p1(Exception exc) {
        q.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f37908P0.m(exc);
    }

    @Override // E0.t
    protected void q1(String str, j.a aVar, long j10, long j11) {
        this.f37908P0.q(str, j10, j11);
    }

    @Override // E0.t
    protected void r1(String str) {
        this.f37908P0.r(str);
    }

    @Override // E0.t
    protected l s0(m mVar, C2212t c2212t, C2212t c2212t2) {
        l lVarE = mVar.e(c2212t, c2212t2);
        int i10 = lVarE.f36328e;
        if (i1(c2212t2)) {
            i10 |= 32768;
        }
        if (h2(mVar, c2212t2) > this.f37910R0) {
            i10 |= 64;
        }
        int i11 = i10;
        return new l(mVar.f1760a, c2212t, c2212t2, i11 != 0 ? 0 : lVarE.f36327d, i11);
    }

    @Override // E0.t
    protected l s1(A a10) throws C1221h {
        C2212t c2212t = (C2212t) AbstractC2240a.e(a10.f36293b);
        this.f37913U0 = c2212t;
        l lVarS1 = super.s1(a10);
        this.f37908P0.u(c2212t, lVarS1);
        return lVarS1;
    }

    @Override // p282v0.C
    public boolean t() {
        boolean z10 = this.f37918Z0;
        this.f37918Z0 = false;
        return z10;
    }

    @Override // E0.t
    protected void t1(C2212t c2212t, MediaFormat mediaFormat) throws C1221h {
        int iL0;
        int i10;
        C2212t c2212t2 = this.f37914V0;
        int[] iArrA = null;
        if (c2212t2 != null) {
            c2212t = c2212t2;
        } else if (N0() != null) {
            AbstractC2240a.e(mediaFormat);
            if ("audio/raw".equals(c2212t.f31420n)) {
                iL0 = c2212t.f31398D;
            } else if (N.f33109a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iL0 = mediaFormat.containsKey("v-bits-per-sample") ? N.l0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iL0 = mediaFormat.getInteger("pcm-encoding");
            }
            C2212t c2212tK = new C2212t.b().o0("audio/raw").i0(iL0).V(c2212t.f31399E).W(c2212t.f31400F).h0(c2212t.f31417k).T(c2212t.f31418l).a0(c2212t.f31407a).c0(c2212t.f31408b).d0(c2212t.f31409c).e0(c2212t.f31410d).q0(c2212t.f31411e).m0(c2212t.f31412f).N(mediaFormat.getInteger("channel-count")).p0(mediaFormat.getInteger("sample-rate")).K();
            if (this.f37911S0 && c2212tK.f31396B == 6 && (i10 = c2212t.f31396B) < 6) {
                iArrA = new int[i10];
                for (int i11 = 0; i11 < c2212t.f31396B; i11++) {
                    iArrA[i11] = i11;
                }
            } else if (this.f37912T0) {
                iArrA = S.a(c2212tK.f31396B);
            }
            c2212t = c2212tK;
        }
        try {
            if (N.f33109a >= 29) {
                if (!h1() || U().f36295a == 0) {
                    this.f37909Q0.l(0);
                } else {
                    this.f37909Q0.l(U().f36295a);
                }
            }
            this.f37909Q0.r(c2212t, 0, iArrA);
        } catch (InterfaceC2430y.b e10) {
            throw R(e10, e10.f38019a, 5001);
        }
    }

    @Override // E0.t
    protected void u1(long j10) {
        this.f37909Q0.w(j10);
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.r0.b
    public void v(int i10, Object obj) {
        if (i10 == 2) {
            this.f37909Q0.f(((Float) AbstractC2240a.e(obj)).floatValue());
            return;
        }
        if (i10 == 3) {
            this.f37909Q0.s((C2197d) AbstractC2240a.e((C2197d) obj));
            return;
        }
        if (i10 == 6) {
            this.f37909Q0.n((C2200g) AbstractC2240a.e((C2200g) obj));
            return;
        }
        if (i10 == 12) {
            if (N.f33109a >= 23) {
                b.a(this.f37909Q0, obj);
            }
        } else if (i10 == 16) {
            this.f37919a1 = ((Integer) AbstractC2240a.e(obj)).intValue();
            m2();
        } else if (i10 == 9) {
            this.f37909Q0.A(((Boolean) AbstractC2240a.e(obj)).booleanValue());
        } else if (i10 != 10) {
            super.v(i10, obj);
        } else {
            this.f37909Q0.j(((Integer) AbstractC2240a.e(obj)).intValue());
        }
    }

    @Override // E0.t
    protected void w1() {
        super.w1();
        this.f37909Q0.x();
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.t0
    public C P() {
        return this;
    }
}
