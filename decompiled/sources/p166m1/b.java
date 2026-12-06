package p166m1;

import S0.AbstractC0869a;
import S0.AbstractC0870b;
import S0.AbstractC0871c;
import S0.AbstractC0886s;
import S0.C0872d;
import S0.C0882n;
import S0.H;
import S0.S;
import android.util.Pair;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p152l0.A;
import p152l0.C;
import p152l0.C2203j;
import p152l0.C2208o;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2244e;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f32017a = N.z0("OpusHead");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f32021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f32022e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final B f32023f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final B f32024g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f32025h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f32026i;

        public a(B b10, B b11, boolean z10) throws C {
            this.f32024g = b10;
            this.f32023f = b11;
            this.f32022e = z10;
            b11.U(12);
            this.f32018a = b11.L();
            b10.U(12);
            this.f32026i = b10.L();
            AbstractC0886s.a(b10.q() == 1, "first_chunk must be 1");
            this.f32019b = -1;
        }

        public boolean a() {
            int i10 = this.f32019b + 1;
            this.f32019b = i10;
            if (i10 == this.f32018a) {
                return false;
            }
            this.f32021d = this.f32022e ? this.f32023f.M() : this.f32023f.J();
            if (this.f32019b == this.f32025h) {
                this.f32020c = this.f32024g.L();
                this.f32024g.V(4);
                int i11 = this.f32026i - 1;
                this.f32026i = i11;
                this.f32025h = i11 > 0 ? this.f32024g.L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: m1.b$b, reason: collision with other inner class name */
    private static final class C0585b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f32028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f32029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f32030d;

        public C0585b(String str, byte[] bArr, long j10, long j11) {
            this.f32027a = str;
            this.f32028b = bArr;
            this.f32029c = j10;
            this.f32030d = j11;
        }
    }

    private interface c {
        int a();

        int b();

        int c();
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t[] f32031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C2212t f32032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32034d = 0;

        public d(int i10) {
            this.f32031a = new t[i10];
        }
    }

    static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f32035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final B f32037c;

        public e(m1.a.b bVar, C2212t c2212t) {
            B b10 = bVar.f32016b;
            this.f32037c = b10;
            b10.U(12);
            int iL = b10.L();
            if ("audio/raw".equals(c2212t.f31420n)) {
                int iN0 = N.n0(c2212t.f31398D, c2212t.f31396B);
                if (iL == 0 || iL % iN0 != 0) {
                    q.h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iN0 + ", stsz sample size: " + iL);
                    iL = iN0;
                }
            }
            this.f32035a = iL == 0 ? -1 : iL;
            this.f32036b = b10.L();
        }

        @Override // m1.b.c
        public int a() {
            int i10 = this.f32035a;
            return i10 == -1 ? this.f32037c.L() : i10;
        }

        @Override // m1.b.c
        public int b() {
            return this.f32035a;
        }

        @Override // m1.b.c
        public int c() {
            return this.f32036b;
        }
    }

    static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B f32038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f32040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f32041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f32042e;

        public f(m1.a.b bVar) {
            B b10 = bVar.f32016b;
            this.f32038a = b10;
            b10.U(12);
            this.f32040c = b10.L() & SetSpanOperation.SPAN_MAX_PRIORITY;
            this.f32039b = b10.L();
        }

        @Override // m1.b.c
        public int a() {
            int i10 = this.f32040c;
            if (i10 == 8) {
                return this.f32038a.H();
            }
            if (i10 == 16) {
                return this.f32038a.N();
            }
            int i11 = this.f32041d;
            this.f32041d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f32042e & 15;
            }
            int iH = this.f32038a.H();
            this.f32042e = iH;
            return (iH & 240) >> 4;
        }

        @Override // m1.b.c
        public int b() {
            return -1;
        }

        @Override // m1.b.c
        public int c() {
            return this.f32039b;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f32043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f32044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f32045c;

        public g(int i10, long j10, int i11) {
            this.f32043a = i10;
            this.f32044b = j10;
            this.f32045c = i11;
        }
    }

    private static s A(p166m1.a.C0584a c0584a, m1.a.b bVar, long j10, C2208o c2208o, boolean z10, boolean z11) throws C {
        long[] jArr;
        long[] jArr2;
        p166m1.a.C0584a c0584aF;
        Pair pairJ;
        p166m1.a.C0584a c0584a2 = (p166m1.a.C0584a) AbstractC2240a.e(c0584a.f(1835297121));
        int iE = e(m(((m1.a.b) AbstractC2240a.e(c0584a2.g(1751411826))).f32016b));
        if (iE == -1) {
            return null;
        }
        g gVarZ = z(((m1.a.b) AbstractC2240a.e(c0584a.g(1953196132))).f32016b);
        long j11 = j10 == -9223372036854775807L ? gVarZ.f32044b : j10;
        long j12 = r(bVar.f32016b).f33533c;
        long jH1 = j11 != -9223372036854775807L ? N.h1(j11, 1000000L, j12) : -9223372036854775807L;
        p166m1.a.C0584a c0584a3 = (p166m1.a.C0584a) AbstractC2240a.e(((p166m1.a.C0584a) AbstractC2240a.e(c0584a2.f(1835626086))).f(1937007212));
        Pair pairO = o(((m1.a.b) AbstractC2240a.e(c0584a2.g(1835296868))).f32016b);
        m1.a.b bVarG = c0584a3.g(1937011556);
        if (bVarG == null) {
            throw C.a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d dVarX = x(bVarG.f32016b, gVarZ.f32043a, gVarZ.f32045c, (String) pairO.second, c2208o, z11);
        if (z10 || (c0584aF = c0584a.f(1701082227)) == null || (pairJ = j(c0584aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairJ.first;
            jArr2 = (long[]) pairJ.second;
            jArr = jArr3;
        }
        if (dVarX.f32032b == null) {
            return null;
        }
        return new s(gVarZ.f32043a, iE, ((Long) pairO.first).longValue(), j12, jH1, dVarX.f32032b, dVarX.f32034d, dVarX.f32031a, dVarX.f32033c, jArr, jArr2);
    }

    public static List B(p166m1.a.C0584a c0584a, S0.B b10, long j10, C2208o c2208o, boolean z10, boolean z11, K6.f fVar) {
        s sVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c0584a.f32015d.size(); i10++) {
            p166m1.a.C0584a c0584a2 = (p166m1.a.C0584a) c0584a.f32015d.get(i10);
            if (c0584a2.f32012a == 1953653099 && (sVar = (s) fVar.apply(A(c0584a2, (m1.a.b) AbstractC2240a.e(c0584a.g(1836476516)), j10, c2208o, z10, z11))) != null) {
                arrayList.add(w(sVar, (p166m1.a.C0584a) AbstractC2240a.e(((p166m1.a.C0584a) AbstractC2240a.e(((p166m1.a.C0584a) AbstractC2240a.e(c0584a2.f(1835297121))).f(1835626086))).f(1937007212)), b10));
            }
        }
        return arrayList;
    }

    public static A C(m1.a.b bVar) {
        B b10 = bVar.f32016b;
        b10.U(8);
        A a10 = new A(new A.b[0]);
        while (b10.a() >= 8) {
            int iF = b10.f();
            int iQ = b10.q();
            int iQ2 = b10.q();
            if (iQ2 == 1835365473) {
                b10.U(iF);
                a10 = a10.j(D(b10, iF + iQ));
            } else if (iQ2 == 1936553057) {
                b10.U(iF);
                a10 = a10.j(q.b(b10, iF + iQ));
            } else if (iQ2 == -1451722374) {
                a10 = a10.j(F(b10));
            }
            b10.U(iF + iQ);
        }
        return a10;
    }

    private static A D(B b10, int i10) {
        b10.V(8);
        f(b10);
        while (b10.f() < i10) {
            int iF = b10.f();
            int iQ = b10.q();
            if (b10.q() == 1768715124) {
                b10.U(iF);
                return n(b10, iF + iQ);
            }
            b10.U(iF + iQ);
        }
        return null;
    }

    private static void E(B b10, int i10, int i11, int i12, int i13, int i14, C2208o c2208o, d dVar, int i15) throws C {
        String str;
        int i16;
        int i17;
        int i18;
        int i19 = i11;
        int i20 = i12;
        C2208o c2208oO = c2208o;
        d dVar2 = dVar;
        b10.U(i19 + 16);
        b10.V(16);
        int iN = b10.N();
        int iN2 = b10.N();
        b10.V(50);
        int iF = b10.f();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair pairU = u(b10, i19, i20);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                c2208oO = c2208oO == null ? null : c2208oO.o(((t) pairU.second).f32176b);
                dVar2.f32031a[i15] = (t) pairU.second;
            }
            b10.U(iF);
        }
        String str2 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fS = 1.0f;
        int i21 = 8;
        int i22 = 8;
        List listX = null;
        String str3 = null;
        byte[] bArrT = null;
        int i23 = -1;
        int i24 = -1;
        int iJ = -1;
        int i25 = -1;
        int iK = -1;
        ByteBuffer byteBufferA = null;
        C0585b c0585bK = null;
        boolean z10 = false;
        while (iF - i19 < i20) {
            b10.U(iF);
            int iF2 = b10.f();
            int iQ = b10.q();
            if (iQ == 0 && b10.f() - i19 == i20) {
                break;
            }
            AbstractC0886s.a(iQ > 0, "childAtomSize must be positive");
            int iQ2 = b10.q();
            if (iQ2 == 1635148611) {
                AbstractC0886s.a(str == null, null);
                b10.U(iF2 + 8);
                C0872d c0872dB = C0872d.b(b10);
                List list = c0872dB.f6674a;
                dVar2.f32033c = c0872dB.f6675b;
                if (!z10) {
                    fS = c0872dB.f6684k;
                }
                String str4 = c0872dB.f6685l;
                int i26 = c0872dB.f6683j;
                int i27 = c0872dB.f6680g;
                int i28 = c0872dB.f6681h;
                int i29 = c0872dB.f6682i;
                int i30 = c0872dB.f6678e;
                c2208oO = c2208oO;
                iF = iF;
                iIntValue = iIntValue;
                str2 = str2;
                i24 = i26;
                iJ = i27;
                i25 = i28;
                iK = i29;
                i22 = c0872dB.f6679f;
                i21 = i30;
                listX = list;
                str = "video/avc";
                str3 = str4;
            } else if (iQ2 == 1752589123) {
                AbstractC0886s.a(str == null, null);
                b10.U(iF2 + 8);
                S0.C cA = S0.C.a(b10);
                List list2 = cA.f6570a;
                dVar2.f32033c = cA.f6571b;
                if (!z10) {
                    fS = cA.f6579j;
                }
                int i31 = cA.f6580k;
                String str5 = cA.f6581l;
                int i32 = cA.f6576g;
                c2208oO = c2208oO;
                iF = iF;
                i24 = i31;
                iIntValue = iIntValue;
                str2 = str2;
                iJ = i32;
                i25 = cA.f6577h;
                iK = cA.f6578i;
                str = "video/hevc";
                i21 = cA.f6574e;
                str3 = str5;
                listX = list2;
                i22 = cA.f6575f;
            } else {
                if (iQ2 == 1685480259 || iQ2 == 1685485123) {
                    c2208oO = c2208oO;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i16 = i21;
                    i17 = iJ;
                    i18 = iK;
                    C0882n c0882nA = C0882n.a(b10);
                    if (c0882nA != null) {
                        str = "video/dolby-vision";
                        str3 = c0882nA.f6754c;
                    }
                } else if (iQ2 == 1987076931) {
                    AbstractC0886s.a(str == null, null);
                    String str6 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    b10.U(iF2 + 12);
                    b10.V(2);
                    int iH = b10.H();
                    int i33 = iH >> 4;
                    boolean z11 = (iH & 1) != 0;
                    int iH2 = b10.H();
                    int iH3 = b10.H();
                    iJ = C2203j.j(iH2);
                    i25 = z11 ? 1 : 2;
                    iK = C2203j.k(iH3);
                    c2208oO = c2208oO;
                    iF = iF;
                    i21 = i33;
                    i22 = i21;
                    iIntValue = iIntValue;
                    str2 = str2;
                    str = str6;
                } else if (iQ2 == 1635135811) {
                    int i34 = iQ - 8;
                    byte[] bArr = new byte[i34];
                    b10.l(bArr, 0, i34);
                    listX = AbstractC1768x.x(bArr);
                    b10.U(iF2 + 8);
                    C2203j c2203jH = h(b10);
                    int i35 = c2203jH.f31326e;
                    int i36 = c2203jH.f31327f;
                    int i37 = c2203jH.f31322a;
                    int i38 = c2203jH.f31323b;
                    iK = c2203jH.f31324c;
                    c2208oO = c2208oO;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    iJ = i37;
                    i25 = i38;
                    str = "video/av01";
                    i21 = i35;
                    i22 = i36;
                } else if (iQ2 == 1668050025) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer = byteBufferA;
                    byteBuffer.position(21);
                    byteBuffer.putShort(b10.D());
                    byteBuffer.putShort(b10.D());
                    byteBufferA = byteBuffer;
                } else if (iQ2 == 1835295606) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer2 = byteBufferA;
                    short sD = b10.D();
                    short sD2 = b10.D();
                    short sD3 = b10.D();
                    short sD4 = b10.D();
                    short sD5 = b10.D();
                    short sD6 = b10.D();
                    short sD7 = b10.D();
                    int i39 = i21;
                    short sD8 = b10.D();
                    long J10 = b10.J();
                    long J11 = b10.J();
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(sD5);
                    byteBuffer2.putShort(sD6);
                    byteBuffer2.putShort(sD);
                    byteBuffer2.putShort(sD2);
                    byteBuffer2.putShort(sD3);
                    byteBuffer2.putShort(sD4);
                    byteBuffer2.putShort(sD7);
                    byteBuffer2.putShort(sD8);
                    byteBuffer2.putShort((short) (J10 / 10000));
                    byteBuffer2.putShort((short) (J11 / 10000));
                    byteBufferA = byteBuffer2;
                    i21 = i39;
                } else {
                    c2208oO = c2208oO;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i16 = i21;
                    if (iQ2 == 1681012275) {
                        AbstractC0886s.a(str == null, null);
                        str = str2;
                    } else if (iQ2 == 1702061171) {
                        AbstractC0886s.a(str == null, null);
                        c0585bK = k(b10, iF2);
                        String str7 = c0585bK.f32027a;
                        byte[] bArr2 = c0585bK.f32028b;
                        if (bArr2 != null) {
                            listX = AbstractC1768x.x(bArr2);
                        }
                        str = str7;
                    } else if (iQ2 == 1885434736) {
                        fS = s(b10, iF2);
                        i21 = i16;
                        z10 = true;
                    } else if (iQ2 == 1937126244) {
                        bArrT = t(b10, iF2, iQ);
                    } else if (iQ2 == 1936995172) {
                        int iH4 = b10.H();
                        b10.V(3);
                        if (iH4 == 0) {
                            int iH5 = b10.H();
                            if (iH5 == 0) {
                                i23 = 0;
                            } else if (iH5 == 1) {
                                i23 = 1;
                            } else if (iH5 == 2) {
                                i23 = 2;
                            } else if (iH5 == 3) {
                                i23 = 3;
                            }
                        }
                    } else {
                        i17 = iJ;
                        if (iQ2 == 1668246642) {
                            i18 = iK;
                            if (i17 == -1 && i18 == -1) {
                                int iQ3 = b10.q();
                                if (iQ3 == 1852009592 || iQ3 == 1852009571) {
                                    int iN3 = b10.N();
                                    int iN4 = b10.N();
                                    b10.V(2);
                                    boolean z12 = iQ == 19 && (b10.H() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
                                    iJ = C2203j.j(iN3);
                                    i25 = z12 ? 1 : 2;
                                    iK = C2203j.k(iN4);
                                } else {
                                    q.h("AtomParsers", "Unsupported color type: " + p166m1.a.a(iQ3));
                                }
                            }
                            i21 = i16;
                        } else {
                            i18 = iK;
                        }
                    }
                    i21 = i16;
                }
                iK = i18;
                iJ = i17;
                i21 = i16;
            }
            iF += iQ;
            i19 = i11;
            i20 = i12;
            dVar2 = dVar;
            iIntValue = iIntValue;
            str2 = str2;
            c2208oO = c2208oO;
        }
        C2208o c2208o2 = c2208oO;
        int i40 = i21;
        int i41 = iJ;
        int i42 = iK;
        if (str == null) {
            return;
        }
        C2212t.b bVarP = new C2212t.b().Z(i13).o0(str).O(str3).v0(iN).Y(iN2).k0(fS).n0(i14).l0(bArrT).r0(i23).b0(listX).g0(i24).U(c2208o2).P(new C2203j.b().d(i41).c(i25).e(i42).f(byteBufferA != null ? byteBufferA.array() : null).g(i40).b(i22).a());
        if (c0585bK != null) {
            bVarP.M(com.google.common.primitives.f.l(c0585bK.f32029c)).j0(com.google.common.primitives.f.l(c0585bK.f32030d));
        }
        dVar.f32032b = bVarP.K();
    }

    private static A F(B b10) {
        short sD = b10.D();
        b10.V(2);
        String strE = b10.E(sD);
        int iMax = Math.max(strE.lastIndexOf(43), strE.lastIndexOf(45));
        try {
            return new A(new p204p0.b(Float.parseFloat(strE.substring(0, iMax)), Float.parseFloat(strE.substring(iMax, strE.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[N.p(4, 0, length)] && jArr[N.p(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static boolean c(int i10) {
        return i10 != 1;
    }

    private static int d(B b10, int i10, int i11, int i12) throws C {
        int iF = b10.f();
        AbstractC0886s.a(iF >= i11, null);
        while (iF - i11 < i12) {
            b10.U(iF);
            int iQ = b10.q();
            AbstractC0886s.a(iQ > 0, "childAtomSize must be positive");
            if (b10.q() == i10) {
                return iF;
            }
            iF += iQ;
        }
        return -1;
    }

    private static int e(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    public static void f(B b10) {
        int iF = b10.f();
        b10.V(4);
        if (b10.q() != 1751411826) {
            iF += 4;
        }
        b10.U(iF);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01be  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01db  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:142:0x0201  */
    /* JADX WARN: Code duplicated, block: B:145:0x021e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0224  */
    /* JADX WARN: Code duplicated, block: B:151:0x023e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0243  */
    /* JADX WARN: Code duplicated, block: B:155:0x024e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0258  */
    /* JADX WARN: Code duplicated, block: B:158:0x025d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0268  */
    /* JADX WARN: Code duplicated, block: B:164:0x0276  */
    /* JADX WARN: Code duplicated, block: B:199:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:201:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:208:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:228:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    private static void g(B b10, int i10, int i11, int i12, int i13, String str, boolean z10, C2208o c2208o, d dVar, int i14) throws C {
        int iN;
        int i15;
        int iN2;
        int I10;
        int iQ;
        int i16;
        String str2;
        String str3;
        int i17;
        String str4;
        List listX;
        String str5;
        C0585b c0585bK;
        int iQ2;
        boolean z11;
        int iQ3;
        String str6;
        int iD;
        byte[] bArr;
        char c10;
        int iH;
        byte[] bArr2;
        int iH2;
        String str7;
        byte[] bArr3;
        AbstractC1768x abstractC1768xY;
        int i18 = i12;
        C2208o c2208oO = c2208o;
        b10.U(i11 + 16);
        if (z10) {
            iN = b10.N();
            b10.V(6);
        } else {
            b10.V(8);
            iN = 0;
        }
        if (iN == 0 || iN == 1) {
            i15 = 2;
            iN2 = b10.N();
            b10.V(6);
            I10 = b10.I();
            b10.U(b10.f() - 4);
            iQ = b10.q();
            if (iN == 1) {
                b10.V(16);
            }
            i16 = -1;
        } else {
            if (iN != 2) {
                return;
            }
            b10.V(16);
            I10 = (int) Math.round(b10.o());
            iN2 = b10.L();
            b10.V(4);
            int iL = b10.L();
            int iL2 = b10.L();
            boolean z12 = (iL2 & 1) != 0;
            boolean z13 = (iL2 & 2) != 0;
            i15 = 2;
            if (z12) {
                if (iL == 32) {
                    i16 = 4;
                } else {
                    i16 = -1;
                }
            } else if (iL == 8) {
                i16 = 3;
            } else if (iL == 16) {
                i16 = z13 ? 268435456 : 2;
            } else if (iL == 24) {
                i16 = z13 ? 1342177280 : 21;
            } else if (iL == 32) {
                i16 = z13 ? 1610612736 : 22;
            } else {
                i16 = -1;
            }
            b10.V(8);
            iQ = 0;
        }
        int iF = b10.f();
        int iIntValue = i10;
        if (iIntValue == 1701733217) {
            Pair pairU = u(b10, i11, i18);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                c2208oO = c2208oO == null ? null : c2208oO.o(((t) pairU.second).f32176b);
                dVar.f32031a[i14] = (t) pairU.second;
            }
            b10.U(iF);
        }
        String str8 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue == 1936684916) {
                    i17 = i15;
                } else if (iIntValue == 1953984371) {
                    i17 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i16 == -1) {
                        i17 = i15;
                    } else {
                        i17 = i16;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    i17 = i16;
                    str3 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i17 = i16;
                    str3 = null;
                }
                str4 = str3;
                listX = null;
                str5 = null;
                c0585bK = null;
                while (iF - i11 < i18) {
                    b10.U(iF);
                    iQ2 = b10.q();
                    if (iQ2 > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    int i19 = i17;
                    AbstractC0886s.a(z11, "childAtomSize must be positive");
                    iQ3 = b10.q();
                    if (iQ3 == 1835557187) {
                        b10.U(iF + 8);
                        b10.V(1);
                        iH2 = b10.H();
                        b10.V(1);
                        if (Objects.equals(str4, str8)) {
                            str7 = String.format("mhm1.%02X", Integer.valueOf(iH2));
                        } else {
                            str7 = String.format("mha1.%02X", Integer.valueOf(iH2));
                        }
                        String str9 = str7;
                        int iN3 = b10.N();
                        bArr3 = new byte[iN3];
                        b10.l(bArr3, 0, iN3);
                        if (listX == null) {
                            abstractC1768xY = AbstractC1768x.x(bArr3);
                        } else {
                            abstractC1768xY = AbstractC1768x.y(bArr3, (byte[]) listX.get(0));
                        }
                        listX = abstractC1768xY;
                        str5 = str9;
                    } else {
                        if (iQ3 == 1835557200) {
                            b10.U(iF + 8);
                            iH = b10.H();
                            if (iH > 0) {
                                bArr2 = new byte[iH];
                                str6 = str8;
                                b10.l(bArr2, 0, iH);
                                if (listX == null) {
                                    listX = AbstractC1768x.x(bArr2);
                                } else {
                                    listX = AbstractC1768x.y((byte[]) listX.get(0), bArr2);
                                }
                            }
                        } else {
                            str6 = str8;
                            if (iQ3 != 1702061171 || (z10 && iQ3 == 2002876005)) {
                                if (iQ3 == 1702061171) {
                                    iD = iF;
                                } else {
                                    iD = d(b10, 1702061171, iF, iQ2);
                                }
                                if (iD != -1) {
                                    c0585bK = k(b10, iD);
                                    str4 = c0585bK.f32027a;
                                    bArr = c0585bK.f32028b;
                                    if (bArr != null) {
                                        if ("audio/vorbis".equals(str4)) {
                                            listX = S.e(bArr);
                                        } else {
                                            if ("audio/mp4a-latm".equals(str4)) {
                                                AbstractC0869a.b bVarF = AbstractC0869a.f(bArr);
                                                int i20 = bVarF.f6652a;
                                                int i21 = bVarF.f6653b;
                                                str5 = bVarF.f6654c;
                                                I10 = i20;
                                                iN2 = i21;
                                            }
                                            listX = AbstractC1768x.x(bArr);
                                        }
                                    }
                                }
                            } else {
                                if (iQ3 == 1684103987) {
                                    b10.U(iF + 8);
                                    dVar.f32032b = AbstractC0870b.d(b10, Integer.toString(i13), str, c2208oO);
                                } else if (iQ3 == 1684366131) {
                                    b10.U(iF + 8);
                                    dVar.f32032b = AbstractC0870b.h(b10, Integer.toString(i13), str, c2208oO);
                                } else if (iQ3 == 1684103988) {
                                    b10.U(iF + 8);
                                    dVar.f32032b = AbstractC0871c.b(b10, Integer.toString(i13), str, c2208oO);
                                } else if (iQ3 == 1684892784) {
                                    if (iQ <= 0) {
                                        throw C.a("Invalid sample rate for Dolby TrueHD MLP stream: " + iQ, null);
                                    }
                                    I10 = iQ;
                                    iN2 = i15;
                                } else if (iQ3 == 1684305011 || iQ3 == 1969517683) {
                                    c10 = 24931;
                                    dVar.f32032b = new C2212t.b().Z(i13).o0(str4).N(iN2).p0(I10).U(c2208oO).e0(str).K();
                                } else if (iQ3 == 1682927731) {
                                    int i22 = iQ2 - 8;
                                    byte[] bArr4 = f32017a;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i22);
                                    b10.U(iF + 8);
                                    b10.l(bArrCopyOf, bArr4.length, i22);
                                    listX = H.a(bArrCopyOf);
                                } else if (iQ3 == 1684425825) {
                                    byte[] bArr5 = new byte[iQ2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[i15] = 97;
                                    bArr5[3] = 67;
                                    b10.U(iF + 12);
                                    b10.l(bArr5, 4, iQ2 - 12);
                                    listX = AbstractC1768x.x(bArr5);
                                } else {
                                    c10 = 24931;
                                    if (iQ3 == 1634492771) {
                                        int i23 = iQ2 - 12;
                                        byte[] bArr6 = new byte[i23];
                                        b10.U(iF + 12);
                                        b10.l(bArr6, 0, i23);
                                        Pair pairG = AbstractC2244e.g(bArr6);
                                        int iIntValue2 = ((Integer) pairG.first).intValue();
                                        int iIntValue3 = ((Integer) pairG.second).intValue();
                                        listX = AbstractC1768x.x(bArr6);
                                        I10 = iIntValue2;
                                        iN2 = iIntValue3;
                                    }
                                }
                                c10 = 24931;
                            }
                            iF += iQ2;
                            i18 = i12;
                            i17 = i19;
                            str8 = str6;
                        }
                        iF += iQ2;
                        i18 = i12;
                        i17 = i19;
                        str8 = str6;
                    }
                    str6 = str8;
                    iF += iQ2;
                    i18 = i12;
                    i17 = i19;
                    str8 = str6;
                }
                int i24 = i17;
                if (dVar.f32032b == null || str4 == null) {
                }
                C2212t.b bVarE0 = new C2212t.b().Z(i13).o0(str4).O(str5).N(iN2).p0(I10).i0(i24).b0(listX).U(c2208oO).e0(str);
                if (c0585bK != null) {
                    bVarE0.M(com.google.common.primitives.f.l(c0585bK.f32029c)).j0(com.google.common.primitives.f.l(c0585bK.f32030d));
                }
                dVar.f32032b = bVarE0.K();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i17 = i16;
        str4 = str3;
        listX = null;
        str5 = null;
        c0585bK = null;
        while (iF - i11 < i18) {
            b10.U(iF);
            iQ2 = b10.q();
            if (iQ2 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i110 = i17;
            AbstractC0886s.a(z11, "childAtomSize must be positive");
            iQ3 = b10.q();
            if (iQ3 == 1835557187) {
                b10.U(iF + 8);
                b10.V(1);
                iH2 = b10.H();
                b10.V(1);
                if (Objects.equals(str4, str8)) {
                    str7 = String.format("mhm1.%02X", Integer.valueOf(iH2));
                } else {
                    str7 = String.format("mha1.%02X", Integer.valueOf(iH2));
                }
                String str10 = str7;
                int iN4 = b10.N();
                bArr3 = new byte[iN4];
                b10.l(bArr3, 0, iN4);
                if (listX == null) {
                    abstractC1768xY = AbstractC1768x.x(bArr3);
                } else {
                    abstractC1768xY = AbstractC1768x.y(bArr3, (byte[]) listX.get(0));
                }
                listX = abstractC1768xY;
                str5 = str10;
            } else {
                if (iQ3 == 1835557200) {
                    b10.U(iF + 8);
                    iH = b10.H();
                    if (iH > 0) {
                        bArr2 = new byte[iH];
                        str6 = str8;
                        b10.l(bArr2, 0, iH);
                        if (listX == null) {
                            listX = AbstractC1768x.x(bArr2);
                        } else {
                            listX = AbstractC1768x.y((byte[]) listX.get(0), bArr2);
                        }
                    }
                } else {
                    str6 = str8;
                    if (iQ3 != 1702061171) {
                        if (iQ3 == 1702061171) {
                            iD = iF;
                        } else {
                            iD = d(b10, 1702061171, iF, iQ2);
                        }
                        if (iD != -1) {
                            c0585bK = k(b10, iD);
                            str4 = c0585bK.f32027a;
                            bArr = c0585bK.f32028b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listX = S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        AbstractC0869a.b bVarF2 = AbstractC0869a.f(bArr);
                                        int i25 = bVarF2.f6652a;
                                        int i26 = bVarF2.f6653b;
                                        str5 = bVarF2.f6654c;
                                        I10 = i25;
                                        iN2 = i26;
                                    }
                                    listX = AbstractC1768x.x(bArr);
                                }
                            }
                        }
                    } else {
                        if (iQ3 == 1702061171) {
                            iD = iF;
                        } else {
                            iD = d(b10, 1702061171, iF, iQ2);
                        }
                        if (iD != -1) {
                            c0585bK = k(b10, iD);
                            str4 = c0585bK.f32027a;
                            bArr = c0585bK.f32028b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listX = S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        AbstractC0869a.b bVarF3 = AbstractC0869a.f(bArr);
                                        int i27 = bVarF3.f6652a;
                                        int i28 = bVarF3.f6653b;
                                        str5 = bVarF3.f6654c;
                                        I10 = i27;
                                        iN2 = i28;
                                    }
                                    listX = AbstractC1768x.x(bArr);
                                }
                            }
                        }
                    }
                    iF += iQ2;
                    i18 = i12;
                    i17 = i110;
                    str8 = str6;
                }
                iF += iQ2;
                i18 = i12;
                i17 = i110;
                str8 = str6;
            }
            str6 = str8;
            iF += iQ2;
            i18 = i12;
            i17 = i110;
            str8 = str6;
        }
        int i29 = i17;
        if (dVar.f32032b == null) {
        }
    }

    private static C2203j h(B b10) {
        C2203j.b bVar = new C2203j.b();
        p191o0.A a10 = new p191o0.A(b10.e());
        a10.p(b10.f() * 8);
        a10.s(1);
        int iH = a10.h(3);
        a10.r(6);
        boolean zG = a10.g();
        boolean zG2 = a10.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        a10.r(13);
        a10.q();
        int iH2 = a10.h(4);
        if (iH2 != 1) {
            q.f("AtomParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (a10.g()) {
            q.f("AtomParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = a10.g();
        a10.q();
        if (zG3 && a10.h(8) > 127) {
            q.f("AtomParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = a10.h(3);
        a10.q();
        if (a10.g()) {
            q.f("AtomParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (a10.g()) {
            q.f("AtomParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (a10.g()) {
            q.f("AtomParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = a10.h(5);
        boolean z10 = false;
        for (int i10 = 0; i10 <= iH4; i10++) {
            a10.r(12);
            if (a10.h(5) > 7) {
                a10.q();
            }
        }
        int iH5 = a10.h(4);
        int iH6 = a10.h(4);
        a10.r(iH5 + 1);
        a10.r(iH6 + 1);
        if (a10.g()) {
            a10.r(7);
        }
        a10.r(7);
        boolean zG4 = a10.g();
        if (zG4) {
            a10.r(2);
        }
        if ((a10.g() ? 2 : a10.h(1)) > 0 && !a10.g()) {
            a10.r(1);
        }
        if (zG4) {
            a10.r(3);
        }
        a10.r(3);
        boolean zG5 = a10.g();
        if (iH3 == 2 && zG5) {
            a10.q();
        }
        if (iH3 != 1 && a10.g()) {
            z10 = true;
        }
        if (a10.g()) {
            int iH7 = a10.h(8);
            int iH8 = a10.h(8);
            bVar.d(C2203j.j(iH7)).c(((z10 || iH7 != 1 || iH8 != 13 || a10.h(8) != 0) ? a10.h(1) : 1) != 1 ? 2 : 1).e(C2203j.k(iH8));
        }
        return bVar.a();
    }

    static Pair i(B b10, int i10, int i11) throws C {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strE = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            b10.U(i12);
            int iQ = b10.q();
            int iQ2 = b10.q();
            if (iQ2 == 1718775137) {
                numValueOf = Integer.valueOf(b10.q());
            } else if (iQ2 == 1935894637) {
                b10.V(4);
                strE = b10.E(4);
            } else if (iQ2 == 1935894633) {
                i13 = i12;
                i14 = iQ;
            }
            i12 += iQ;
        }
        if (!"cenc".equals(strE) && !"cbc1".equals(strE) && !"cens".equals(strE) && !"cbcs".equals(strE)) {
            return null;
        }
        AbstractC0886s.a(numValueOf != null, "frma atom is mandatory");
        AbstractC0886s.a(i13 != -1, "schi atom is mandatory");
        t tVarV = v(b10, i13, i14, strE);
        AbstractC0886s.a(tVarV != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (t) N.i(tVarV));
    }

    private static Pair j(p166m1.a.C0584a c0584a) {
        m1.a.b bVarG = c0584a.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        B b10 = bVarG.f32016b;
        b10.U(8);
        int iC = p166m1.a.c(b10.q());
        int iL = b10.L();
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        for (int i10 = 0; i10 < iL; i10++) {
            jArr[i10] = iC == 1 ? b10.M() : b10.J();
            jArr2[i10] = iC == 1 ? b10.A() : b10.q();
            if (b10.D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            b10.V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static C0585b k(B b10, int i10) {
        b10.U(i10 + 12);
        b10.V(1);
        l(b10);
        b10.V(2);
        int iH = b10.H();
        if ((iH & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            b10.V(2);
        }
        if ((iH & 64) != 0) {
            b10.V(b10.H());
        }
        if ((iH & 32) != 0) {
            b10.V(2);
        }
        b10.V(1);
        l(b10);
        String strH = p152l0.B.h(b10.H());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new C0585b(strH, null, -1L, -1L);
        }
        b10.V(4);
        long J10 = b10.J();
        long J11 = b10.J();
        b10.V(1);
        int iL = l(b10);
        long j10 = J11;
        byte[] bArr = new byte[iL];
        b10.l(bArr, 0, iL);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new C0585b(strH, bArr, j10, J10 > 0 ? J10 : -1L);
    }

    private static int l(B b10) {
        int iH = b10.H();
        int i10 = iH & 127;
        while ((iH & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128) {
            iH = b10.H();
            i10 = (i10 << 7) | (iH & 127);
        }
        return i10;
    }

    private static int m(B b10) {
        b10.U(16);
        return b10.q();
    }

    private static A n(B b10, int i10) {
        b10.V(8);
        ArrayList arrayList = new ArrayList();
        while (b10.f() < i10) {
            A.b bVarC = j.c(b10);
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new A(arrayList);
    }

    private static Pair o(B b10) {
        b10.U(8);
        int iC = p166m1.a.c(b10.q());
        b10.V(iC == 0 ? 8 : 16);
        long J10 = b10.J();
        b10.V(iC == 0 ? 4 : 8);
        int iN = b10.N();
        return Pair.create(Long.valueOf(J10), "" + ((char) (((iN >> 10) & 31) + 96)) + ((char) (((iN >> 5) & 31) + 96)) + ((char) ((iN & 31) + 96)));
    }

    public static A p(p166m1.a.C0584a c0584a) {
        m1.a.b bVarG = c0584a.g(1751411826);
        m1.a.b bVarG2 = c0584a.g(1801812339);
        m1.a.b bVarG3 = c0584a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || m(bVarG.f32016b) != 1835299937) {
            return null;
        }
        B b10 = bVarG2.f32016b;
        b10.U(12);
        int iQ = b10.q();
        String[] strArr = new String[iQ];
        for (int i10 = 0; i10 < iQ; i10++) {
            int iQ2 = b10.q();
            b10.V(4);
            strArr[i10] = b10.E(iQ2 - 8);
        }
        B b11 = bVarG3.f32016b;
        b11.U(8);
        ArrayList arrayList = new ArrayList();
        while (b11.a() > 8) {
            int iF = b11.f();
            int iQ3 = b11.q();
            int iQ4 = b11.q() - 1;
            if (iQ4 < 0 || iQ4 >= iQ) {
                q.h("AtomParsers", "Skipped metadata with unknown key index: " + iQ4);
            } else {
                p204p0.a aVarH = j.h(b11, iF + iQ3, strArr[iQ4]);
                if (aVarH != null) {
                    arrayList.add(aVarH);
                }
            }
            b11.U(iF + iQ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new A(arrayList);
    }

    private static void q(B b10, int i10, int i11, int i12, d dVar) {
        b10.U(i11 + 16);
        if (i10 == 1835365492) {
            b10.B();
            String strB = b10.B();
            if (strB != null) {
                dVar.f32032b = new C2212t.b().Z(i12).o0(strB).K();
            }
        }
    }

    public static p204p0.c r(B b10) {
        long jA;
        long jA2;
        b10.U(8);
        if (p166m1.a.c(b10.q()) == 0) {
            jA = b10.J();
            jA2 = b10.J();
        } else {
            jA = b10.A();
            jA2 = b10.A();
        }
        return new p204p0.c(jA, jA2, b10.J());
    }

    private static float s(B b10, int i10) {
        b10.U(i10 + 8);
        return b10.L() / b10.L();
    }

    private static byte[] t(B b10, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            b10.U(i12);
            int iQ = b10.q();
            if (b10.q() == 1886547818) {
                return Arrays.copyOfRange(b10.e(), i12, iQ + i12);
            }
            i12 += iQ;
        }
        return null;
    }

    private static Pair u(B b10, int i10, int i11) throws C {
        Pair pairI;
        int iF = b10.f();
        while (iF - i10 < i11) {
            b10.U(iF);
            int iQ = b10.q();
            AbstractC0886s.a(iQ > 0, "childAtomSize must be positive");
            if (b10.q() == 1936289382 && (pairI = i(b10, iF, iQ)) != null) {
                return pairI;
            }
            iF += iQ;
        }
        return null;
    }

    private static t v(B b10, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            b10.U(i14);
            int iQ = b10.q();
            if (b10.q() == 1952804451) {
                int iC = p166m1.a.c(b10.q());
                b10.V(1);
                if (iC == 0) {
                    b10.V(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iH = b10.H();
                    i12 = iH & 15;
                    i13 = (iH & 240) >> 4;
                }
                boolean z10 = b10.H() == 1;
                int iH2 = b10.H();
                byte[] bArr2 = new byte[16];
                b10.l(bArr2, 0, 16);
                if (z10 && iH2 == 0) {
                    int iH3 = b10.H();
                    bArr = new byte[iH3];
                    b10.l(bArr, 0, iH3);
                }
                return new t(z10, str, iH2, bArr2, i13, i12, bArr);
            }
            i14 += iQ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    private static v w(s sVar, p166m1.a.C0584a c0584a, S0.B b10) throws C {
        c fVar;
        boolean z10;
        int iL;
        int iL2;
        int iL3;
        boolean z11;
        long j10;
        long[] jArrCopyOf;
        int i10;
        int i11;
        long j11;
        boolean z12;
        int[] iArr;
        long[] jArr;
        ?? r10;
        int[] iArr2;
        int[] iArr3;
        long j12;
        int[] iArr4;
        int i12;
        boolean z13;
        int i13;
        int i14;
        m1.a.b bVarG = c0584a.g(1937011578);
        if (bVarG != null) {
            fVar = new e(bVarG, sVar.f32169f);
        } else {
            m1.a.b bVarG2 = c0584a.g(1937013298);
            if (bVarG2 == null) {
                throw C.a("Track has no sample table size information", null);
            }
            fVar = new f(bVarG2);
        }
        int iC = fVar.c();
        if (iC == 0) {
            return new v(sVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        m1.a.b bVarG3 = c0584a.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = (m1.a.b) AbstractC2240a.e(c0584a.g(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        B b11 = bVarG3.f32016b;
        B b12 = ((m1.a.b) AbstractC2240a.e(c0584a.g(1937011555))).f32016b;
        B b13 = ((m1.a.b) AbstractC2240a.e(c0584a.g(1937011827))).f32016b;
        m1.a.b bVarG4 = c0584a.g(1937011571);
        B b14 = bVarG4 != null ? bVarG4.f32016b : null;
        m1.a.b bVarG5 = c0584a.g(1668576371);
        B b15 = bVarG5 != null ? bVarG5.f32016b : null;
        a aVar = new a(b12, b11, z10);
        b13.U(12);
        int iL4 = b13.L() - 1;
        int iL5 = b13.L();
        int iL6 = b13.L();
        if (b15 != null) {
            b15.U(12);
            iL = b15.L();
        } else {
            iL = 0;
        }
        if (b14 != null) {
            b14.U(12);
            iL3 = b14.L();
            if (iL3 > 0) {
                iL2 = b14.L() - 1;
                z11 = false;
            } else {
                iL2 = -1;
                z11 = false;
                b14 = null;
            }
        } else {
            iL2 = -1;
            iL3 = 0;
            z11 = false;
        }
        int iB = fVar.b();
        String str = sVar.f32169f.f31420n;
        boolean z14 = (iB == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iL4 == 0 && iL == 0 && iL3 == 0)) ? z11 ? 1 : 0 : true;
        c cVar = fVar;
        if (z14) {
            int i15 = aVar.f32018a;
            long[] jArr2 = new long[i15];
            int[] iArr5 = new int[i15];
            while (aVar.a()) {
                int i16 = aVar.f32019b;
                jArr2[i16] = aVar.f32021d;
                iArr5[i16] = aVar.f32020c;
            }
            m1.e.b bVarA = p166m1.e.a(iB, jArr2, iArr5, iL6);
            long[] jArr3 = bVarA.f32053a;
            iArr = bVarA.f32054b;
            int i17 = bVarA.f32055c;
            long[] jArr4 = bVarA.f32056d;
            int[] iArr6 = bVarA.f32057e;
            j11 = bVarA.f32058f;
            jArr = jArr3;
            r10 = i17;
            jArrCopyOf = jArr4;
            iArr2 = iArr6;
            j10 = 0;
        } else {
            long[] jArr5 = new long[iC];
            j10 = 0;
            int[] iArrCopyOf = new int[iC];
            jArrCopyOf = new long[iC];
            B b16 = b15;
            int[] iArrCopyOf2 = new int[iC];
            B b17 = b14;
            int iL7 = iL2;
            int i18 = z11 ? 1 : 0;
            int iQ = i18;
            int i19 = iQ == true ? 1 : 0;
            int i20 = i19;
            long j13 = 0;
            long j14 = 0;
            int i21 = iL;
            int iQ2 = iL6;
            int i22 = iL5;
            int i23 = iL4;
            int i24 = i20 == true ? 1 : 0;
            while (true) {
                if (i18 >= iC) {
                    boolean z15 = iC == true ? 1 : 0;
                    i10 = i22;
                    i11 = i19;
                    break;
                }
                long j15 = j14;
                int i25 = i19;
                boolean zA = true;
                while (i25 == 0) {
                    zA = aVar.a();
                    if (!zA) {
                        break;
                    }
                    int i26 = i22;
                    long j16 = aVar.f32021d;
                    i25 = aVar.f32020c;
                    j15 = j16;
                    i22 = i26;
                    iQ2 = iQ2;
                    iC = iC == true ? 1 : 0;
                }
                int i27 = iC;
                i10 = i22;
                int i28 = iQ2;
                if (!zA) {
                    q.h("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i18);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i18);
                    jArr5 = jArrCopyOf2;
                    iC = i18;
                    i11 = i25;
                    break;
                }
                if (b16 != null) {
                    int iL8 = i20 == true ? 1 : 0;
                    while (iL8 == 0 && i21 > 0) {
                        iL8 = b16.L();
                        iQ = b16.q();
                        i21--;
                    }
                    i20 = iL8 - 1;
                }
                jArr5[i18] = j15;
                int iA = cVar.a();
                iArrCopyOf[i18] = iA;
                if (iA > i24) {
                    i24 = iA;
                }
                jArrCopyOf[i18] = j13 + ((long) iQ);
                iArrCopyOf2[i18] = b17 == null ? 1 : z11 ? 1 : 0;
                if (i18 == iL7) {
                    iArrCopyOf2[i18] = 1;
                    iL3--;
                    if (iL3 > 0) {
                        iL7 = ((B) AbstractC2240a.e(b17)).L() - 1;
                    }
                }
                j13 += (long) i28;
                int iL9 = i10 - 1;
                if (iL9 != 0 || i23 <= 0) {
                    iQ2 = i28;
                } else {
                    iL9 = b13.L();
                    i23--;
                    iQ2 = b13.q();
                }
                i22 = iL9;
                long j17 = j15 + ((long) iArrCopyOf[i18]);
                i19 = i25 - 1;
                i18++;
                j14 = j17;
                iC = i27 == true ? 1 : 0;
            }
            j11 = j13 + ((long) iQ);
            if (b16 == null) {
                z12 = true;
                break;
            }
            while (true) {
                if (i21 <= 0) {
                    z12 = true;
                    break;
                }
                if (b16.L() != 0) {
                    z12 = z11 ? 1 : 0;
                    break;
                }
                b16.q();
                i21--;
            }
            if (iL3 != 0 || i10 != 0 || i11 != 0 || i23 != 0 || i20 != 0 || !z12) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(sVar.f32164a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(iL3);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i10);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i11);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i23);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i20 == true ? 1 : 0 ? 1 : 0);
                sb2.append(!z12 ? ", ctts invalid" : "");
                q.h("AtomParsers", sb2.toString());
            }
            iArr = iArrCopyOf;
            jArr = jArr5;
            r10 = i24 == true ? 1 : 0;
            iArr2 = iArrCopyOf2;
        }
        long j18 = j11;
        long jH1 = N.h1(j18, 1000000L, sVar.f32166c);
        long[] jArr6 = sVar.f32171h;
        if (jArr6 == null) {
            N.j1(jArrCopyOf, 1000000L, sVar.f32166c);
            return new v(sVar, jArr, iArr, r10 == true ? 1 : 0, jArrCopyOf, iArr2, jH1);
        }
        int[] iArr7 = iArr;
        int i29 = iC;
        int[] iArr8 = iArr7;
        int[] iArr9 = iArr8;
        if (jArr6.length == 1) {
            iArr9 = iArr8;
            if (sVar.f32165b == 1) {
                iArr9 = iArr8;
                if (jArrCopyOf.length >= 2) {
                    long j19 = ((long[]) AbstractC2240a.e(sVar.f32172i))[z11 ? 1 : 0];
                    long jH2 = j19 + N.h1(sVar.f32171h[z11 ? 1 : 0], sVar.f32166c, sVar.f32167d);
                    long[] jArr7 = jArr;
                    long[] jArr8 = jArrCopyOf;
                    boolean zB = b(jArr8, j18, j19, jH2);
                    jArrCopyOf = jArr8;
                    j18 = j18;
                    if (zB) {
                        long jH3 = N.h1(j19 - jArrCopyOf[z11 ? 1 : 0], sVar.f32169f.f31397C, sVar.f32166c);
                        long jH4 = N.h1(j18 - jH2, sVar.f32169f.f31397C, sVar.f32166c);
                        if ((jH3 != j10 || jH4 != j10) && jH3 <= 2147483647L && jH4 <= 2147483647L) {
                            b10.f6568a = (int) jH3;
                            b10.f6569b = (int) jH4;
                            N.j1(jArrCopyOf, 1000000L, sVar.f32166c);
                            return new v(sVar, jArr7, iArr8, r10 == true ? 1 : 0, jArrCopyOf, iArr2, N.h1(sVar.f32171h[z11 ? 1 : 0], 1000000L, sVar.f32167d));
                        }
                    }
                    jArr = jArr7;
                    iArr9 = iArr8;
                }
            }
        }
        long[] jArr9 = sVar.f32171h;
        if (jArr9.length == 1 && jArr9[z11 ? 1 : 0] == j10) {
            long j20 = ((long[]) AbstractC2240a.e(sVar.f32172i))[z11 ? 1 : 0];
            for (int i30 = z11 ? 1 : 0; i30 < jArrCopyOf.length; i30++) {
                jArrCopyOf[i30] = N.h1(jArrCopyOf[i30] - j20, 1000000L, sVar.f32166c);
            }
            return new v(sVar, jArr, iArr9, r10 == true ? 1 : 0, jArrCopyOf, iArr2, N.h1(j18 - j20, 1000000L, sVar.f32166c));
        }
        boolean z16 = sVar.f32165b == 1 ? true : z11 ? 1 : 0;
        int[] iArr10 = new int[jArr9.length];
        int[] iArr11 = new int[jArr9.length];
        long[] jArr10 = (long[]) AbstractC2240a.e(sVar.f32172i);
        int i31 = z11 ? 1 : 0;
        boolean z17 = i31 == true ? 1 : 0;
        int i32 = z17 ? 1 : 0;
        int i33 = i32;
        boolean z18 = z17;
        while (true) {
            long[] jArr11 = sVar.f32171h;
            iArr3 = iArr11;
            if (i31 >= jArr11.length) {
                break;
            }
            int[] iArr12 = iArr10;
            long[] jArr12 = jArr10;
            long j21 = jArr12[i31];
            if (j21 != -1) {
                long j22 = jArr11[i31];
                i12 = i31;
                boolean z19 = z18 ? 1 : 0;
                long jH5 = N.h1(j22, sVar.f32166c, sVar.f32167d);
                iArr4 = iArr12;
                iArr4[i12 == true ? 1 : 0] = N.h(jArrCopyOf, j21, true, true);
                long j23 = j21 + jH5;
                z13 = z11;
                iArr3[i12 == true ? 1 : 0] = N.d(jArrCopyOf, j23, z16, z13);
                while (true) {
                    i13 = iArr4[i12 == true ? 1 : 0];
                    i14 = iArr3[i12 == true ? 1 : 0];
                    if (i13 >= i14 || (iArr2[i13] & 1) != 0) {
                        break;
                    }
                    iArr4[i12 == true ? 1 : 0] = i13 + 1;
                }
                i32 += i14 - i13;
                z18 = (z19 ? 1 : 0) | (i33 != i13 ? true : z13 ? 1 : 0);
                i33 = i14;
            } else {
                iArr4 = iArr12;
                i12 = i31;
                boolean z20 = z18 ? 1 : 0;
                z13 = z11;
            }
            jArr10 = jArr12;
            z11 = z13;
            iArr11 = iArr3;
            i31 = i12 + 1;
            iArr10 = iArr4;
            z18 = z18;
        }
        int[] iArr13 = iArr10;
        boolean z21 = z11;
        boolean z22 = (z18 ? 1 : 0 ? 1 : 0) | (i32 != i29 ? true : z21);
        long[] jArr13 = z22 != 0 ? new long[i32] : jArr;
        int[] iArr14 = z22 != 0 ? new int[i32] : iArr9;
        if (z22 != 0) {
            r10 = z21;
        }
        int[] iArr15 = z22 != 0 ? new int[i32] : iArr2;
        long[] jArr14 = new long[i32];
        ?? r12 = z21;
        long j24 = j10;
        boolean z23 = z22;
        int[] iArr16 = iArr9;
        ?? r11 = r10;
        ?? r13 = z21;
        while (r13 < sVar.f32171h.length) {
            long j25 = sVar.f32172i[r13];
            int i34 = iArr13[r13];
            boolean z24 = z23;
            int i35 = iArr3[r13];
            ?? r38 = r11;
            if (z24 != 0) {
                int i36 = i35 - i34;
                System.arraycopy(jArr, i34, jArr13, r12, i36);
                System.arraycopy(iArr16, i34, iArr14, r12, i36);
                System.arraycopy(iArr2, i34, iArr15, r12, i36);
            }
            int i37 = r38 == true ? 1 : 0;
            int[] iArr17 = iArr16;
            ?? r14 = r12;
            while (i34 < i35) {
                long[] jArr15 = jArr;
                int[] iArr18 = iArr17;
                long jH6 = N.h1(j24, 1000000L, sVar.f32167d);
                long jH7 = N.h1(jArrCopyOf[i34] - j25, 1000000L, sVar.f32166c);
                int i38 = i35;
                long[] jArr16 = jArrCopyOf;
                if (c(sVar.f32165b)) {
                    j12 = j10;
                    jH7 = Math.max(j12, jH7);
                } else {
                    j12 = j10;
                }
                jArr14[r14] = jH6 + jH7;
                if (z24 != 0 && iArr14[r14] > i37) {
                    i37 = iArr18[i34];
                }
                i34++;
                j10 = j12;
                jArr = jArr15;
                iArr17 = iArr18;
                jArrCopyOf = jArr16;
                iArr2 = iArr2;
                i35 = i38;
                i37 = i37;
                r14++;
            }
            j24 += sVar.f32171h[r13];
            jArr = jArr;
            jArrCopyOf = jArrCopyOf;
            iArr2 = iArr2;
            z23 = z24;
            iArr16 = iArr17;
            r11 = i37;
            r13++;
            r12 = r14;
        }
        return new v(sVar, jArr13, iArr14, r11, jArr14, iArr15, N.h1(j24, 1000000L, sVar.f32167d));
    }

    private static d x(B b10, int i10, int i11, String str, C2208o c2208o, boolean z10) throws C {
        b10.U(12);
        int iQ = b10.q();
        d dVar = new d(iQ);
        int i12 = 0;
        while (i12 < iQ) {
            int iF = b10.f();
            int iQ2 = b10.q();
            AbstractC0886s.a(iQ2 > 0, "childAtomSize must be positive");
            int iQ3 = b10.q();
            if (iQ3 == 1635148593 || iQ3 == 1635148595 || iQ3 == 1701733238 || iQ3 == 1831958048 || iQ3 == 1836070006 || iQ3 == 1752589105 || iQ3 == 1751479857 || iQ3 == 1932670515 || iQ3 == 1211250227 || iQ3 == 1987063864 || iQ3 == 1987063865 || iQ3 == 1635135537 || iQ3 == 1685479798 || iQ3 == 1685479729 || iQ3 == 1685481573 || iQ3 == 1685481521) {
                d dVar2 = dVar;
                int i13 = i12;
                E(b10, iQ3, iF, iQ2, i10, i11, c2208o, dVar2, i13);
                dVar = dVar2;
                i12 = i13;
            } else if (iQ3 == 1836069985 || iQ3 == 1701733217 || iQ3 == 1633889587 || iQ3 == 1700998451 || iQ3 == 1633889588 || iQ3 == 1835823201 || iQ3 == 1685353315 || iQ3 == 1685353317 || iQ3 == 1685353320 || iQ3 == 1685353324 || iQ3 == 1685353336 || iQ3 == 1935764850 || iQ3 == 1935767394 || iQ3 == 1819304813 || iQ3 == 1936684916 || iQ3 == 1953984371 || iQ3 == 778924082 || iQ3 == 778924083 || iQ3 == 1835557169 || iQ3 == 1835560241 || iQ3 == 1634492771 || iQ3 == 1634492791 || iQ3 == 1970037111 || iQ3 == 1332770163 || iQ3 == 1716281667) {
                d dVar3 = dVar;
                g(b10, iQ3, iF, iQ2, i10, str, z10, c2208o, dVar3, i12);
                dVar = dVar3;
            } else if (iQ3 == 1414810956 || iQ3 == 1954034535 || iQ3 == 2004251764 || iQ3 == 1937010800 || iQ3 == 1664495672) {
                y(b10, iQ3, iF, iQ2, i10, str, dVar);
            } else if (iQ3 == 1835365492) {
                q(b10, iQ3, iF, i10, dVar);
            } else if (iQ3 == 1667329389) {
                dVar.f32032b = new C2212t.b().Z(i10).o0("application/x-camera-motion").K();
            }
            b10.U(iF + iQ2);
            i12++;
        }
        return dVar;
    }

    private static void y(B b10, int i10, int i11, int i12, int i13, String str, d dVar) {
        b10.U(i11 + 16);
        String str2 = "application/ttml+xml";
        AbstractC1768x abstractC1768xX = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                b10.l(bArr, 0, i14);
                abstractC1768xX = AbstractC1768x.x(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f32034d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f32032b = new C2212t.b().Z(i13).o0(str2).e0(str).s0(j10).b0(abstractC1768xX).K();
    }

    private static g z(B b10) {
        long j10;
        b10.U(8);
        int iC = p166m1.a.c(b10.q());
        b10.V(iC == 0 ? 8 : 16);
        int iQ = b10.q();
        b10.V(4);
        int iF = b10.f();
        int i10 = iC == 0 ? 4 : 8;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i12 >= i10) {
                b10.V(i10);
                break;
            }
            if (b10.e()[iF + i12] != -1) {
                long J10 = iC == 0 ? b10.J() : b10.M();
                if (J10 == 0) {
                    break;
                }
                j10 = J10;
                break;
            }
            i12++;
        }
        b10.V(16);
        int iQ2 = b10.q();
        int iQ3 = b10.q();
        b10.V(4);
        int iQ4 = b10.q();
        int iQ5 = b10.q();
        if (iQ2 == 0 && iQ3 == 65536 && iQ4 == -65536 && iQ5 == 0) {
            i11 = 90;
        } else if (iQ2 == 0 && iQ3 == -65536 && iQ4 == 65536 && iQ5 == 0) {
            i11 = 270;
        } else if (iQ2 == -65536 && iQ3 == 0 && iQ4 == 0 && iQ5 == -65536) {
            i11 = 180;
        }
        return new g(iQ, j10, i11);
    }
}
