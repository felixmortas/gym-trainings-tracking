package p166m1;

import K6.f;
import S0.AbstractC0871c;
import S0.AbstractC0874f;
import S0.C0875g;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import S0.u;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.react.uimanager.ReactStage;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p044d1.c;
import p152l0.C;
import p152l0.C2208o;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;
import p191o0.N;
import p191o0.q;
import p204p0.d;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public class h implements InterfaceC0884p {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final u f32060K = new u() { // from class: m1.f
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return h.c();
        }
    };

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final byte[] f32061L = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final C2212t f32062M = new C2212t.b().o0("application/x-emsg").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f32063A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f32064B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f32065C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f32066D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f32067E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f32068F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private r f32069G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private O[] f32070H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private O[] f32071I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f32072J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.a f32073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f32075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f32076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray f32077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final B f32078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final B f32079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B f32080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f32081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final B f32082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final H f32083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f32084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final B f32085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque f32086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque f32087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final O f32088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AbstractC1768x f32089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f32090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f32091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f32092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f32093u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private B f32094v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f32095w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f32097y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f32098z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f32099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f32100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32101c;

        public a(long j10, boolean z10, int i10) {
            this.f32099a = j10;
            this.f32100b = z10;
            this.f32101c = i10;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O f32102a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public v f32105d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f32106e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32107f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32108g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f32109h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f32110i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f32113l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f32103b = new u();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final B f32104c = new B();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final B f32111j = new B(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final B f32112k = new B();

        public b(O o10, v vVar, d dVar) {
            this.f32102a = o10;
            this.f32105d = vVar;
            this.f32106e = dVar;
            j(vVar, dVar);
        }

        public int c() {
            int i10;
            if (this.f32113l) {
                i10 = this.f32103b.f32190k[this.f32107f] ? 1 : 0;
            } else {
                i10 = this.f32105d.f32204g[this.f32107f];
            }
            return g() != null ? i10 | 1073741824 : i10;
        }

        public long d() {
            return !this.f32113l ? this.f32105d.f32200c[this.f32107f] : this.f32103b.f32186g[this.f32109h];
        }

        public long e() {
            return !this.f32113l ? this.f32105d.f32203f[this.f32107f] : this.f32103b.c(this.f32107f);
        }

        public int f() {
            return !this.f32113l ? this.f32105d.f32201d[this.f32107f] : this.f32103b.f32188i[this.f32107f];
        }

        public t g() {
            if (!this.f32113l) {
                return null;
            }
            int i10 = ((d) N.i(this.f32103b.f32180a)).f32049a;
            t tVarA = this.f32103b.f32193n;
            if (tVarA == null) {
                tVarA = this.f32105d.f32198a.a(i10);
            }
            if (tVarA == null || !tVarA.f32175a) {
                return null;
            }
            return tVarA;
        }

        public boolean h() {
            this.f32107f++;
            if (!this.f32113l) {
                return false;
            }
            int i10 = this.f32108g + 1;
            this.f32108g = i10;
            int[] iArr = this.f32103b.f32187h;
            int i11 = this.f32109h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f32109h = i11 + 1;
            this.f32108g = 0;
            return false;
        }

        public int i(int i10, int i11) {
            B b10;
            t tVarG = g();
            if (tVarG == null) {
                return 0;
            }
            int length = tVarG.f32178d;
            if (length != 0) {
                b10 = this.f32103b.f32194o;
            } else {
                byte[] bArr = (byte[]) N.i(tVarG.f32179e);
                this.f32112k.S(bArr, bArr.length);
                B b11 = this.f32112k;
                length = bArr.length;
                b10 = b11;
            }
            boolean zG = this.f32103b.g(this.f32107f);
            boolean z10 = zG || i11 != 0;
            this.f32111j.e()[0] = (byte) ((z10 ? CipherStorageKeystoreAesGcm.IV.TAG_LENGTH : 0) | length);
            this.f32111j.U(0);
            this.f32102a.e(this.f32111j, 1, 1);
            this.f32102a.e(b10, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zG) {
                this.f32104c.Q(8);
                byte[] bArrE = this.f32104c.e();
                bArrE[0] = 0;
                bArrE[1] = 1;
                bArrE[2] = (byte) ((i11 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[3] = (byte) (i11 & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[4] = (byte) ((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[5] = (byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[6] = (byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[7] = (byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f32102a.e(this.f32104c, 8, 1);
                return length + 9;
            }
            B b12 = this.f32103b.f32194o;
            int iN = b12.N();
            b12.V(-2);
            int i12 = (iN * 6) + 2;
            if (i11 != 0) {
                this.f32104c.Q(i12);
                byte[] bArrE2 = this.f32104c.e();
                b12.l(bArrE2, 0, i12);
                int i13 = (((bArrE2[2] & 255) << 8) | (bArrE2[3] & 255)) + i11;
                bArrE2[2] = (byte) ((i13 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE2[3] = (byte) (i13 & SetSpanOperation.SPAN_MAX_PRIORITY);
                b12 = this.f32104c;
            }
            this.f32102a.e(b12, i12, 1);
            return length + 1 + i12;
        }

        public void j(v vVar, d dVar) {
            this.f32105d = vVar;
            this.f32106e = dVar;
            this.f32102a.d(vVar.f32198a.f32169f);
            k();
        }

        public void k() {
            this.f32103b.f();
            this.f32107f = 0;
            this.f32109h = 0;
            this.f32108g = 0;
            this.f32110i = 0;
            this.f32113l = false;
        }

        public void l(long j10) {
            int i10 = this.f32107f;
            while (true) {
                u uVar = this.f32103b;
                if (i10 >= uVar.f32185f || uVar.c(i10) > j10) {
                    return;
                }
                if (this.f32103b.f32190k[i10]) {
                    this.f32110i = i10;
                }
                i10++;
            }
        }

        public void m() {
            t tVarG = g();
            if (tVarG == null) {
                return;
            }
            B b10 = this.f32103b.f32194o;
            int i10 = tVarG.f32178d;
            if (i10 != 0) {
                b10.V(i10);
            }
            if (this.f32103b.g(this.f32107f)) {
                b10.V(b10.N() * 6);
            }
        }

        public void n(C2208o c2208o) {
            t tVarA = this.f32105d.f32198a.a(((d) N.i(this.f32103b.f32180a)).f32049a);
            this.f32102a.d(this.f32105d.f32198a.f32169f.a().U(c2208o.o(tVarA != null ? tVarA.f32176b : null)).K());
        }
    }

    public h(s.a aVar, int i10) {
        this(aVar, i10, null, null, AbstractC1768x.w(), null);
    }

    private static void A(p166m1.a.C0584a c0584a, String str, u uVar) throws C {
        byte[] bArr = null;
        B b10 = null;
        B b11 = null;
        for (int i10 = 0; i10 < c0584a.f32014c.size(); i10++) {
            m1.a.b bVar = (m1.a.b) c0584a.f32014c.get(i10);
            B b12 = bVar.f32016b;
            int i11 = bVar.f32012a;
            if (i11 == 1935828848) {
                b12.U(12);
                if (b12.q() == 1936025959) {
                    b10 = b12;
                }
            } else if (i11 == 1936158820) {
                b12.U(12);
                if (b12.q() == 1936025959) {
                    b11 = b12;
                }
            }
        }
        if (b10 == null || b11 == null) {
            return;
        }
        b10.U(8);
        int iC = p166m1.a.c(b10.q());
        b10.V(4);
        if (iC == 1) {
            b10.V(4);
        }
        if (b10.q() != 1) {
            throw C.d("Entry count in sbgp != 1 (unsupported).");
        }
        b11.U(8);
        int iC2 = p166m1.a.c(b11.q());
        b11.V(4);
        if (iC2 == 1) {
            if (b11.J() == 0) {
                throw C.d("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            b11.V(4);
        }
        if (b11.J() != 1) {
            throw C.d("Entry count in sgpd != 1 (unsupported).");
        }
        b11.V(1);
        int iH = b11.H();
        int i12 = (iH & 240) >> 4;
        int i13 = iH & 15;
        boolean z10 = b11.H() == 1;
        if (z10) {
            int iH2 = b11.H();
            byte[] bArr2 = new byte[16];
            b11.l(bArr2, 0, 16);
            if (iH2 == 0) {
                int iH3 = b11.H();
                bArr = new byte[iH3];
                b11.l(bArr, 0, iH3);
            }
            uVar.f32191l = true;
            uVar.f32193n = new t(z10, str, iH2, bArr2, i12, i13, bArr);
        }
    }

    private static void B(B b10, int i10, u uVar) throws C {
        b10.U(i10 + 8);
        int iB = p166m1.a.b(b10.q());
        if ((iB & 1) != 0) {
            throw C.d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iB & 2) != 0;
        int iL = b10.L();
        if (iL == 0) {
            Arrays.fill(uVar.f32192m, 0, uVar.f32185f, false);
            return;
        }
        if (iL == uVar.f32185f) {
            Arrays.fill(uVar.f32192m, 0, iL, z10);
            uVar.d(b10.a());
            uVar.b(b10);
        } else {
            throw C.a("Senc sample count " + iL + " is different from fragment sample count" + uVar.f32185f, null);
        }
    }

    private static void C(B b10, u uVar) throws C {
        B(b10, 0, uVar);
    }

    private static Pair D(B b10, long j10) throws C {
        long jM;
        long jM2;
        b10.U(8);
        int iC = p166m1.a.c(b10.q());
        b10.V(4);
        long J10 = b10.J();
        if (iC == 0) {
            jM = b10.J();
            jM2 = b10.J();
        } else {
            jM = b10.M();
            jM2 = b10.M();
        }
        long j11 = j10 + jM2;
        long jH1 = N.h1(jM, 1000000L, J10);
        b10.V(2);
        int iN = b10.N();
        int[] iArr = new int[iN];
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        long[] jArr3 = new long[iN];
        long j12 = j11;
        long jH2 = jH1;
        int i10 = 0;
        while (i10 < iN) {
            int iQ = b10.q();
            if ((Integer.MIN_VALUE & iQ) != 0) {
                throw C.a("Unhandled indirect reference", null);
            }
            long J11 = b10.J();
            iArr[i10] = iQ & ViewDefaults.NUMBER_OF_LINES;
            jArr[i10] = j12;
            jArr3[i10] = jH2;
            jM += J11;
            long[] jArr4 = jArr3;
            jH2 = N.h1(jM, 1000000L, J10);
            jArr2[i10] = jH2 - jArr4[i10];
            b10.V(4);
            j12 += (long) iArr[i10];
            i10++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jH1), new C0875g(iArr, jArr, jArr2, jArr3));
    }

    private static long E(B b10) {
        b10.U(8);
        return p166m1.a.c(b10.q()) == 1 ? b10.M() : b10.J();
    }

    private static b F(B b10, SparseArray sparseArray, boolean z10) {
        b10.U(8);
        int iB = p166m1.a.b(b10.q());
        b bVar = (b) (z10 ? sparseArray.valueAt(0) : sparseArray.get(b10.q()));
        if (bVar == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jM = b10.M();
            u uVar = bVar.f32103b;
            uVar.f32182c = jM;
            uVar.f32183d = jM;
        }
        d dVar = bVar.f32106e;
        bVar.f32103b.f32180a = new d((iB & 2) != 0 ? b10.q() - 1 : dVar.f32049a, (iB & 8) != 0 ? b10.q() : dVar.f32050b, (iB & 16) != 0 ? b10.q() : dVar.f32051c, (iB & 32) != 0 ? b10.q() : dVar.f32052d);
        return bVar;
    }

    private static void G(p166m1.a.C0584a c0584a, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws C {
        b bVarF = F(((m1.a.b) AbstractC2240a.e(c0584a.g(1952868452))).f32016b, sparseArray, z10);
        if (bVarF == null) {
            return;
        }
        u uVar = bVarF.f32103b;
        long j10 = uVar.f32196q;
        boolean z11 = uVar.f32197r;
        bVarF.k();
        bVarF.f32113l = true;
        m1.a.b bVarG = c0584a.g(1952867444);
        if (bVarG == null || (i10 & 2) != 0) {
            uVar.f32196q = j10;
            uVar.f32197r = z11;
        } else {
            uVar.f32196q = E(bVarG.f32016b);
            uVar.f32197r = true;
        }
        J(c0584a, bVarF, i10);
        t tVarA = bVarF.f32105d.f32198a.a(((d) AbstractC2240a.e(uVar.f32180a)).f32049a);
        m1.a.b bVarG2 = c0584a.g(1935763834);
        if (bVarG2 != null) {
            z((t) AbstractC2240a.e(tVarA), bVarG2.f32016b, uVar);
        }
        m1.a.b bVarG3 = c0584a.g(1935763823);
        if (bVarG3 != null) {
            y(bVarG3.f32016b, uVar);
        }
        m1.a.b bVarG4 = c0584a.g(1936027235);
        if (bVarG4 != null) {
            C(bVarG4.f32016b, uVar);
        }
        A(c0584a, tVarA != null ? tVarA.f32176b : null, uVar);
        int size = c0584a.f32014c.size();
        for (int i11 = 0; i11 < size; i11++) {
            m1.a.b bVar = (m1.a.b) c0584a.f32014c.get(i11);
            if (bVar.f32012a == 1970628964) {
                K(bVar.f32016b, uVar, bArr);
            }
        }
    }

    private static Pair H(B b10) {
        b10.U(12);
        return Pair.create(Integer.valueOf(b10.q()), new d(b10.q() - 1, b10.q(), b10.q(), b10.q()));
    }

    private static int I(b bVar, int i10, int i11, B b10, int i12) throws C {
        int iQ;
        b10.U(8);
        int iB = p166m1.a.b(b10.q());
        s sVar = bVar.f32105d.f32198a;
        u uVar = bVar.f32103b;
        d dVar = (d) N.i(uVar.f32180a);
        uVar.f32187h[i10] = b10.L();
        long[] jArr = uVar.f32186g;
        long j10 = uVar.f32182c;
        jArr[i10] = j10;
        if ((iB & 1) != 0) {
            jArr[i10] = j10 + ((long) b10.q());
        }
        boolean z10 = (iB & 4) != 0;
        int iQ2 = dVar.f32052d;
        if (z10) {
            iQ2 = b10.q();
        }
        boolean z11 = (iB & 256) != 0;
        boolean z12 = (iB & 512) != 0;
        boolean z13 = (iB & 1024) != 0;
        boolean z14 = (iB & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0;
        long j11 = o(sVar) ? ((long[]) N.i(sVar.f32172i))[0] : 0L;
        int[] iArr = uVar.f32188i;
        long[] jArr2 = uVar.f32189j;
        boolean[] zArr = uVar.f32190k;
        boolean z15 = z14;
        boolean z16 = sVar.f32165b == 2 && (i11 & 1) != 0;
        int i13 = i12 + uVar.f32187h[i10];
        boolean z17 = z10;
        long j12 = sVar.f32166c;
        long j13 = uVar.f32196q;
        int i14 = i12;
        while (i14 < i13) {
            int iE = e(z11 ? b10.q() : dVar.f32050b);
            int iE2 = e(z12 ? b10.q() : dVar.f32051c);
            if (z13) {
                iQ = b10.q();
            } else {
                iQ = (i14 == 0 && z17) ? iQ2 : dVar.f32052d;
            }
            int i15 = i14;
            long jH1 = N.h1((((long) (z15 ? b10.q() : 0)) + j13) - j11, 1000000L, j12);
            jArr2[i15] = jH1;
            if (!uVar.f32197r) {
                jArr2[i15] = jH1 + bVar.f32105d.f32205h;
            }
            iArr[i15] = iE2;
            zArr[i15] = ((iQ >> 16) & 1) == 0 && (!z16 || i15 == 0);
            j13 += (long) iE;
            i14 = i15 + 1;
            i13 = i13;
            z16 = z16;
        }
        int i16 = i13;
        uVar.f32196q = j13;
        return i16;
    }

    private static void J(p166m1.a.C0584a c0584a, b bVar, int i10) throws C {
        List list = c0584a.f32014c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            m1.a.b bVar2 = (m1.a.b) list.get(i13);
            if (bVar2.f32012a == 1953658222) {
                B b10 = bVar2.f32016b;
                b10.U(12);
                int iL = b10.L();
                if (iL > 0) {
                    i12 += iL;
                    i11++;
                }
            }
        }
        bVar.f32109h = 0;
        bVar.f32108g = 0;
        bVar.f32107f = 0;
        bVar.f32103b.e(i11, i12);
        int i14 = 0;
        int I10 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            m1.a.b bVar3 = (m1.a.b) list.get(i15);
            if (bVar3.f32012a == 1953658222) {
                I10 = I(bVar, i14, i10, bVar3.f32016b, I10);
                i14++;
            }
        }
    }

    private static void K(B b10, u uVar, byte[] bArr) throws C {
        b10.U(8);
        b10.l(bArr, 0, 16);
        if (Arrays.equals(bArr, f32061L)) {
            B(b10, 16, uVar);
        }
    }

    private void L(long j10) throws C {
        while (!this.f32086n.isEmpty() && ((p166m1.a.C0584a) this.f32086n.peek()).f32013b == j10) {
            q((p166m1.a.C0584a) this.f32086n.pop());
        }
        g();
    }

    private boolean M(InterfaceC0885q interfaceC0885q) throws C {
        if (this.f32093u == 0) {
            if (!interfaceC0885q.f(this.f32085m.e(), 0, 8, true)) {
                return false;
            }
            this.f32093u = 8;
            this.f32085m.U(0);
            this.f32092t = this.f32085m.J();
            this.f32091s = this.f32085m.q();
        }
        long j10 = this.f32092t;
        if (j10 == 1) {
            interfaceC0885q.readFully(this.f32085m.e(), 8, 8);
            this.f32093u += 8;
            this.f32092t = this.f32085m.M();
        } else if (j10 == 0) {
            long length = interfaceC0885q.getLength();
            if (length == -1 && !this.f32086n.isEmpty()) {
                length = ((p166m1.a.C0584a) this.f32086n.peek()).f32013b;
            }
            if (length != -1) {
                this.f32092t = (length - interfaceC0885q.getPosition()) + ((long) this.f32093u);
            }
        }
        if (this.f32092t < this.f32093u) {
            throw C.d("Atom size less than header length (unsupported).");
        }
        long position = interfaceC0885q.getPosition() - ((long) this.f32093u);
        int i10 = this.f32091s;
        if ((i10 == 1836019558 || i10 == 1835295092) && !this.f32072J) {
            this.f32069G.j(new J.b(this.f32098z, position));
            this.f32072J = true;
        }
        if (this.f32091s == 1836019558) {
            int size = this.f32077e.size();
            for (int i11 = 0; i11 < size; i11++) {
                u uVar = ((b) this.f32077e.valueAt(i11)).f32103b;
                uVar.f32181b = position;
                uVar.f32183d = position;
                uVar.f32182c = position;
            }
        }
        int i12 = this.f32091s;
        if (i12 == 1835295092) {
            this.f32064B = null;
            this.f32095w = position + this.f32092t;
            this.f32090r = 2;
            return true;
        }
        if (Q(i12)) {
            long position2 = (interfaceC0885q.getPosition() + this.f32092t) - 8;
            this.f32086n.push(new p166m1.a.C0584a(this.f32091s, position2));
            if (this.f32092t == this.f32093u) {
                L(position2);
            } else {
                g();
            }
        } else if (R(this.f32091s)) {
            if (this.f32093u != 8) {
                throw C.d("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f32092t > 2147483647L) {
                throw C.d("Leaf atom with length > 2147483647 (unsupported).");
            }
            B b10 = new B((int) this.f32092t);
            System.arraycopy(this.f32085m.e(), 0, b10.e(), 0, 8);
            this.f32094v = b10;
            this.f32090r = 1;
        } else {
            if (this.f32092t > 2147483647L) {
                throw C.d("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f32094v = null;
            this.f32090r = 1;
        }
        return true;
    }

    private void N(InterfaceC0885q interfaceC0885q) throws C {
        int i10 = ((int) this.f32092t) - this.f32093u;
        B b10 = this.f32094v;
        if (b10 != null) {
            interfaceC0885q.readFully(b10.e(), 8, i10);
            s(new m1.a.b(this.f32091s, b10), interfaceC0885q.getPosition());
        } else {
            interfaceC0885q.j(i10);
        }
        L(interfaceC0885q.getPosition());
    }

    private void O(InterfaceC0885q interfaceC0885q) throws C {
        int size = this.f32077e.size();
        long j10 = Long.MAX_VALUE;
        b bVar = null;
        for (int i10 = 0; i10 < size; i10++) {
            u uVar = ((b) this.f32077e.valueAt(i10)).f32103b;
            if (uVar.f32195p) {
                long j11 = uVar.f32183d;
                if (j11 < j10) {
                    bVar = (b) this.f32077e.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVar == null) {
            this.f32090r = 3;
            return;
        }
        int position = (int) (j10 - interfaceC0885q.getPosition());
        if (position < 0) {
            throw C.a("Offset to encryption data was negative.", null);
        }
        interfaceC0885q.j(position);
        bVar.f32103b.a(interfaceC0885q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean P(InterfaceC0885q interfaceC0885q) throws C {
        boolean z10;
        int iF;
        b bVarL = this.f32064B;
        Throwable th = null;
        if (bVarL == null) {
            bVarL = l(this.f32077e);
            if (bVarL == null) {
                int position = (int) (this.f32095w - interfaceC0885q.getPosition());
                if (position < 0) {
                    throw C.a("Offset to end of mdat was negative.", null);
                }
                interfaceC0885q.j(position);
                g();
                return false;
            }
            int iD = (int) (bVarL.d() - interfaceC0885q.getPosition());
            if (iD < 0) {
                q.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            interfaceC0885q.j(iD);
            this.f32064B = bVarL;
        }
        int i10 = 4;
        int i11 = 1;
        if (this.f32090r == 3) {
            int iF2 = bVarL.f();
            this.f32065C = iF2;
            if (bVarL.f32107f < bVarL.f32110i) {
                interfaceC0885q.j(iF2);
                bVarL.m();
                if (!bVarL.h()) {
                    this.f32064B = null;
                }
                this.f32090r = 3;
                return true;
            }
            if (bVarL.f32105d.f32198a.f32170g == 1) {
                this.f32065C = iF2 - 8;
                interfaceC0885q.j(8);
            }
            if ("audio/ac4".equals(bVarL.f32105d.f32198a.f32169f.f31420n)) {
                this.f32066D = bVarL.i(this.f32065C, 7);
                AbstractC0871c.a(this.f32065C, this.f32082j);
                bVarL.f32102a.c(this.f32082j, 7);
                this.f32066D += 7;
            } else {
                this.f32066D = bVarL.i(this.f32065C, 0);
            }
            this.f32065C += this.f32066D;
            this.f32090r = 4;
            this.f32067E = 0;
        }
        s sVar = bVarL.f32105d.f32198a;
        O o10 = bVarL.f32102a;
        long jE = bVarL.e();
        H h10 = this.f32083k;
        if (h10 != null) {
            jE = h10.a(jE);
        }
        if (sVar.f32173j == 0) {
            z10 = 1;
            while (true) {
                int i12 = this.f32066D;
                int i13 = this.f32065C;
                if (i12 >= i13) {
                    break;
                }
                this.f32066D += o10.f(interfaceC0885q, i13 - i12, false);
            }
        } else {
            byte[] bArrE = this.f32079g.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i14 = sVar.f32173j;
            int i15 = i14 + 1;
            int i16 = 4 - i14;
            while (this.f32066D < this.f32065C) {
                int i17 = this.f32067E;
                if (i17 == 0) {
                    interfaceC0885q.readFully(bArrE, i16, i15);
                    this.f32079g.U(0);
                    int iQ = this.f32079g.q();
                    if (iQ < i11) {
                        throw C.a("Invalid NAL length", th);
                    }
                    this.f32067E = iQ - 1;
                    this.f32078f.U(0);
                    o10.c(this.f32078f, i10);
                    o10.c(this.f32079g, i11);
                    this.f32068F = (this.f32071I.length <= 0 || !d.g(sVar.f32169f.f31420n, bArrE[i10])) ? 0 : i11;
                    this.f32066D += 5;
                    this.f32065C += i16;
                } else {
                    if (this.f32068F) {
                        this.f32080h.Q(i17);
                        interfaceC0885q.readFully(this.f32080h.e(), 0, this.f32067E);
                        o10.c(this.f32080h, this.f32067E);
                        iF = this.f32067E;
                        int iR = d.r(this.f32080h.e(), this.f32080h.g());
                        this.f32080h.U("video/hevc".equals(sVar.f32169f.f31420n) ? 1 : 0);
                        this.f32080h.T(iR);
                        AbstractC0874f.a(jE, this.f32080h, this.f32071I);
                    } else {
                        iF = o10.f(interfaceC0885q, i17, false);
                    }
                    this.f32066D += iF;
                    this.f32067E -= iF;
                    i11 = i11;
                    th = null;
                    i10 = 4;
                }
            }
            z10 = i11;
        }
        int iC = bVarL.c();
        t tVarG = bVarL.g();
        o10.a(jE, iC, this.f32065C, 0, tVarG != null ? tVarG.f32177c : null);
        v(jE);
        if (!bVarL.h()) {
            this.f32064B = null;
        }
        this.f32090r = 3;
        return z10;
    }

    private static boolean Q(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    private static boolean R(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new h(s.a.f33609a, 32)};
    }

    private static int e(int i10) throws C {
        if (i10 >= 0) {
            return i10;
        }
        throw C.a("Unexpected negative value: " + i10, null);
    }

    private void g() {
        this.f32090r = 0;
        this.f32093u = 0;
    }

    private d h(SparseArray sparseArray, int i10) {
        return sparseArray.size() == 1 ? (d) sparseArray.valueAt(0) : (d) AbstractC2240a.e((d) sparseArray.get(i10));
    }

    private static C2208o k(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            m1.a.b bVar = (m1.a.b) list.get(i10);
            if (bVar.f32012a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrE = bVar.f32016b.e();
                UUID uuidF = o.f(bArrE);
                if (uuidF == null) {
                    q.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C2208o.b(uuidF, "video/mp4", bArrE));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C2208o(arrayList);
    }

    private static b l(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) sparseArray.valueAt(i10);
            if ((bVar2.f32113l || bVar2.f32107f != bVar2.f32105d.f32199b) && (!bVar2.f32113l || bVar2.f32109h != bVar2.f32103b.f32184e)) {
                long jD = bVar2.d();
                if (jD < j10) {
                    bVar = bVar2;
                    j10 = jD;
                }
            }
        }
        return bVar;
    }

    private void n() {
        int i10;
        O[] oArr = new O[2];
        this.f32070H = oArr;
        O o10 = this.f32088p;
        int i11 = 0;
        if (o10 != null) {
            oArr[0] = o10;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f32074b & 4) != 0) {
            oArr[i10] = this.f32069G.b(100, 5);
            i12 = ReactStage.ON_ATTACH_TO_INSTANCE;
            i10++;
        }
        O[] oArr2 = (O[]) N.Z0(this.f32070H, i10);
        this.f32070H = oArr2;
        for (O o11 : oArr2) {
            o11.d(f32062M);
        }
        this.f32071I = new O[this.f32076d.size()];
        while (i11 < this.f32071I.length) {
            O oB = this.f32069G.b(i12, 3);
            oB.d((C2212t) this.f32076d.get(i11));
            this.f32071I[i11] = oB;
            i11++;
            i12++;
        }
    }

    private static boolean o(s sVar) {
        long[] jArr;
        long[] jArr2 = sVar.f32171h;
        if (jArr2 != null && jArr2.length == 1 && (jArr = sVar.f32172i) != null) {
            long j10 = jArr2[0];
            if (j10 == 0 || N.h1(j10 + jArr[0], 1000000L, sVar.f32167d) >= sVar.f32168e) {
                return true;
            }
        }
        return false;
    }

    private void q(p166m1.a.C0584a c0584a) throws C {
        int i10 = c0584a.f32012a;
        if (i10 == 1836019574) {
            u(c0584a);
        } else if (i10 == 1836019558) {
            t(c0584a);
        } else {
            if (this.f32086n.isEmpty()) {
                return;
            }
            ((p166m1.a.C0584a) this.f32086n.peek()).d(c0584a);
        }
    }

    private void r(B b10) {
        String str;
        String str2;
        long jH1;
        long jH2;
        long J10;
        long jA;
        if (this.f32070H.length == 0) {
            return;
        }
        b10.U(8);
        int iC = p166m1.a.c(b10.q());
        if (iC == 0) {
            str = (String) AbstractC2240a.e(b10.B());
            str2 = (String) AbstractC2240a.e(b10.B());
            long J11 = b10.J();
            jH1 = N.h1(b10.J(), 1000000L, J11);
            long j10 = this.f32063A;
            long j11 = j10 != -9223372036854775807L ? j10 + jH1 : -9223372036854775807L;
            jH2 = N.h1(b10.J(), 1000L, J11);
            J10 = b10.J();
            jA = j11;
        } else {
            if (iC != 1) {
                q.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iC);
                return;
            }
            long J12 = b10.J();
            jA = N.h1(b10.M(), 1000000L, J12);
            long jH3 = N.h1(b10.J(), 1000L, J12);
            long J13 = b10.J();
            str = (String) AbstractC2240a.e(b10.B());
            str2 = (String) AbstractC2240a.e(b10.B());
            jH2 = jH3;
            J10 = J13;
            jH1 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[b10.a()];
        b10.l(bArr, 0, b10.a());
        B b11 = new B(this.f32084l.a(new p044d1.a(str3, str4, jH2, J10, bArr)));
        int iA = b11.a();
        for (O o10 : this.f32070H) {
            b11.U(0);
            o10.c(b11, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f32087o.addLast(new a(jH1, true, iA));
            this.f32096x += iA;
            return;
        }
        if (!this.f32087o.isEmpty()) {
            this.f32087o.addLast(new a(jA, false, iA));
            this.f32096x += iA;
            return;
        }
        H h10 = this.f32083k;
        if (h10 != null && !h10.g()) {
            this.f32087o.addLast(new a(jA, false, iA));
            this.f32096x += iA;
            return;
        }
        H h11 = this.f32083k;
        if (h11 != null) {
            jA = h11.a(jA);
        }
        long j12 = jA;
        for (O o11 : this.f32070H) {
            o11.a(j12, 1, iA, 0, null);
        }
    }

    private void s(m1.a.b bVar, long j10) throws C {
        if (!this.f32086n.isEmpty()) {
            ((p166m1.a.C0584a) this.f32086n.peek()).e(bVar);
            return;
        }
        int i10 = bVar.f32012a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                r(bVar.f32016b);
            }
        } else {
            Pair pairD = D(bVar.f32016b, j10);
            this.f32063A = ((Long) pairD.first).longValue();
            this.f32069G.j((J) pairD.second);
            this.f32072J = true;
        }
    }

    private void t(p166m1.a.C0584a c0584a) throws C {
        x(c0584a, this.f32077e, this.f32075c != null, this.f32074b, this.f32081i);
        C2208o c2208oK = k(c0584a.f32014c);
        if (c2208oK != null) {
            int size = this.f32077e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f32077e.valueAt(i10)).n(c2208oK);
            }
        }
        if (this.f32097y != -9223372036854775807L) {
            int size2 = this.f32077e.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((b) this.f32077e.valueAt(i11)).l(this.f32097y);
            }
            this.f32097y = -9223372036854775807L;
        }
    }

    private void u(p166m1.a.C0584a c0584a) {
        int i10 = 0;
        AbstractC2240a.h(this.f32075c == null, "Unexpected moov box.");
        C2208o c2208oK = k(c0584a.f32014c);
        p166m1.a.C0584a c0584a2 = (p166m1.a.C0584a) AbstractC2240a.e(c0584a.f(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = c0584a2.f32014c.size();
        long jW = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            m1.a.b bVar = (m1.a.b) c0584a2.f32014c.get(i11);
            int i12 = bVar.f32012a;
            if (i12 == 1953654136) {
                Pair pairH = H(bVar.f32016b);
                sparseArray.put(((Integer) pairH.first).intValue(), (d) pairH.second);
            } else if (i12 == 1835362404) {
                jW = w(bVar.f32016b);
            }
        }
        List listB = p166m1.b.B(c0584a, new S0.B(), jW, c2208oK, (this.f32074b & 16) != 0, false, new f() { // from class: m1.g
            @Override // K6.f
            public final Object apply(Object obj) {
                return this.f32059a.p((s) obj);
            }
        });
        int size2 = listB.size();
        if (this.f32077e.size() != 0) {
            AbstractC2240a.g(this.f32077e.size() == size2);
            while (i10 < size2) {
                v vVar = (v) listB.get(i10);
                s sVar = vVar.f32198a;
                ((b) this.f32077e.get(sVar.f32164a)).j(vVar, h(sparseArray, sVar.f32164a));
                i10++;
            }
            return;
        }
        while (i10 < size2) {
            v vVar2 = (v) listB.get(i10);
            s sVar2 = vVar2.f32198a;
            this.f32077e.put(sVar2.f32164a, new b(this.f32069G.b(i10, sVar2.f32165b), vVar2, h(sparseArray, sVar2.f32164a)));
            this.f32098z = Math.max(this.f32098z, sVar2.f32168e);
            i10++;
        }
        this.f32069G.r();
    }

    private void v(long j10) {
        while (!this.f32087o.isEmpty()) {
            a aVar = (a) this.f32087o.removeFirst();
            this.f32096x -= aVar.f32101c;
            long jA = aVar.f32099a;
            if (aVar.f32100b) {
                jA += j10;
            }
            H h10 = this.f32083k;
            if (h10 != null) {
                jA = h10.a(jA);
            }
            long j11 = jA;
            for (O o10 : this.f32070H) {
                o10.a(j11, 1, aVar.f32101c, this.f32096x, null);
            }
        }
    }

    private static long w(B b10) {
        b10.U(8);
        return p166m1.a.c(b10.q()) == 0 ? b10.J() : b10.M();
    }

    private static void x(p166m1.a.C0584a c0584a, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws C {
        int size = c0584a.f32015d.size();
        for (int i11 = 0; i11 < size; i11++) {
            p166m1.a.C0584a c0584a2 = (p166m1.a.C0584a) c0584a.f32015d.get(i11);
            if (c0584a2.f32012a == 1953653094) {
                G(c0584a2, sparseArray, z10, i10, bArr);
            }
        }
    }

    private static void y(B b10, u uVar) throws C {
        b10.U(8);
        int iQ = b10.q();
        if ((p166m1.a.b(iQ) & 1) == 1) {
            b10.V(8);
        }
        int iL = b10.L();
        if (iL == 1) {
            uVar.f32183d += p166m1.a.c(iQ) == 0 ? b10.J() : b10.M();
        } else {
            throw C.a("Unexpected saio entry count: " + iL, null);
        }
    }

    private static void z(t tVar, B b10, u uVar) throws C {
        int i10;
        int i11 = tVar.f32178d;
        b10.U(8);
        if ((p166m1.a.b(b10.q()) & 1) == 1) {
            b10.V(8);
        }
        int iH = b10.H();
        int iL = b10.L();
        if (iL > uVar.f32185f) {
            throw C.a("Saiz sample count " + iL + " is greater than fragment sample count" + uVar.f32185f, null);
        }
        if (iH == 0) {
            boolean[] zArr = uVar.f32192m;
            i10 = 0;
            for (int i12 = 0; i12 < iL; i12++) {
                int iH2 = b10.H();
                i10 += iH2;
                zArr[i12] = iH2 > i11;
            }
        } else {
            i10 = iH * iL;
            Arrays.fill(uVar.f32192m, 0, iL, iH > i11);
        }
        Arrays.fill(uVar.f32192m, iL, uVar.f32185f, false);
        if (i10 > 0) {
            uVar.d(i10);
        }
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        int size = this.f32077e.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) this.f32077e.valueAt(i10)).k();
        }
        this.f32087o.clear();
        this.f32096x = 0;
        this.f32097y = j11;
        this.f32086n.clear();
        g();
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f32069G = (this.f32074b & 32) == 0 ? new p205p1.u(rVar, this.f32073a) : rVar;
        g();
        n();
        s sVar = this.f32075c;
        if (sVar != null) {
            this.f32077e.put(0, new b(rVar.b(0, sVar.f32165b), new v(this.f32075c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new d(0, 0, 0, 0)));
            this.f32069G.r();
        }
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        while (true) {
            int i11 = this.f32090r;
            if (i11 != 0) {
                if (i11 == 1) {
                    N(interfaceC0885q);
                } else if (i11 == 2) {
                    O(interfaceC0885q);
                } else if (P(interfaceC0885q)) {
                    return 0;
                }
            } else if (!M(interfaceC0885q)) {
                return -1;
            }
        }
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        S0.N nB = r.b(interfaceC0885q);
        this.f32089q = nB != null ? AbstractC1768x.x(nB) : AbstractC1768x.w();
        return nB == null;
    }

    @Override // S0.InterfaceC0884p
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC1768x j() {
        return this.f32089q;
    }

    public h(s.a aVar, int i10, H h10, s sVar, List list, O o10) {
        this.f32073a = aVar;
        this.f32074b = i10;
        this.f32083k = h10;
        this.f32075c = sVar;
        this.f32076d = Collections.unmodifiableList(list);
        this.f32088p = o10;
        this.f32084l = new c();
        this.f32085m = new B(16);
        this.f32078f = new B(d.f33534a);
        this.f32079g = new B(5);
        this.f32080h = new B();
        byte[] bArr = new byte[16];
        this.f32081i = bArr;
        this.f32082j = new B(bArr);
        this.f32086n = new ArrayDeque();
        this.f32087o = new ArrayDeque();
        this.f32077e = new SparseArray();
        this.f32089q = AbstractC1768x.w();
        this.f32098z = -9223372036854775807L;
        this.f32097y = -9223372036854775807L;
        this.f32063A = -9223372036854775807L;
        this.f32069G = r.f6770L;
        this.f32070H = new O[0];
        this.f32071I = new O[0];
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }

    protected s p(s sVar) {
        return sVar;
    }
}
