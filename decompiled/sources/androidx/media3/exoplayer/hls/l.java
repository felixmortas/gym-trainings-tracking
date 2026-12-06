package androidx.media3.exoplayer.hls;

import A0.t;
import A0.u;
import J0.C0807y;
import J0.K;
import J0.a0;
import J0.b0;
import J0.c0;
import J0.l0;
import N0.x;
import S0.C0881m;
import S0.J;
import S0.O;
import S0.r;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.C;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p086g1.m;
import p152l0.A;
import p152l0.C2208o;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;
import p152l0.L;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;
import p282v0.F;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class l implements O0.l.b, O0.l.f, c0, r, a0.d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Set f14860f0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f14861A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f14862B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14863C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f14864D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f14865E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private C2212t f14866F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private C2212t f14867G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f14868H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private l0 f14869I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Set f14870Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int[] f14871R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f14872S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f14873T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean[] f14874U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean[] f14875V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private long f14876W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private long f14877X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f14878Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f14879Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14880a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f14881a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14882b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f14883b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f14884c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f14885c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.c f14886d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C2208o f14887d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final O0.b f14888e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private e f14889e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2212t f14890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u f14891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t.a f14892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final O0.k f14893i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final K.a f14895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f14896l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayList f14898n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f14899o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f14900p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f14901q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f14902r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ArrayList f14903s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f14904t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private L0.e f14905u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d[] f14906v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Set f14908x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SparseIntArray f14909y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private O f14910z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0.l f14894j = new O0.l("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.c.b f14897m = new androidx.media3.exoplayer.hls.c.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[] f14907w = new int[0];

    public interface b extends c0.a {
        void i();

        void o(Uri uri);
    }

    private static class c implements O {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final C2212t f14911g = new C2212t.b().o0("application/id3").K();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final C2212t f14912h = new C2212t.b().o0("application/x-emsg").K();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p044d1.b f14913a = new p044d1.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f14914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C2212t f14915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C2212t f14916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f14917e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f14918f;

        public c(O o10, int i10) {
            this.f14914b = o10;
            if (i10 == 1) {
                this.f14915c = f14911g;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i10);
                }
                this.f14915c = f14912h;
            }
            this.f14917e = new byte[0];
            this.f14918f = 0;
        }

        private boolean g(p044d1.a aVar) {
            C2212t c2212tA = aVar.a();
            return c2212tA != null && N.c(this.f14915c.f31420n, c2212tA.f31420n);
        }

        private void h(int i10) {
            byte[] bArr = this.f14917e;
            if (bArr.length < i10) {
                this.f14917e = Arrays.copyOf(bArr, i10 + (i10 / 2));
            }
        }

        private B i(int i10, int i11) {
            int i12 = this.f14918f - i11;
            B b10 = new B(Arrays.copyOfRange(this.f14917e, i12 - i10, i12));
            byte[] bArr = this.f14917e;
            System.arraycopy(bArr, i12, bArr, 0, i11);
            this.f14918f = i11;
            return b10;
        }

        @Override // S0.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            AbstractC2240a.e(this.f14916d);
            B bI = i(i11, i12);
            if (!N.c(this.f14916d.f31420n, this.f14915c.f31420n)) {
                if (!"application/x-emsg".equals(this.f14916d.f31420n)) {
                    q.h("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f14916d.f31420n);
                    return;
                }
                p044d1.a aVarC = this.f14913a.c(bI);
                if (!g(aVarC)) {
                    q.h("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f14915c.f31420n, aVarC.a()));
                    return;
                }
                bI = new B((byte[]) AbstractC2240a.e(aVarC.t()));
            }
            int iA = bI.a();
            this.f14914b.c(bI, iA);
            this.f14914b.a(j10, i10, iA, 0, aVar);
        }

        @Override // S0.O
        public int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11) throws EOFException {
            h(this.f14918f + i10);
            int i12 = interfaceC2204k.read(this.f14917e, this.f14918f, i10);
            if (i12 != -1) {
                this.f14918f += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // S0.O
        public void d(C2212t c2212t) {
            this.f14916d = c2212t;
            this.f14914b.d(this.f14915c);
        }

        @Override // S0.O
        public void e(B b10, int i10, int i11) {
            h(this.f14918f + i10);
            b10.l(this.f14917e, this.f14918f, i10);
            this.f14918f += i10;
        }
    }

    private static final class d extends a0 {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final Map f14919H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private C2208o f14920I;

        private A h0(A a10) {
            if (a10 == null) {
                return null;
            }
            int iW = a10.w();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= iW) {
                    i11 = -1;
                    break;
                }
                A.b bVarV = a10.v(i11);
                if ((bVarV instanceof m) && "com.apple.streaming.transportStreamTimestamp".equals(((m) bVarV).f28289b)) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return a10;
            }
            if (iW == 1) {
                return null;
            }
            A.b[] bVarArr = new A.b[iW - 1];
            while (i10 < iW) {
                if (i10 != i11) {
                    bVarArr[i10 < i11 ? i10 : i10 - 1] = a10.v(i10);
                }
                i10++;
            }
            return new A(bVarArr);
        }

        @Override // J0.a0, S0.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            super.a(j10, i10, i11, i12, aVar);
        }

        public void i0(C2208o c2208o) {
            this.f14920I = c2208o;
            J();
        }

        public void j0(e eVar) {
            f0(eVar.f14809k);
        }

        @Override // J0.a0
        public C2212t x(C2212t c2212t) {
            C2208o c2208o;
            C2208o c2208o2 = this.f14920I;
            if (c2208o2 == null) {
                c2208o2 = c2212t.f31424r;
            }
            if (c2208o2 != null && (c2208o = (C2208o) this.f14919H.get(c2208o2.f31351c)) != null) {
                c2208o2 = c2208o;
            }
            A aH0 = h0(c2212t.f31417k);
            if (c2208o2 != c2212t.f31424r || aH0 != c2212t.f31417k) {
                c2212t = c2212t.a().U(c2208o2).h0(aH0).K();
            }
            return super.x(c2212t);
        }

        private d(O0.b bVar, u uVar, t.a aVar, Map map) {
            super(bVar, uVar, aVar);
            this.f14919H = map;
        }
    }

    public l(String str, int i10, b bVar, androidx.media3.exoplayer.hls.c cVar, Map map, O0.b bVar2, long j10, C2212t c2212t, u uVar, t.a aVar, O0.k kVar, K.a aVar2, int i11) {
        this.f14880a = str;
        this.f14882b = i10;
        this.f14884c = bVar;
        this.f14886d = cVar;
        this.f14904t = map;
        this.f14888e = bVar2;
        this.f14890f = c2212t;
        this.f14891g = uVar;
        this.f14892h = aVar;
        this.f14893i = kVar;
        this.f14895k = aVar2;
        this.f14896l = i11;
        Set set = f14860f0;
        this.f14908x = new HashSet(set.size());
        this.f14909y = new SparseIntArray(set.size());
        this.f14906v = new d[0];
        this.f14875V = new boolean[0];
        this.f14874U = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f14898n = arrayList;
        this.f14899o = Collections.unmodifiableList(arrayList);
        this.f14903s = new ArrayList();
        this.f14900p = new Runnable() { // from class: androidx.media3.exoplayer.hls.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f14858a.U();
            }
        };
        this.f14901q = new Runnable() { // from class: androidx.media3.exoplayer.hls.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f14859a.d0();
            }
        };
        this.f14902r = N.A();
        this.f14876W = j10;
        this.f14877X = j10;
    }

    private void A() {
        C2212t c2212t;
        int length = this.f14906v.length;
        int i10 = -2;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int i13 = 2;
            if (i12 >= length) {
                break;
            }
            String str = ((C2212t) AbstractC2240a.i(this.f14906v[i12].G())).f31420n;
            if (!p152l0.B.s(str)) {
                i13 = p152l0.B.o(str) ? 1 : p152l0.B.r(str) ? 3 : -2;
            }
            if (N(i13) > N(i10)) {
                i11 = i12;
                i10 = i13;
            } else if (i13 == i10 && i11 != -1) {
                i11 = -1;
            }
            i12++;
        }
        L l10 = this.f14886d.l();
        int i14 = l10.f31122a;
        this.f14872S = -1;
        this.f14871R = new int[length];
        for (int i15 = 0; i15 < length; i15++) {
            this.f14871R[i15] = i15;
        }
        L[] lArr = new L[length];
        int i16 = 0;
        while (i16 < length) {
            C2212t c2212t2 = (C2212t) AbstractC2240a.i(this.f14906v[i16].G());
            if (i16 == i11) {
                C2212t[] c2212tArr = new C2212t[i14];
                for (int i17 = 0; i17 < i14; i17++) {
                    C2212t c2212tA = l10.a(i17);
                    if (i10 == 1 && (c2212t = this.f14890f) != null) {
                        c2212tA = c2212tA.h(c2212t);
                    }
                    c2212tArr[i17] = i14 == 1 ? c2212t2.h(c2212tA) : G(c2212tA, c2212t2, true);
                }
                lArr[i16] = new L(this.f14880a, c2212tArr);
                this.f14872S = i16;
            } else {
                C2212t c2212t3 = (i10 == 2 && p152l0.B.o(c2212t2.f31420n)) ? this.f14890f : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f14880a);
                sb2.append(":muxed:");
                sb2.append(i16 < i11 ? i16 : i16 - 1);
                lArr[i16] = new L(sb2.toString(), G(c2212t3, c2212t2, false));
            }
            i16++;
        }
        this.f14869I = F(lArr);
        AbstractC2240a.g(this.f14870Q == null);
        this.f14870Q = Collections.EMPTY_SET;
    }

    private boolean B(int i10) {
        for (int i11 = i10; i11 < this.f14898n.size(); i11++) {
            if (((e) this.f14898n.get(i11)).f14812n) {
                return false;
            }
        }
        e eVar = (e) this.f14898n.get(i10);
        for (int i12 = 0; i12 < this.f14906v.length; i12++) {
            if (this.f14906v[i12].D() > eVar.l(i12)) {
                return false;
            }
        }
        return true;
    }

    private static C0881m D(int i10, int i11) {
        q.h("HlsSampleStreamWrapper", "Unmapped track with id " + i10 + " of type " + i11);
        return new C0881m();
    }

    private a0 E(int i10, int i11) {
        int length = this.f14906v.length;
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        d dVar = new d(this.f14888e, this.f14891g, this.f14892h, this.f14904t);
        dVar.b0(this.f14876W);
        if (z10) {
            dVar.i0(this.f14887d0);
        }
        dVar.a0(this.f14885c0);
        e eVar = this.f14889e0;
        if (eVar != null) {
            dVar.j0(eVar);
        }
        dVar.d0(this);
        int i12 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f14907w, i12);
        this.f14907w = iArrCopyOf;
        iArrCopyOf[length] = i10;
        this.f14906v = (d[]) N.X0(this.f14906v, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f14875V, i12);
        this.f14875V = zArrCopyOf;
        zArrCopyOf[length] = z10;
        this.f14873T |= z10;
        this.f14908x.add(Integer.valueOf(i11));
        this.f14909y.append(i11, length);
        if (N(i11) > N(this.f14861A)) {
            this.f14862B = length;
            this.f14861A = i11;
        }
        this.f14874U = Arrays.copyOf(this.f14874U, i12);
        return dVar;
    }

    private l0 F(L[] lArr) {
        for (int i10 = 0; i10 < lArr.length; i10++) {
            L l10 = lArr[i10];
            C2212t[] c2212tArr = new C2212t[l10.f31122a];
            for (int i11 = 0; i11 < l10.f31122a; i11++) {
                C2212t c2212tA = l10.a(i11);
                c2212tArr[i11] = c2212tA.b(this.f14891g.e(c2212tA));
            }
            lArr[i10] = new L(l10.f31123b, c2212tArr);
        }
        return new l0(lArr);
    }

    private static C2212t G(C2212t c2212t, C2212t c2212t2, boolean z10) {
        String strD;
        String strG;
        if (c2212t == null) {
            return c2212t2;
        }
        int iK = p152l0.B.k(c2212t2.f31420n);
        if (N.T(c2212t.f31416j, iK) == 1) {
            strD = N.U(c2212t.f31416j, iK);
            strG = p152l0.B.g(strD);
        } else {
            strD = p152l0.B.d(c2212t.f31416j, c2212t2.f31420n);
            strG = c2212t2.f31420n;
        }
        C2212t.b bVarO = c2212t2.a().a0(c2212t.f31407a).c0(c2212t.f31408b).d0(c2212t.f31409c).e0(c2212t.f31410d).q0(c2212t.f31411e).m0(c2212t.f31412f).M(z10 ? c2212t.f31413g : -1).j0(z10 ? c2212t.f31414h : -1).O(strD);
        if (iK == 2) {
            bVarO.v0(c2212t.f31426t).Y(c2212t.f31427u).X(c2212t.f31428v);
        }
        if (strG != null) {
            bVarO.o0(strG);
        }
        int i10 = c2212t.f31396B;
        if (i10 != -1 && iK == 1) {
            bVarO.N(i10);
        }
        A aJ = c2212t.f31417k;
        if (aJ != null) {
            A a10 = c2212t2.f31417k;
            if (a10 != null) {
                aJ = a10.j(aJ);
            }
            bVarO.h0(aJ);
        }
        return bVarO.K();
    }

    private void H(int i10) {
        AbstractC2240a.g(!this.f14894j.j());
        while (true) {
            if (i10 >= this.f14898n.size()) {
                i10 = -1;
                break;
            } else if (B(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = L().f4372h;
        e eVarI = I(i10);
        if (this.f14898n.isEmpty()) {
            this.f14877X = this.f14876W;
        } else {
            ((e) C.d(this.f14898n)).n();
        }
        this.f14881a0 = false;
        this.f14895k.w(this.f14861A, eVarI.f4371g, j10);
    }

    private e I(int i10) {
        e eVar = (e) this.f14898n.get(i10);
        ArrayList arrayList = this.f14898n;
        N.f1(arrayList, i10, arrayList.size());
        for (int i11 = 0; i11 < this.f14906v.length; i11++) {
            this.f14906v[i11].u(eVar.l(i11));
        }
        return eVar;
    }

    private boolean J(e eVar) {
        int i10 = eVar.f14809k;
        int length = this.f14906v.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f14874U[i11] && this.f14906v[i11].Q() == i10) {
                return false;
            }
        }
        return true;
    }

    private static boolean K(C2212t c2212t, C2212t c2212t2) {
        String str = c2212t.f31420n;
        String str2 = c2212t2.f31420n;
        int iK = p152l0.B.k(str);
        if (iK != 3) {
            return iK == p152l0.B.k(str2);
        }
        if (N.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c2212t.f31401G == c2212t2.f31401G;
        }
        return false;
    }

    private e L() {
        ArrayList arrayList = this.f14898n;
        return (e) arrayList.get(arrayList.size() - 1);
    }

    private O M(int i10, int i11) {
        AbstractC2240a.a(f14860f0.contains(Integer.valueOf(i11)));
        int i12 = this.f14909y.get(i11, -1);
        if (i12 == -1) {
            return null;
        }
        if (this.f14908x.add(Integer.valueOf(i11))) {
            this.f14907w[i12] = i10;
        }
        return this.f14907w[i12] == i10 ? this.f14906v[i12] : D(i10, i11);
    }

    private static int N(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    private void O(e eVar) {
        this.f14889e0 = eVar;
        this.f14866F = eVar.f4368d;
        this.f14877X = -9223372036854775807L;
        this.f14898n.add(eVar);
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        for (d dVar : this.f14906v) {
            aVarN.a(Integer.valueOf(dVar.H()));
        }
        eVar.m(this, aVarN.k());
        for (d dVar2 : this.f14906v) {
            dVar2.j0(eVar);
            if (eVar.f14812n) {
                dVar2.g0();
            }
        }
    }

    private static boolean P(L0.e eVar) {
        return eVar instanceof e;
    }

    private boolean Q() {
        return this.f14877X != -9223372036854775807L;
    }

    private void T() {
        int i10 = this.f14869I.f4046a;
        int[] iArr = new int[i10];
        this.f14871R = iArr;
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = 0;
            while (true) {
                d[] dVarArr = this.f14906v;
                if (i12 >= dVarArr.length) {
                    break;
                }
                if (K((C2212t) AbstractC2240a.i(dVarArr[i12].G()), this.f14869I.b(i11).a(0))) {
                    this.f14871R[i11] = i12;
                    break;
                }
                i12++;
            }
        }
        Iterator it = this.f14903s.iterator();
        while (it.hasNext()) {
            ((h) it.next()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (!this.f14868H && this.f14871R == null && this.f14863C) {
            for (d dVar : this.f14906v) {
                if (dVar.G() == null) {
                    return;
                }
            }
            if (this.f14869I != null) {
                T();
                return;
            }
            A();
            m0();
            this.f14884c.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        this.f14863C = true;
        U();
    }

    private void h0() {
        for (d dVar : this.f14906v) {
            dVar.W(this.f14878Y);
        }
        this.f14878Y = false;
    }

    private boolean i0(long j10, e eVar) {
        int length = this.f14906v.length;
        for (int i10 = 0; i10 < length; i10++) {
            d dVar = this.f14906v[i10];
            if (!(eVar != null ? dVar.Y(eVar.l(i10)) : dVar.Z(j10, false)) && (this.f14875V[i10] || !this.f14873T)) {
                return false;
            }
        }
        return true;
    }

    private void m0() {
        this.f14864D = true;
    }

    private void r0(b0[] b0VarArr) {
        this.f14903s.clear();
        for (b0 b0Var : b0VarArr) {
            if (b0Var != null) {
                this.f14903s.add((h) b0Var);
            }
        }
    }

    private void y() {
        AbstractC2240a.g(this.f14864D);
        AbstractC2240a.e(this.f14869I);
        AbstractC2240a.e(this.f14870Q);
    }

    public void C() {
        if (this.f14864D) {
            return;
        }
        a(new W.b().f(this.f14876W).d());
    }

    public boolean R(int i10) {
        return !Q() && this.f14906v[i10].L(this.f14881a0);
    }

    public boolean S() {
        return this.f14861A == 2;
    }

    public void V() {
        this.f14894j.c();
        this.f14886d.q();
    }

    public void W(int i10) {
        V();
        this.f14906v[i10].N();
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public void i(L0.e eVar, long j10, long j11, boolean z10) {
        this.f14905u = null;
        C0807y c0807y = new C0807y(eVar.f4365a, eVar.f4366b, eVar.e(), eVar.d(), j10, j11, eVar.a());
        this.f14893i.c(eVar.f4365a);
        this.f14895k.k(c0807y, eVar.f4367c, this.f14882b, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h);
        if (z10) {
            return;
        }
        if (Q() || this.f14865E == 0) {
            h0();
        }
        if (this.f14865E > 0) {
            this.f14884c.b(this);
        }
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void m(L0.e eVar, long j10, long j11) {
        this.f14905u = null;
        this.f14886d.s(eVar);
        C0807y c0807y = new C0807y(eVar.f4365a, eVar.f4366b, eVar.e(), eVar.d(), j10, j11, eVar.a());
        this.f14893i.c(eVar.f4365a);
        this.f14895k.n(c0807y, eVar.f4367c, this.f14882b, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h);
        if (this.f14864D) {
            this.f14884c.b(this);
        } else {
            a(new W.b().f(this.f14876W).d());
        }
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public O0.l.c o(L0.e eVar, long j10, long j11, IOException iOException, int i10) {
        O0.l.c cVarH;
        int i11;
        boolean zP = P(eVar);
        if (zP && !((e) eVar).p() && (iOException instanceof p230r0.u) && ((i11 = ((p230r0.u) iOException).f35000d) == 410 || i11 == 404)) {
            return O0.l.f5337d;
        }
        long jA = eVar.a();
        C0807y c0807y = new C0807y(eVar.f4365a, eVar.f4366b, eVar.e(), eVar.d(), j10, j11, jA);
        O0.k.c cVar = new O0.k.c(c0807y, new J0.B(eVar.f4367c, this.f14882b, eVar.f4368d, eVar.f4369e, eVar.f4370f, N.A1(eVar.f4371g), N.A1(eVar.f4372h)), iOException, i10);
        O0.k.b bVarA = this.f14893i.a(N0.C.c(this.f14886d.m()), cVar);
        boolean zP2 = (bVarA == null || bVarA.f5331a != 2) ? false : this.f14886d.p(eVar, bVarA.f5332b);
        if (zP2) {
            if (zP && jA == 0) {
                ArrayList arrayList = this.f14898n;
                AbstractC2240a.g(((e) arrayList.remove(arrayList.size() - 1)) == eVar);
                if (this.f14898n.isEmpty()) {
                    this.f14877X = this.f14876W;
                } else {
                    ((e) C.d(this.f14898n)).n();
                }
            }
            cVarH = O0.l.f5339f;
        } else {
            long jD = this.f14893i.d(cVar);
            cVarH = jD != -9223372036854775807L ? O0.l.h(false, jD) : O0.l.f5340g;
        }
        O0.l.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.f14895k.p(c0807y, eVar.f4367c, this.f14882b, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h, iOException, !zC);
        if (!zC) {
            this.f14905u = null;
            this.f14893i.c(eVar.f4365a);
        }
        if (zP2) {
            if (!this.f14864D) {
                a(new W.b().f(this.f14876W).d());
                return cVar2;
            }
            this.f14884c.b(this);
        }
        return cVar2;
    }

    @Override // J0.c0
    public boolean a(W w10) {
        List list;
        long jMax;
        if (this.f14881a0 || this.f14894j.j() || this.f14894j.i()) {
            return false;
        }
        if (Q()) {
            list = Collections.EMPTY_LIST;
            jMax = this.f14877X;
            for (d dVar : this.f14906v) {
                dVar.b0(this.f14877X);
            }
        } else {
            list = this.f14899o;
            e eVarL = L();
            jMax = eVarL.g() ? eVarL.f4372h : Math.max(this.f14876W, eVarL.f4371g);
        }
        List list2 = list;
        long j10 = jMax;
        this.f14897m.a();
        this.f14886d.g(w10, j10, list2, this.f14864D || !list2.isEmpty(), this.f14897m);
        androidx.media3.exoplayer.hls.c.b bVar = this.f14897m;
        boolean z10 = bVar.f14783b;
        L0.e eVar = bVar.f14782a;
        Uri uri = bVar.f14784c;
        if (z10) {
            this.f14877X = -9223372036854775807L;
            this.f14881a0 = true;
            return true;
        }
        if (eVar == null) {
            if (uri != null) {
                this.f14884c.o(uri);
            }
            return false;
        }
        if (P(eVar)) {
            O((e) eVar);
        }
        this.f14905u = eVar;
        this.f14895k.t(new C0807y(eVar.f4365a, eVar.f4366b, this.f14894j.n(eVar, this, this.f14893i.b(eVar.f4367c))), eVar.f4367c, this.f14882b, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h);
        return true;
    }

    public void a0() {
        this.f14908x.clear();
    }

    @Override // S0.r
    public O b(int i10, int i11) {
        O oE;
        if (!f14860f0.contains(Integer.valueOf(i11))) {
            int i12 = 0;
            while (true) {
                O[] oArr = this.f14906v;
                if (i12 >= oArr.length) {
                    oE = null;
                    break;
                }
                if (this.f14907w[i12] == i10) {
                    oE = oArr[i12];
                    break;
                }
                i12++;
            }
        } else {
            oE = M(i10, i11);
        }
        if (oE == null) {
            if (this.f14883b0) {
                return D(i10, i11);
            }
            oE = E(i10, i11);
        }
        if (i11 != 5) {
            return oE;
        }
        if (this.f14910z == null) {
            this.f14910z = new c(oE, this.f14896l);
        }
        return this.f14910z;
    }

    public boolean b0(Uri uri, O0.k.c cVar, boolean z10) {
        O0.k.b bVarA;
        if (!this.f14886d.r(uri)) {
            return true;
        }
        long j10 = (z10 || (bVarA = this.f14893i.a(N0.C.c(this.f14886d.m()), cVar)) == null || bVarA.f5331a != 2) ? -9223372036854775807L : bVarA.f5332b;
        return this.f14886d.t(uri, j10) && j10 != -9223372036854775807L;
    }

    @Override // J0.a0.d
    public void c(C2212t c2212t) {
        this.f14902r.post(this.f14900p);
    }

    public void c0() {
        if (this.f14898n.isEmpty()) {
            return;
        }
        final e eVar = (e) C.d(this.f14898n);
        int iD = this.f14886d.d(eVar);
        if (iD == 1) {
            eVar.u();
            return;
        }
        if (iD == 0) {
            this.f14902r.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14856a.f14884c.o(eVar.f14811m);
                }
            });
        } else if (iD == 2 && !this.f14881a0 && this.f14894j.j()) {
            this.f14894j.f();
        }
    }

    @Override // J0.c0
    public long d() {
        if (Q()) {
            return this.f14877X;
        }
        if (this.f14881a0) {
            return Long.MIN_VALUE;
        }
        return L().f4372h;
    }

    @Override // J0.c0
    public boolean e() {
        return this.f14894j.j();
    }

    public void e0(L[] lArr, int i10, int... iArr) {
        this.f14869I = F(lArr);
        this.f14870Q = new HashSet();
        for (int i11 : iArr) {
            this.f14870Q.add(this.f14869I.b(i11));
        }
        this.f14872S = i10;
        Handler handler = this.f14902r;
        final b bVar = this.f14884c;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: B0.g
            @Override // java.lang.Runnable
            public final void run() {
                bVar.i();
            }
        });
        m0();
    }

    @Override // J0.c0
    public long f() {
        if (this.f14881a0) {
            return Long.MIN_VALUE;
        }
        if (Q()) {
            return this.f14877X;
        }
        long jMax = this.f14876W;
        e eVarL = L();
        if (!eVarL.g()) {
            if (this.f14898n.size() > 1) {
                ArrayList arrayList = this.f14898n;
                eVarL = (e) arrayList.get(arrayList.size() - 2);
            } else {
                eVarL = null;
            }
        }
        if (eVarL != null) {
            jMax = Math.max(jMax, eVarL.f4372h);
        }
        if (this.f14863C) {
            for (d dVar : this.f14906v) {
                jMax = Math.max(jMax, dVar.A());
            }
        }
        return jMax;
    }

    public int f0(int i10, p282v0.A a10, p269u0.f fVar, int i11) {
        if (Q()) {
            return -3;
        }
        int i12 = 0;
        if (!this.f14898n.isEmpty()) {
            int i13 = 0;
            while (i13 < this.f14898n.size() - 1 && J((e) this.f14898n.get(i13))) {
                i13++;
            }
            N.f1(this.f14898n, 0, i13);
            e eVar = (e) this.f14898n.get(0);
            C2212t c2212t = eVar.f4368d;
            if (!c2212t.equals(this.f14867G)) {
                this.f14895k.h(this.f14882b, c2212t, eVar.f4369e, eVar.f4370f, eVar.f4371g);
            }
            this.f14867G = c2212t;
        }
        if (!this.f14898n.isEmpty() && !((e) this.f14898n.get(0)).p()) {
            return -3;
        }
        int iS = this.f14906v[i10].S(a10, fVar, i11, this.f14881a0);
        if (iS == -5) {
            C2212t c2212tH = (C2212t) AbstractC2240a.e(a10.f36293b);
            if (i10 == this.f14862B) {
                int iD = com.google.common.primitives.f.d(this.f14906v[i10].Q());
                while (i12 < this.f14898n.size() && ((e) this.f14898n.get(i12)).f14809k != iD) {
                    i12++;
                }
                c2212tH = c2212tH.h(i12 < this.f14898n.size() ? ((e) this.f14898n.get(i12)).f4368d : (C2212t) AbstractC2240a.e(this.f14866F));
            }
            a10.f36293b = c2212tH;
        }
        return iS;
    }

    public long g(long j10, F f10) {
        return this.f14886d.c(j10, f10);
    }

    public void g0() {
        if (this.f14864D) {
            for (d dVar : this.f14906v) {
                dVar.R();
            }
        }
        this.f14886d.u();
        this.f14894j.m(this);
        this.f14902r.removeCallbacksAndMessages(null);
        this.f14868H = true;
        this.f14903s.clear();
    }

    @Override // J0.c0
    public void h(long j10) {
        if (this.f14894j.i() || Q()) {
            return;
        }
        if (this.f14894j.j()) {
            AbstractC2240a.e(this.f14905u);
            if (this.f14886d.y(j10, this.f14905u, this.f14899o)) {
                this.f14894j.f();
                return;
            }
            return;
        }
        int size = this.f14899o.size();
        while (size > 0 && this.f14886d.d((e) this.f14899o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f14899o.size()) {
            H(size);
        }
        int iJ = this.f14886d.j(j10, this.f14899o);
        if (iJ < this.f14898n.size()) {
            H(iJ);
        }
    }

    public boolean j0(long j10, boolean z10) {
        e eVar;
        this.f14876W = j10;
        if (Q()) {
            this.f14877X = j10;
            return true;
        }
        if (!this.f14886d.n()) {
            eVar = null;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f14898n.size()) {
                eVar = null;
                break;
            }
            eVar = (e) this.f14898n.get(i10);
            if (eVar.f4371g == j10) {
                break;
            }
            i10++;
        }
        if (this.f14863C && !z10 && i0(j10, eVar)) {
            return false;
        }
        this.f14877X = j10;
        this.f14881a0 = false;
        this.f14898n.clear();
        if (this.f14894j.j()) {
            if (this.f14863C) {
                for (d dVar : this.f14906v) {
                    dVar.r();
                }
            }
            this.f14894j.f();
        } else {
            this.f14894j.g();
            h0();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    public boolean k0(x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10, boolean z10) {
        boolean z11;
        y();
        int i10 = this.f14865E;
        int i11 = 0;
        for (int i12 = 0; i12 < xVarArr.length; i12++) {
            h hVar = (h) b0VarArr[i12];
            if (hVar != null && (xVarArr[i12] == null || !zArr[i12])) {
                this.f14865E--;
                hVar.e();
                b0VarArr[i12] = null;
            }
        }
        boolean z12 = z10 || (!this.f14879Z ? j10 == this.f14876W : i10 != 0);
        x xVarM = this.f14886d.m();
        boolean z13 = z12;
        x xVar = xVarM;
        for (int i13 = 0; i13 < xVarArr.length; i13++) {
            x xVar2 = xVarArr[i13];
            if (xVar2 != null) {
                int iD = this.f14869I.d(xVar2.m());
                if (iD == this.f14872S) {
                    this.f14886d.x(xVar2);
                    xVar = xVar2;
                }
                if (b0VarArr[i13] == null) {
                    this.f14865E++;
                    h hVar2 = new h(this, iD);
                    b0VarArr[i13] = hVar2;
                    zArr2[i13] = true;
                    if (this.f14871R != null) {
                        hVar2.a();
                        if (!z13) {
                            d dVar = this.f14906v[this.f14871R[iD]];
                            z13 = (dVar.D() == 0 || dVar.Z(j10, true)) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.f14865E == 0) {
            this.f14886d.u();
            this.f14867G = null;
            this.f14878Y = true;
            this.f14898n.clear();
            if (this.f14894j.j()) {
                if (this.f14863C) {
                    d[] dVarArr = this.f14906v;
                    int length = dVarArr.length;
                    while (i11 < length) {
                        dVarArr[i11].r();
                        i11++;
                    }
                }
                this.f14894j.f();
            } else {
                h0();
            }
        } else {
            if (this.f14898n.isEmpty() || N.c(xVar, xVarM)) {
                z11 = z10;
            } else {
                if (!this.f14879Z) {
                    long j11 = j10 < 0 ? -j10 : 0L;
                    e eVarL = L();
                    x xVar3 = xVar;
                    xVar3.e(j10, j11, -9223372036854775807L, this.f14899o, this.f14886d.a(eVarL, j10));
                    if (xVar3.p() == this.f14886d.l().b(eVarL.f4368d)) {
                        z11 = z10;
                    }
                }
                this.f14878Y = true;
                z11 = true;
                z13 = true;
            }
            if (z13) {
                j0(j10, z11);
                while (i11 < b0VarArr.length) {
                    if (b0VarArr[i11] != null) {
                        zArr2[i11] = true;
                    }
                    i11++;
                }
            }
        }
        r0(b0VarArr);
        this.f14879Z = true;
        return z13;
    }

    public void l0(C2208o c2208o) {
        if (N.c(this.f14887d0, c2208o)) {
            return;
        }
        this.f14887d0 = c2208o;
        int i10 = 0;
        while (true) {
            d[] dVarArr = this.f14906v;
            if (i10 >= dVarArr.length) {
                return;
            }
            if (this.f14875V[i10]) {
                dVarArr[i10].i0(c2208o);
            }
            i10++;
        }
    }

    public void n0(boolean z10) {
        this.f14886d.w(z10);
    }

    public void o0(long j10) {
        if (this.f14885c0 != j10) {
            this.f14885c0 = j10;
            for (d dVar : this.f14906v) {
                dVar.a0(j10);
            }
        }
    }

    @Override // O0.l.f
    public void p() {
        for (d dVar : this.f14906v) {
            dVar.T();
        }
    }

    public int p0(int i10, long j10) throws Throwable {
        if (Q()) {
            return 0;
        }
        d dVar = this.f14906v[i10];
        int iF = dVar.F(j10, this.f14881a0);
        e eVar = (e) C.e(this.f14898n, null);
        if (eVar != null && !eVar.p()) {
            iF = Math.min(iF, eVar.l(i10) - dVar.D());
        }
        dVar.e0(iF);
        return iF;
    }

    public void q() throws p152l0.C {
        V();
        if (this.f14881a0 && !this.f14864D) {
            throw p152l0.C.a("Loading finished before preparation is complete.", null);
        }
    }

    public void q0(int i10) {
        y();
        AbstractC2240a.e(this.f14871R);
        int i11 = this.f14871R[i10];
        AbstractC2240a.g(this.f14874U[i11]);
        this.f14874U[i11] = false;
    }

    @Override // S0.r
    public void r() {
        this.f14883b0 = true;
        this.f14902r.post(this.f14901q);
    }

    public l0 t() {
        y();
        return this.f14869I;
    }

    public void u(long j10, boolean z10) {
        if (!this.f14863C || Q()) {
            return;
        }
        int length = this.f14906v.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f14906v[i10].q(j10, z10, this.f14874U[i10]);
        }
    }

    public int z(int i10) {
        y();
        AbstractC2240a.e(this.f14871R);
        int i11 = this.f14871R[i10];
        if (i11 == -1) {
            return this.f14870Q.contains(this.f14869I.b(i10)) ? -3 : -2;
        }
        boolean[] zArr = this.f14874U;
        if (zArr[i11]) {
            return -2;
        }
        zArr[i11] = true;
        return i11;
    }

    @Override // S0.r
    public void j(J j10) {
    }
}
