package E0;

import A0.InterfaceC0681m;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.exoplayer.AbstractC1217d;
import androidx.media3.exoplayer.C1221h;
import androidx.media3.exoplayer.t0;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;
import p295w0.x1;
import p308x0.X;

/* JADX INFO: loaded from: classes.dex */
public abstract class t extends AbstractC1217d {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private static final byte[] f1772N0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ArrayDeque f1773A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private boolean f1774A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final X f1775B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private boolean f1776B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C2212t f1777C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private long f1778C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C2212t f1779D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private long f1780D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private InterfaceC0681m f1781E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f1782E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private InterfaceC0681m f1783F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f1784F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private t0.a f1785G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f1786G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private MediaCrypto f1787H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f1788H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f1789I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private C1221h f1790I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    protected p282v0.k f1791J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private f f1792K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private long f1793L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f1794M0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f1795Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f1796R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private j f1797S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private C2212t f1798T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private MediaFormat f1799U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f1800V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private float f1801W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private ArrayDeque f1802X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private d f1803Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private m f1804Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f1805a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f1806b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f1807c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f1808d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f1809e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f1810f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f1811g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f1812h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f1813i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f1814j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f1815k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f1816l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f1817m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f1818n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f1819o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ByteBuffer f1820p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f1821q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final j.b f1822r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f1823r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final w f1824s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f1825s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f1826t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f1827t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f1828u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f1829u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p269u0.f f1830v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f1831v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p269u0.f f1832w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f1833w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p269u0.f f1834x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f1835x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C0742h f1836y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f1837y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final MediaCodec.BufferInfo f1838z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f1839z0;

    private static final class b {
        public static boolean a(j jVar, e eVar) {
            return jVar.d(eVar);
        }
    }

    private static final class c {
        public static void a(j.a aVar, x1 x1Var) {
            LogSessionId logSessionIdA = x1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f1752b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private final class e implements j.c {
        private e() {
        }

        @Override // E0.j.c
        public void a() {
            if (t.this.f1785G != null) {
                t.this.f1785G.b();
            }
        }

        @Override // E0.j.c
        public void b() {
            if (t.this.f1785G != null) {
                t.this.f1785G.b();
            }
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f1846e = new f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p191o0.G f1850d = new p191o0.G();

        public f(long j10, long j11, long j12) {
            this.f1847a = j10;
            this.f1848b = j11;
            this.f1849c = j12;
        }
    }

    public t(int i10, j.b bVar, w wVar, boolean z10, float f10) {
        super(i10);
        this.f1822r = bVar;
        this.f1824s = (w) AbstractC2240a.e(wVar);
        this.f1826t = z10;
        this.f1828u = f10;
        this.f1830v = p269u0.f.u();
        this.f1832w = new p269u0.f(0);
        this.f1834x = new p269u0.f(2);
        C0742h c0742h = new C0742h();
        this.f1836y = c0742h;
        this.f1838z = new MediaCodec.BufferInfo();
        this.f1795Q = 1.0f;
        this.f1796R = 1.0f;
        this.f1789I = -9223372036854775807L;
        this.f1773A = new ArrayDeque();
        this.f1792K0 = f.f1846e;
        c0742h.r(0);
        c0742h.f36089d.order(ByteOrder.nativeOrder());
        this.f1775B = new X();
        this.f1801W = -1.0f;
        this.f1805a0 = 0;
        this.f1833w0 = 0;
        this.f1818n0 = -1;
        this.f1819o0 = -1;
        this.f1817m0 = -9223372036854775807L;
        this.f1778C0 = -9223372036854775807L;
        this.f1780D0 = -9223372036854775807L;
        this.f1793L0 = -9223372036854775807L;
        this.f1835x0 = 0;
        this.f1837y0 = 0;
        this.f1791J0 = new p282v0.k();
    }

    private static boolean A0(String str) {
        return N.f33109a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void B1() {
        this.f1776B0 = true;
        MediaFormat mediaFormatE = ((j) AbstractC2240a.e(this.f1797S)).e();
        if (this.f1805a0 != 0 && mediaFormatE.getInteger("width") == 32 && mediaFormatE.getInteger("height") == 32) {
            this.f1814j0 = true;
            return;
        }
        if (this.f1812h0) {
            mediaFormatE.setInteger("channel-count", 1);
        }
        this.f1799U = mediaFormatE;
        this.f1800V = true;
    }

    private void C0() {
        this.f1829u0 = false;
        this.f1836y.g();
        this.f1834x.g();
        this.f1827t0 = false;
        this.f1825s0 = false;
        this.f1775B.d();
    }

    private boolean C1(int i10) throws C1221h {
        p282v0.A aV = V();
        this.f1830v.g();
        int iM0 = m0(aV, this.f1830v, i10 | 4);
        if (iM0 == -5) {
            s1(aV);
            return true;
        }
        if (iM0 != -4 || !this.f1830v.k()) {
            return false;
        }
        this.f1782E0 = true;
        z1();
        return false;
    }

    private boolean D0() {
        if (this.f1839z0) {
            this.f1835x0 = 1;
            if (this.f1807c0 || this.f1809e0) {
                this.f1837y0 = 3;
                return false;
            }
            this.f1837y0 = 1;
        }
        return true;
    }

    private void D1() throws C1221h {
        E1();
        n1();
    }

    private void E0() throws C1221h {
        if (!this.f1839z0) {
            D1();
        } else {
            this.f1835x0 = 1;
            this.f1837y0 = 3;
        }
    }

    private boolean F0() throws C1221h {
        if (this.f1839z0) {
            this.f1835x0 = 1;
            if (this.f1807c0 || this.f1809e0) {
                this.f1837y0 = 3;
                return false;
            }
            this.f1837y0 = 2;
        } else {
            W1();
        }
        return true;
    }

    private boolean G0(long j10, long j11) throws C1221h {
        boolean z10;
        boolean zA1;
        int iL;
        j jVar = (j) AbstractC2240a.e(this.f1797S);
        if (!c1()) {
            if (this.f1810f0 && this.f1774A0) {
                try {
                    iL = jVar.l(this.f1838z);
                } catch (IllegalStateException unused) {
                    z1();
                    if (this.f1784F0) {
                        E1();
                    }
                    return false;
                }
            } else {
                iL = jVar.l(this.f1838z);
            }
            if (iL < 0) {
                if (iL == -2) {
                    B1();
                    return true;
                }
                if (this.f1815k0 && (this.f1782E0 || this.f1835x0 == 2)) {
                    z1();
                }
                return false;
            }
            if (this.f1814j0) {
                this.f1814j0 = false;
                jVar.n(iL, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f1838z;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                z1();
                return false;
            }
            this.f1819o0 = iL;
            ByteBuffer byteBufferO = jVar.o(iL);
            this.f1820p0 = byteBufferO;
            if (byteBufferO != null) {
                byteBufferO.position(this.f1838z.offset);
                ByteBuffer byteBuffer = this.f1820p0;
                MediaCodec.BufferInfo bufferInfo2 = this.f1838z;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f1811g0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f1838z;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f1778C0 != -9223372036854775807L) {
                    bufferInfo3.presentationTimeUs = this.f1780D0;
                }
            }
            this.f1821q0 = this.f1838z.presentationTimeUs < X();
            long j12 = this.f1780D0;
            this.f1823r0 = j12 != -9223372036854775807L && j12 <= this.f1838z.presentationTimeUs;
            X1(this.f1838z.presentationTimeUs);
        }
        if (this.f1810f0 && this.f1774A0) {
            try {
                ByteBuffer byteBuffer2 = this.f1820p0;
                int i10 = this.f1819o0;
                MediaCodec.BufferInfo bufferInfo4 = this.f1838z;
                z10 = false;
                try {
                    zA1 = A1(j10, j11, jVar, byteBuffer2, i10, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f1821q0, this.f1823r0, (C2212t) AbstractC2240a.e(this.f1779D));
                } catch (IllegalStateException unused2) {
                    z1();
                    if (this.f1784F0) {
                        E1();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            ByteBuffer byteBuffer3 = this.f1820p0;
            int i11 = this.f1819o0;
            MediaCodec.BufferInfo bufferInfo5 = this.f1838z;
            zA1 = A1(j10, j11, jVar, byteBuffer3, i11, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f1821q0, this.f1823r0, (C2212t) AbstractC2240a.e(this.f1779D));
        }
        if (zA1) {
            v1(this.f1838z.presentationTimeUs);
            boolean z11 = (this.f1838z.flags & 4) != 0 ? true : z10;
            J1();
            if (!z11) {
                return true;
            }
            z1();
        }
        return z10;
    }

    private boolean H0(m mVar, C2212t c2212t, InterfaceC0681m interfaceC0681m, InterfaceC0681m interfaceC0681m2) {
        p269u0.b bVarC;
        p269u0.b bVarC2;
        if (interfaceC0681m == interfaceC0681m2) {
            return false;
        }
        if (interfaceC0681m2 != null && interfaceC0681m != null && (bVarC = interfaceC0681m2.c()) != null && (bVarC2 = interfaceC0681m.c()) != null && bVarC.getClass().equals(bVarC2.getClass())) {
            if (!(bVarC instanceof A0.B)) {
                return false;
            }
            if (!interfaceC0681m2.a().equals(interfaceC0681m.a()) || N.f33109a < 23) {
                return true;
            }
            UUID uuid = AbstractC2202i.f31313e;
            if (!uuid.equals(interfaceC0681m.a()) && !uuid.equals(interfaceC0681m2.a())) {
                return !mVar.f1766g && interfaceC0681m2.h((String) AbstractC2240a.e(c2212t.f31420n));
            }
        }
        return true;
    }

    private boolean I0() throws C1221h {
        int i10;
        if (this.f1797S == null || (i10 = this.f1835x0) == 2 || this.f1782E0) {
            return false;
        }
        if (i10 == 0 && R1()) {
            E0();
        }
        j jVar = (j) AbstractC2240a.e(this.f1797S);
        if (this.f1818n0 < 0) {
            int iK = jVar.k();
            this.f1818n0 = iK;
            if (iK < 0) {
                return false;
            }
            this.f1832w.f36089d = jVar.g(iK);
            this.f1832w.g();
        }
        if (this.f1835x0 == 1) {
            if (!this.f1815k0) {
                this.f1774A0 = true;
                jVar.a(this.f1818n0, 0, 0, 0L, 4);
                I1();
            }
            this.f1835x0 = 2;
            return false;
        }
        if (this.f1813i0) {
            this.f1813i0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(this.f1832w.f36089d);
            byte[] bArr = f1772N0;
            byteBuffer.put(bArr);
            jVar.a(this.f1818n0, 0, bArr.length, 0L, 0);
            I1();
            this.f1839z0 = true;
            return true;
        }
        if (this.f1833w0 == 1) {
            for (int i11 = 0; i11 < ((C2212t) AbstractC2240a.e(this.f1798T)).f31423q.size(); i11++) {
                ((ByteBuffer) AbstractC2240a.e(this.f1832w.f36089d)).put((byte[]) this.f1798T.f31423q.get(i11));
            }
            this.f1833w0 = 2;
        }
        int iPosition = ((ByteBuffer) AbstractC2240a.e(this.f1832w.f36089d)).position();
        p282v0.A aV = V();
        try {
            int iM0 = m0(aV, this.f1832w, 0);
            if (iM0 == -3) {
                if (j()) {
                    this.f1780D0 = this.f1778C0;
                }
                return false;
            }
            if (iM0 == -5) {
                if (this.f1833w0 == 2) {
                    this.f1832w.g();
                    this.f1833w0 = 1;
                }
                s1(aV);
                return true;
            }
            if (this.f1832w.k()) {
                this.f1780D0 = this.f1778C0;
                if (this.f1833w0 == 2) {
                    this.f1832w.g();
                    this.f1833w0 = 1;
                }
                this.f1782E0 = true;
                if (!this.f1839z0) {
                    z1();
                    return false;
                }
                try {
                    if (!this.f1815k0) {
                        this.f1774A0 = true;
                        jVar.a(this.f1818n0, 0, 0, 0L, 4);
                        I1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw R(e10, this.f1777C, N.d0(e10.getErrorCode()));
                }
            }
            if (!this.f1839z0 && !this.f1832w.m()) {
                this.f1832w.g();
                if (this.f1833w0 == 2) {
                    this.f1833w0 = 1;
                }
                return true;
            }
            boolean zT = this.f1832w.t();
            if (zT) {
                this.f1832w.f36088c.b(iPosition);
            }
            if (this.f1806b0 && !zT) {
                p204p0.d.b((ByteBuffer) AbstractC2240a.e(this.f1832w.f36089d));
                if (((ByteBuffer) AbstractC2240a.e(this.f1832w.f36089d)).position() == 0) {
                    return true;
                }
                this.f1806b0 = false;
            }
            long j10 = this.f1832w.f36091f;
            if (this.f1786G0) {
                if (this.f1773A.isEmpty()) {
                    this.f1792K0.f1850d.a(j10, (C2212t) AbstractC2240a.e(this.f1777C));
                } else {
                    ((f) this.f1773A.peekLast()).f1850d.a(j10, (C2212t) AbstractC2240a.e(this.f1777C));
                }
                this.f1786G0 = false;
            }
            this.f1778C0 = Math.max(this.f1778C0, j10);
            if (j() || this.f1832w.n()) {
                this.f1780D0 = this.f1778C0;
            }
            this.f1832w.s();
            if (this.f1832w.i()) {
                b1(this.f1832w);
            }
            x1(this.f1832w);
            int iO0 = O0(this.f1832w);
            try {
                if (zT) {
                    ((j) AbstractC2240a.e(jVar)).c(this.f1818n0, 0, this.f1832w.f36088c, j10, iO0);
                } else {
                    ((j) AbstractC2240a.e(jVar)).a(this.f1818n0, 0, ((ByteBuffer) AbstractC2240a.e(this.f1832w.f36089d)).limit(), j10, iO0);
                }
                I1();
                this.f1839z0 = true;
                this.f1833w0 = 0;
                this.f1791J0.f36314c++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw R(e11, this.f1777C, N.d0(e11.getErrorCode()));
            }
        } catch (u0.f.a e12) {
            p1(e12);
            C1(0);
            J0();
            return true;
        }
    }

    private void I1() {
        this.f1818n0 = -1;
        this.f1832w.f36089d = null;
    }

    private void J0() {
        try {
            ((j) AbstractC2240a.i(this.f1797S)).flush();
        } finally {
            G1();
        }
    }

    private void J1() {
        this.f1819o0 = -1;
        this.f1820p0 = null;
    }

    private void K1(InterfaceC0681m interfaceC0681m) {
        InterfaceC0681m.d(this.f1781E, interfaceC0681m);
        this.f1781E = interfaceC0681m;
    }

    private void L1(f fVar) {
        this.f1792K0 = fVar;
        long j10 = fVar.f1849c;
        if (j10 != -9223372036854775807L) {
            this.f1794M0 = true;
            u1(j10);
        }
    }

    private List M0(boolean z10) {
        C2212t c2212t = (C2212t) AbstractC2240a.e(this.f1777C);
        List listT0 = T0(this.f1824s, c2212t, z10);
        if (!listT0.isEmpty() || !z10) {
            return listT0;
        }
        List listT1 = T0(this.f1824s, c2212t, false);
        if (!listT1.isEmpty()) {
            p191o0.q.h("MediaCodecRenderer", "Drm session requires secure decoder for " + c2212t.f31420n + ", but no secure decoder available. Trying to proceed with " + listT1 + ".");
        }
        return listT1;
    }

    private void O1(InterfaceC0681m interfaceC0681m) {
        InterfaceC0681m.d(this.f1783F, interfaceC0681m);
        this.f1783F = interfaceC0681m;
    }

    private boolean P1(long j10) {
        return this.f1789I == -9223372036854775807L || T().c() - j10 < this.f1789I;
    }

    protected static boolean U1(C2212t c2212t) {
        int i10 = c2212t.f31405K;
        return i10 == 0 || i10 == 2;
    }

    private boolean V1(C2212t c2212t) throws C1221h {
        if (N.f33109a >= 23 && this.f1797S != null && this.f1837y0 != 3 && getState() != 0) {
            float fR0 = R0(this.f1796R, (C2212t) AbstractC2240a.e(c2212t), Z());
            float f10 = this.f1801W;
            if (f10 == fR0) {
                return true;
            }
            if (fR0 == -1.0f) {
                E0();
                return false;
            }
            if (f10 == -1.0f && fR0 <= this.f1828u) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fR0);
            ((j) AbstractC2240a.e(this.f1797S)).b(bundle);
            this.f1801W = fR0;
        }
        return true;
    }

    private void W1() throws C1221h {
        p269u0.b bVarC = ((InterfaceC0681m) AbstractC2240a.e(this.f1783F)).c();
        if (bVarC instanceof A0.B) {
            try {
                ((MediaCrypto) AbstractC2240a.e(this.f1787H)).setMediaDrmSession(((A0.B) bVarC).f105b);
            } catch (MediaCryptoException e10) {
                throw R(e10, this.f1777C, 6006);
            }
        }
        K1(this.f1783F);
        this.f1835x0 = 0;
        this.f1837y0 = 0;
    }

    private boolean c1() {
        return this.f1819o0 >= 0;
    }

    private boolean d1() {
        if (!this.f1836y.C()) {
            return true;
        }
        long jX = X();
        return j1(jX, this.f1836y.A()) == j1(jX, this.f1834x.f36091f);
    }

    private void e1(C2212t c2212t) {
        C0();
        String str = c2212t.f31420n;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f1836y.D(32);
        } else {
            this.f1836y.D(1);
        }
        this.f1825s0 = true;
    }

    private void f1(m mVar, MediaCrypto mediaCrypto) {
        C2212t c2212t = (C2212t) AbstractC2240a.e(this.f1777C);
        String str = mVar.f1760a;
        int i10 = N.f33109a;
        float fR0 = i10 < 23 ? -1.0f : R0(this.f1796R, c2212t, Z());
        float f10 = fR0 > this.f1828u ? fR0 : -1.0f;
        y1(c2212t);
        long jC = T().c();
        j.a aVarW0 = W0(mVar, c2212t, mediaCrypto, f10);
        if (i10 >= 31) {
            c.a(aVarW0, Y());
        }
        try {
            p191o0.I.a("createCodec:" + str);
            j jVarA = this.f1822r.a(aVarW0);
            this.f1797S = jVarA;
            this.f1816l0 = i10 >= 21 && b.a(jVarA, new e());
            p191o0.I.b();
            long jC2 = T().c();
            if (!mVar.m(c2212t)) {
                p191o0.q.h("MediaCodecRenderer", N.H("Format exceeds selected codec's capabilities [%s, %s]", C2212t.g(c2212t), str));
            }
            this.f1804Z = mVar;
            this.f1801W = f10;
            this.f1798T = c2212t;
            this.f1805a0 = t0(str);
            this.f1806b0 = u0(str, (C2212t) AbstractC2240a.e(this.f1798T));
            this.f1807c0 = z0(str);
            this.f1808d0 = A0(str);
            this.f1809e0 = w0(str);
            this.f1810f0 = x0(str);
            this.f1811g0 = v0(str);
            this.f1812h0 = false;
            this.f1815k0 = y0(mVar) || Q0();
            if (((j) AbstractC2240a.e(this.f1797S)).i()) {
                this.f1831v0 = true;
                this.f1833w0 = 1;
                this.f1813i0 = this.f1805a0 != 0;
            }
            if (getState() == 2) {
                this.f1817m0 = T().c() + 1000;
            }
            this.f1791J0.f36312a++;
            q1(str, aVarW0, jC2, jC2 - jC);
        } catch (Throwable th) {
            p191o0.I.b();
            throw th;
        }
    }

    private boolean g1() throws C1221h {
        AbstractC2240a.g(this.f1787H == null);
        InterfaceC0681m interfaceC0681m = this.f1781E;
        p269u0.b bVarC = interfaceC0681m.c();
        if (A0.B.f103d && (bVarC instanceof A0.B)) {
            int state = interfaceC0681m.getState();
            if (state == 1) {
                InterfaceC0681m.a aVar = (InterfaceC0681m.a) AbstractC2240a.e(interfaceC0681m.getError());
                throw R(aVar, this.f1777C, aVar.f209a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarC == null) {
            return interfaceC0681m.getError() != null;
        }
        if (bVarC instanceof A0.B) {
            A0.B b10 = (A0.B) bVarC;
            try {
                this.f1787H = new MediaCrypto(b10.f104a, b10.f105b);
            } catch (MediaCryptoException e10) {
                throw R(e10, this.f1777C, 6006);
            }
        }
        return true;
    }

    private boolean j1(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        C2212t c2212t = this.f1779D;
        return (c2212t != null && Objects.equals(c2212t.f31420n, "audio/opus") && S0.H.g(j10, j11)) ? false : true;
    }

    private static boolean k1(IllegalStateException illegalStateException) {
        if (N.f33109a >= 21 && l1(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean l1(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean m1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    private void o1(MediaCrypto mediaCrypto, boolean z10) throws d {
        C2212t c2212t = (C2212t) AbstractC2240a.e(this.f1777C);
        if (this.f1802X == null) {
            try {
                List listM0 = M0(z10);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f1802X = arrayDeque;
                if (this.f1826t) {
                    arrayDeque.addAll(listM0);
                } else if (!listM0.isEmpty()) {
                    this.f1802X.add((m) listM0.get(0));
                }
                this.f1803Y = null;
            } catch (F.c e10) {
                throw new d(c2212t, e10, z10, -49998);
            }
        }
        if (this.f1802X.isEmpty()) {
            throw new d(c2212t, (Throwable) null, z10, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) AbstractC2240a.e(this.f1802X);
        while (this.f1797S == null) {
            m mVar = (m) AbstractC2240a.e((m) arrayDeque2.peekFirst());
            if (!Q1(mVar)) {
                return;
            }
            try {
                f1(mVar, mediaCrypto);
            } catch (Exception e11) {
                p191o0.q.i("MediaCodecRenderer", "Failed to initialize decoder: " + mVar, e11);
                arrayDeque2.removeFirst();
                d dVar = new d(c2212t, e11, z10, mVar);
                p1(dVar);
                if (this.f1803Y == null) {
                    this.f1803Y = dVar;
                } else {
                    this.f1803Y = this.f1803Y.c(dVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f1803Y;
                }
            }
        }
        this.f1802X = null;
    }

    private void q0() throws C1221h {
        AbstractC2240a.g(!this.f1782E0);
        p282v0.A aV = V();
        this.f1834x.g();
        do {
            this.f1834x.g();
            int iM0 = m0(aV, this.f1834x, 0);
            if (iM0 == -5) {
                s1(aV);
                return;
            }
            if (iM0 == -4) {
                if (!this.f1834x.k()) {
                    this.f1778C0 = Math.max(this.f1778C0, this.f1834x.f36091f);
                    if (j() || this.f1832w.n()) {
                        this.f1780D0 = this.f1778C0;
                    }
                    if (this.f1786G0) {
                        C2212t c2212t = (C2212t) AbstractC2240a.e(this.f1777C);
                        this.f1779D = c2212t;
                        if (Objects.equals(c2212t.f31420n, "audio/opus") && !this.f1779D.f31423q.isEmpty()) {
                            this.f1779D = ((C2212t) AbstractC2240a.e(this.f1779D)).a().V(S0.H.f((byte[]) this.f1779D.f31423q.get(0))).K();
                        }
                        t1(this.f1779D, null);
                        this.f1786G0 = false;
                    }
                    this.f1834x.s();
                    C2212t c2212t2 = this.f1779D;
                    if (c2212t2 != null && Objects.equals(c2212t2.f31420n, "audio/opus")) {
                        if (this.f1834x.i()) {
                            p269u0.f fVar = this.f1834x;
                            fVar.f36087b = this.f1779D;
                            b1(fVar);
                        }
                        if (S0.H.g(X(), this.f1834x.f36091f)) {
                            this.f1775B.a(this.f1834x, ((C2212t) AbstractC2240a.e(this.f1779D)).f31423q);
                        }
                    }
                    if (!d1()) {
                        break;
                    }
                } else {
                    this.f1782E0 = true;
                    this.f1780D0 = this.f1778C0;
                    return;
                }
            } else {
                if (iM0 != -3) {
                    throw new IllegalStateException();
                }
                if (j()) {
                    this.f1780D0 = this.f1778C0;
                    return;
                }
                return;
            }
        } while (this.f1836y.x(this.f1834x));
        this.f1827t0 = true;
    }

    private boolean r0(long j10, long j11) throws C1221h {
        boolean z10;
        AbstractC2240a.g(!this.f1784F0);
        if (this.f1836y.C()) {
            C0742h c0742h = this.f1836y;
            z10 = false;
            if (!A1(j10, j11, null, c0742h.f36089d, this.f1819o0, 0, c0742h.B(), this.f1836y.z(), j1(X(), this.f1836y.A()), this.f1836y.k(), (C2212t) AbstractC2240a.e(this.f1779D))) {
                return false;
            }
            v1(this.f1836y.A());
            this.f1836y.g();
        } else {
            z10 = false;
        }
        if (this.f1782E0) {
            this.f1784F0 = true;
            return z10;
        }
        if (this.f1827t0) {
            AbstractC2240a.g(this.f1836y.x(this.f1834x));
            this.f1827t0 = z10;
        }
        if (this.f1829u0) {
            if (this.f1836y.C()) {
                return true;
            }
            C0();
            this.f1829u0 = z10;
            n1();
            if (!this.f1825s0) {
                return z10;
            }
        }
        q0();
        if (this.f1836y.C()) {
            this.f1836y.s();
        }
        if (this.f1836y.C() || this.f1782E0 || this.f1829u0) {
            return true;
        }
        return z10;
    }

    private int t0(String str) {
        int i10 = N.f33109a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = N.f33112d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i10 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = N.f33110b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean u0(String str, C2212t c2212t) {
        return N.f33109a < 21 && c2212t.f31423q.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean v0(String str) {
        if (N.f33109a >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(N.f33111c)) {
            return false;
        }
        String str2 = N.f33110b;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    private static boolean w0(String str) {
        int i10 = N.f33109a;
        if (i10 <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i10 != 19) {
            return false;
        }
        String str2 = N.f33110b;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    private static boolean x0(String str) {
        return N.f33109a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean y0(m mVar) {
        String str = mVar.f1760a;
        int i10 = N.f33109a;
        if (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i10 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(N.f33111c) && "AFTS".equals(N.f33112d) && mVar.f1766g;
        }
        return true;
    }

    private static boolean z0(String str) {
        if (N.f33109a == 19 && N.f33112d.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    private void z1() throws C1221h {
        int i10 = this.f1837y0;
        if (i10 == 1) {
            J0();
            return;
        }
        if (i10 == 2) {
            J0();
            W1();
        } else if (i10 == 3) {
            D1();
        } else {
            this.f1784F0 = true;
            F1();
        }
    }

    protected abstract boolean A1(long j10, long j11, j jVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C2212t c2212t);

    protected l B0(Throwable th, m mVar) {
        return new l(th, mVar);
    }

    @Override // androidx.media3.exoplayer.t0
    public final long D(long j10, long j11) {
        return U0(this.f1816l0, j10, j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void E1() {
        try {
            j jVar = this.f1797S;
            if (jVar != null) {
                jVar.release();
                this.f1791J0.f36313b++;
                r1(((m) AbstractC2240a.e(this.f1804Z)).f1760a);
            }
            this.f1797S = null;
            try {
                MediaCrypto mediaCrypto = this.f1787H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f1787H = null;
                K1(null);
                H1();
            }
        } catch (Throwable th) {
            this.f1797S = null;
            try {
                MediaCrypto mediaCrypto2 = this.f1787H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f1787H = null;
                K1(null);
                H1();
            }
        }
    }

    protected void G1() {
        I1();
        J1();
        this.f1817m0 = -9223372036854775807L;
        this.f1774A0 = false;
        this.f1839z0 = false;
        this.f1813i0 = false;
        this.f1814j0 = false;
        this.f1821q0 = false;
        this.f1823r0 = false;
        this.f1778C0 = -9223372036854775807L;
        this.f1780D0 = -9223372036854775807L;
        this.f1793L0 = -9223372036854775807L;
        this.f1835x0 = 0;
        this.f1837y0 = 0;
        this.f1833w0 = this.f1831v0 ? 1 : 0;
    }

    protected void H1() {
        G1();
        this.f1790I0 = null;
        this.f1802X = null;
        this.f1804Z = null;
        this.f1798T = null;
        this.f1799U = null;
        this.f1800V = false;
        this.f1776B0 = false;
        this.f1801W = -1.0f;
        this.f1805a0 = 0;
        this.f1806b0 = false;
        this.f1807c0 = false;
        this.f1808d0 = false;
        this.f1809e0 = false;
        this.f1810f0 = false;
        this.f1811g0 = false;
        this.f1812h0 = false;
        this.f1815k0 = false;
        this.f1816l0 = false;
        this.f1831v0 = false;
        this.f1833w0 = 0;
    }

    @Override // androidx.media3.exoplayer.t0
    public void I(float f10, float f11) throws C1221h {
        this.f1795Q = f10;
        this.f1796R = f11;
        V1(this.f1798T);
    }

    protected final boolean K0() throws C1221h {
        boolean zL0 = L0();
        if (zL0) {
            n1();
        }
        return zL0;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.u0
    public final int L() {
        return 8;
    }

    protected boolean L0() {
        if (this.f1797S == null) {
            return false;
        }
        int i10 = this.f1837y0;
        if (i10 == 3 || this.f1807c0 || ((this.f1808d0 && !this.f1776B0) || (this.f1809e0 && this.f1774A0))) {
            E1();
            return true;
        }
        if (i10 == 2) {
            int i11 = N.f33109a;
            AbstractC2240a.g(i11 >= 23);
            if (i11 >= 23) {
                try {
                    W1();
                } catch (C1221h e10) {
                    p191o0.q.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    E1();
                    return true;
                }
            }
        }
        J0();
        return false;
    }

    protected final void M1() {
        this.f1788H0 = true;
    }

    protected final j N0() {
        return this.f1797S;
    }

    protected final void N1(C1221h c1221h) {
        this.f1790I0 = c1221h;
    }

    protected int O0(p269u0.f fVar) {
        return 0;
    }

    protected final m P0() {
        return this.f1804Z;
    }

    protected boolean Q0() {
        return false;
    }

    protected boolean Q1(m mVar) {
        return true;
    }

    protected abstract float R0(float f10, C2212t c2212t, C2212t[] c2212tArr);

    protected boolean R1() {
        return false;
    }

    protected final MediaFormat S0() {
        return this.f1799U;
    }

    protected boolean S1(C2212t c2212t) {
        return false;
    }

    protected abstract List T0(w wVar, C2212t c2212t, boolean z10);

    protected abstract int T1(w wVar, C2212t c2212t);

    protected long U0(boolean z10, long j10, long j11) {
        return super.D(j10, j11);
    }

    protected long V0() {
        return this.f1780D0;
    }

    protected abstract j.a W0(m mVar, C2212t c2212t, MediaCrypto mediaCrypto, float f10);

    protected final long X0() {
        return this.f1792K0.f1849c;
    }

    protected final void X1(long j10) {
        C2212t c2212t = (C2212t) this.f1792K0.f1850d.j(j10);
        if (c2212t == null && this.f1794M0 && this.f1799U != null) {
            c2212t = (C2212t) this.f1792K0.f1850d.i();
        }
        if (c2212t != null) {
            this.f1779D = c2212t;
        } else if (!this.f1800V || this.f1779D == null) {
            return;
        }
        t1((C2212t) AbstractC2240a.e(this.f1779D), this.f1799U);
        this.f1800V = false;
        this.f1794M0 = false;
    }

    protected final long Y0() {
        return this.f1792K0.f1848b;
    }

    protected float Z0() {
        return this.f1795Q;
    }

    @Override // androidx.media3.exoplayer.u0
    public final int a(C2212t c2212t) throws C1221h {
        try {
            return T1(this.f1824s, c2212t);
        } catch (F.c e10) {
            throw R(e10, c2212t, 4002);
        }
    }

    protected final t0.a a1() {
        return this.f1785G;
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean b() {
        if (this.f1777C == null) {
            return false;
        }
        if (a0() || c1()) {
            return true;
        }
        return this.f1817m0 != -9223372036854775807L && T().c() < this.f1817m0;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        this.f1777C = null;
        L1(f.f1846e);
        this.f1773A.clear();
        L0();
    }

    protected abstract void b1(p269u0.f fVar);

    @Override // androidx.media3.exoplayer.t0
    public boolean c() {
        return this.f1784F0;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void c0(boolean z10, boolean z11) {
        this.f1791J0 = new p282v0.k();
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) throws C1221h {
        this.f1782E0 = false;
        this.f1784F0 = false;
        this.f1788H0 = false;
        if (this.f1825s0) {
            this.f1836y.g();
            this.f1834x.g();
            this.f1827t0 = false;
            this.f1775B.d();
        } else {
            K0();
        }
        if (this.f1792K0.f1850d.l() > 0) {
            this.f1786G0 = true;
        }
        this.f1792K0.f1850d.c();
        this.f1773A.clear();
    }

    @Override // androidx.media3.exoplayer.t0
    public void h(long j10, long j11) throws C1221h {
        boolean z10 = false;
        if (this.f1788H0) {
            this.f1788H0 = false;
            z1();
        }
        C1221h c1221h = this.f1790I0;
        if (c1221h != null) {
            this.f1790I0 = null;
            throw c1221h;
        }
        try {
            if (this.f1784F0) {
                F1();
                return;
            }
            if (this.f1777C != null || C1(2)) {
                n1();
                if (this.f1825s0) {
                    p191o0.I.a("bypassRender");
                    while (r0(j10, j11)) {
                    }
                    p191o0.I.b();
                } else if (this.f1797S != null) {
                    long jC = T().c();
                    p191o0.I.a("drainAndFeed");
                    while (G0(j10, j11) && P1(jC)) {
                    }
                    while (I0() && P1(jC)) {
                    }
                    p191o0.I.b();
                } else {
                    this.f1791J0.f36315d += o0(j10);
                    C1(1);
                }
                this.f1791J0.c();
            }
        } catch (IllegalStateException e10) {
            if (!k1(e10)) {
                throw e10;
            }
            p1(e10);
            if (N.f33109a >= 21 && m1(e10)) {
                z10 = true;
            }
            if (z10) {
                E1();
            }
            l lVarB0 = B0(e10, P0());
            throw S(lVarB0, this.f1777C, z10, lVarB0.f1759c == 1101 ? 4006 : 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void h0() {
        try {
            C0();
            E1();
        } finally {
            O1(null);
        }
    }

    protected final boolean h1() {
        return this.f1825s0;
    }

    protected final boolean i1(C2212t c2212t) {
        return this.f1783F == null && S1(c2212t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // androidx.media3.exoplayer.AbstractC1217d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void k0(p152l0.C2212t[] r13, long r14, long r16, J0.D.b r18) {
        /*
            r12 = this;
            E0.t$f r13 = r12.f1792K0
            long r0 = r13.f1849c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            E0.t$f r4 = new E0.t$f
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.L1(r4)
            return
        L1e:
            java.util.ArrayDeque r13 = r12.f1773A
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L52
            long r0 = r12.f1778C0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L36
            long r4 = r12.f1793L0
            int r13 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r13 == 0) goto L52
            int r13 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r13 < 0) goto L52
        L36:
            E0.t$f r5 = new E0.t$f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.L1(r5)
            E0.t$f r13 = r12.f1792K0
            long r13 = r13.f1849c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.w1()
        L51:
            return
        L52:
            java.util.ArrayDeque r13 = r12.f1773A
            E0.t$f r5 = new E0.t$f
            long r6 = r12.f1778C0
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.t.k0(l0.t[], long, long, J0.D$b):void");
    }

    protected final void n1() throws C1221h {
        C2212t c2212t;
        if (this.f1797S != null || this.f1825s0 || (c2212t = this.f1777C) == null) {
            return;
        }
        if (i1(c2212t)) {
            e1(c2212t);
            return;
        }
        K1(this.f1783F);
        if (this.f1781E == null || g1()) {
            try {
                InterfaceC0681m interfaceC0681m = this.f1781E;
                o1(this.f1787H, interfaceC0681m != null && interfaceC0681m.h((String) AbstractC2240a.i(c2212t.f31420n)));
            } catch (d e10) {
                throw R(e10, c2212t, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f1787H;
        if (mediaCrypto == null || this.f1797S != null) {
            return;
        }
        mediaCrypto.release();
        this.f1787H = null;
    }

    protected abstract void p1(Exception exc);

    protected abstract void q1(String str, j.a aVar, long j10, long j11);

    protected abstract void r1(String str);

    protected abstract p282v0.l s0(m mVar, C2212t c2212t, C2212t c2212t2);

    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    protected p282v0.l s1(p282v0.A a10) throws C1221h {
        int i10;
        boolean z10 = true;
        this.f1786G0 = true;
        C2212t c2212tK = (C2212t) AbstractC2240a.e(a10.f36293b);
        String str = c2212tK.f31420n;
        if (str == null) {
            throw R(new IllegalArgumentException("Sample MIME type is null."), c2212tK, 4005);
        }
        if (Objects.equals(str, "video/av01") && !c2212tK.f31423q.isEmpty()) {
            c2212tK = c2212tK.a().b0(null).K();
        }
        C2212t c2212t = c2212tK;
        O1(a10.f36292a);
        this.f1777C = c2212t;
        if (this.f1825s0) {
            this.f1829u0 = true;
            return null;
        }
        j jVar = this.f1797S;
        if (jVar == null) {
            this.f1802X = null;
            n1();
            return null;
        }
        m mVar = (m) AbstractC2240a.e(this.f1804Z);
        C2212t c2212t2 = (C2212t) AbstractC2240a.e(this.f1798T);
        if (H0(mVar, c2212t, this.f1781E, this.f1783F)) {
            E0();
            return new p282v0.l(mVar.f1760a, c2212t2, c2212t, 0, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        }
        boolean z11 = this.f1783F != this.f1781E;
        AbstractC2240a.g(!z11 || N.f33109a >= 23);
        p282v0.l lVarS0 = s0(mVar, c2212t2, c2212t);
        int i11 = lVarS0.f36327d;
        if (i11 != 0) {
            i10 = 16;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (V1(c2212t)) {
                        this.f1798T = c2212t;
                        if (z11 && !F0()) {
                            i10 = 2;
                        }
                    }
                } else if (V1(c2212t)) {
                    this.f1831v0 = true;
                    this.f1833w0 = 1;
                    int i12 = this.f1805a0;
                    if (i12 != 2 && (i12 != 1 || c2212t.f31426t != c2212t2.f31426t || c2212t.f31427u != c2212t2.f31427u)) {
                        z10 = false;
                    }
                    this.f1813i0 = z10;
                    this.f1798T = c2212t;
                    if (z11 && !F0()) {
                        i10 = 2;
                    }
                }
            } else if (V1(c2212t)) {
                this.f1798T = c2212t;
                if (!z11 ? !D0() : !F0()) {
                    i10 = 2;
                }
            }
            return (lVarS0.f36327d != 0 || (this.f1797S == jVar && this.f1837y0 != 3)) ? lVarS0 : new p282v0.l(mVar.f1760a, c2212t2, c2212t, 0, i10);
        }
        E0();
        i10 = 0;
        if (lVarS0.f36327d != 0) {
        }
    }

    protected abstract void t1(C2212t c2212t, MediaFormat mediaFormat);

    @Override // androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.r0.b
    public void v(int i10, Object obj) {
        if (i10 == 11) {
            this.f1785G = (t0.a) obj;
        } else {
            super.v(i10, obj);
        }
    }

    protected void v1(long j10) {
        this.f1793L0 = j10;
        while (!this.f1773A.isEmpty() && j10 >= ((f) this.f1773A.peek()).f1847a) {
            L1((f) AbstractC2240a.e((f) this.f1773A.poll()));
            w1();
        }
    }

    public static class d extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m f1842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f1843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final d f1844e;

        public d(C2212t c2212t, Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + c2212t, th, c2212t.f31420n, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public d c(d dVar) {
            return new d(getMessage(), getCause(), this.f1840a, this.f1841b, this.f1842c, this.f1843d, dVar);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public d(C2212t c2212t, Throwable th, boolean z10, m mVar) {
            this("Decoder init failed: " + mVar.f1760a + ", " + c2212t, th, c2212t.f31420n, z10, mVar, N.f33109a >= 21 ? d(th) : null, null);
        }

        private d(String str, Throwable th, String str2, boolean z10, m mVar, String str3, d dVar) {
            super(str, th);
            this.f1840a = str2;
            this.f1841b = z10;
            this.f1842c = mVar;
            this.f1843d = str3;
            this.f1844e = dVar;
        }
    }

    protected void F1() {
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void i0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void j0() {
    }

    protected void w1() {
    }

    protected void u1(long j10) {
    }

    protected void x1(p269u0.f fVar) {
    }

    protected void y1(C2212t c2212t) {
    }
}
