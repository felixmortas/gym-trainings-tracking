package p322y1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.r;
import S0.u;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p152l0.C;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;
import p191o0.N;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0884p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final u f38481v = new u() { // from class: y1.I
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return J.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f38485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f38486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f38487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final K.c f38488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s.a f38489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray f38490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SparseBooleanArray f38491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SparseBooleanArray f38492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H f38493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private G f38494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r f38495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f38497p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38498q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f38499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private K f38500s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f38501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f38502u;

    public J(int i10, s.a aVar) {
        this(1, i10, aVar, new H(0L), new C2441j(0), 112800);
    }

    private boolean A(int i10) {
        return this.f38482a == 2 || this.f38497p || !this.f38492k.get(i10, false);
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new J(1, s.a.f33609a)};
    }

    static /* synthetic */ int m(J j10) {
        int i10 = j10.f38496o;
        j10.f38496o = i10 + 1;
        return i10;
    }

    private boolean w(InterfaceC0885q interfaceC0885q) {
        byte[] bArrE = this.f38486e.e();
        if (9400 - this.f38486e.f() < 188) {
            int iA = this.f38486e.a();
            if (iA > 0) {
                System.arraycopy(bArrE, this.f38486e.f(), bArrE, 0, iA);
            }
            this.f38486e.S(bArrE, iA);
        }
        while (this.f38486e.a() < 188) {
            int iG = this.f38486e.g();
            int i10 = interfaceC0885q.read(bArrE, iG, 9400 - iG);
            if (i10 == -1) {
                return false;
            }
            this.f38486e.T(iG + i10);
        }
        return true;
    }

    private int x() throws C {
        int iF = this.f38486e.f();
        int iG = this.f38486e.g();
        int iA = L.a(this.f38486e.e(), iF, iG);
        this.f38486e.U(iA);
        int i10 = iA + 188;
        if (i10 <= iG) {
            this.f38501t = 0;
            return i10;
        }
        int i11 = this.f38501t + (iA - iF);
        this.f38501t = i11;
        if (this.f38482a != 2 || i11 <= 376) {
            return i10;
        }
        throw C.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    private void y(long j10) {
        if (this.f38498q) {
            return;
        }
        this.f38498q = true;
        if (this.f38493l.b() == -9223372036854775807L) {
            this.f38495n.j(new S0.J.b(this.f38493l.b()));
            return;
        }
        G g10 = new G(this.f38493l.c(), this.f38493l.b(), j10, this.f38502u, this.f38484c);
        this.f38494m = g10;
        this.f38495n.j(g10.b());
    }

    private void z() {
        this.f38491j.clear();
        this.f38490i.clear();
        SparseArray sparseArrayA = this.f38488g.a();
        int size = sparseArrayA.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f38490i.put(sparseArrayA.keyAt(i10), (K) sparseArrayA.valueAt(i10));
        }
        this.f38490i.put(0, new E(new a()));
        this.f38500s = null;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        G g10;
        AbstractC2240a.g(this.f38482a != 2);
        int size = this.f38485d.size();
        for (int i10 = 0; i10 < size; i10++) {
            H h10 = (H) this.f38485d.get(i10);
            boolean z10 = h10.f() == -9223372036854775807L;
            if (!z10) {
                long jD = h10.d();
                z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
            }
            if (z10) {
                h10.i(j11);
            }
        }
        if (j11 != 0 && (g10 = this.f38494m) != null) {
            g10.h(j11);
        }
        this.f38486e.Q(0);
        this.f38487f.clear();
        for (int i11 = 0; i11 < this.f38490i.size(); i11++) {
            ((K) this.f38490i.valueAt(i11)).c();
        }
        this.f38501t = 0;
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        if ((this.f38483b & 1) == 0) {
            rVar = new p205p1.u(rVar, this.f38489h);
        }
        this.f38495n = rVar;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        int i11;
        long length = interfaceC0885q.getLength();
        boolean z10 = this.f38482a == 2;
        if (this.f38497p) {
            if (length != -1 && !z10 && !this.f38493l.d()) {
                return this.f38493l.e(interfaceC0885q, i10, this.f38502u);
            }
            y(length);
            if (this.f38499r) {
                this.f38499r = false;
                a(0L, 0L);
                if (interfaceC0885q.getPosition() != 0) {
                    i10.f6601a = 0L;
                    return 1;
                }
            }
            G g10 = this.f38494m;
            if (g10 != null && g10.d()) {
                return this.f38494m.c(interfaceC0885q, i10);
            }
        }
        if (!w(interfaceC0885q)) {
            for (int i12 = 0; i12 < this.f38490i.size(); i12++) {
                K k10 = (K) this.f38490i.valueAt(i12);
                if (k10 instanceof y) {
                    y yVar = (y) k10;
                    if (yVar.d(z10)) {
                        yVar.b(new B(), 1);
                    }
                }
            }
            return -1;
        }
        int iX = x();
        int iG = this.f38486e.g();
        if (iX > iG) {
            return 0;
        }
        int iQ = this.f38486e.q();
        if ((8388608 & iQ) != 0) {
            this.f38486e.U(iX);
            return 0;
        }
        int i13 = (4194304 & iQ) != 0 ? 1 : 0;
        int i14 = (2096896 & iQ) >> 8;
        boolean z11 = (iQ & 32) != 0;
        K k11 = (iQ & 16) != 0 ? (K) this.f38490i.get(i14) : null;
        if (k11 == null) {
            this.f38486e.U(iX);
            return 0;
        }
        if (this.f38482a != 2) {
            int i15 = iQ & 15;
            i11 = 0;
            int i16 = this.f38487f.get(i14, i15 - 1);
            this.f38487f.put(i14, i15);
            if (i16 == i15) {
                this.f38486e.U(iX);
                return 0;
            }
            if (i15 != ((i16 + 1) & 15)) {
                k11.c();
            }
        } else {
            i11 = 0;
        }
        if (z11) {
            int iH = this.f38486e.H();
            i13 |= (this.f38486e.H() & 64) != 0 ? 2 : i11;
            this.f38486e.V(iH - 1);
        }
        boolean z12 = this.f38497p;
        if (A(i14)) {
            this.f38486e.T(iX);
            k11.b(this.f38486e, i13);
            this.f38486e.T(iG);
        }
        if (this.f38482a != 2 && !z12 && this.f38497p && length != -1) {
            this.f38499r = true;
        }
        this.f38486e.U(iX);
        return i11;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        byte[] bArrE = this.f38486e.e();
        interfaceC0885q.n(bArrE, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC0885q.j(i10);
                    return true;
                }
                if (bArrE[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public J(int i10, int i11, s.a aVar, H h10, K.c cVar, int i12) {
        this.f38488g = (K.c) AbstractC2240a.e(cVar);
        this.f38484c = i12;
        this.f38482a = i10;
        this.f38483b = i11;
        this.f38489h = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f38485d = Collections.singletonList(h10);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f38485d = arrayList;
            arrayList.add(h10);
        }
        this.f38486e = new B(new byte[9400], 0);
        this.f38491j = new SparseBooleanArray();
        this.f38492k = new SparseBooleanArray();
        this.f38490i = new SparseArray();
        this.f38487f = new SparseIntArray();
        this.f38493l = new H(i12);
        this.f38495n = r.f6770L;
        this.f38502u = -1;
        z();
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }

    private class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A f38503a = new A(new byte[4]);

        public a() {
        }

        @Override // p322y1.D
        public void b(B b10) {
            if (b10.H() == 0 && (b10.H() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                b10.V(6);
                int iA = b10.a() / 4;
                for (int i10 = 0; i10 < iA; i10++) {
                    b10.k(this.f38503a, 4);
                    int iH = this.f38503a.h(16);
                    this.f38503a.r(3);
                    if (iH == 0) {
                        this.f38503a.r(13);
                    } else {
                        int iH2 = this.f38503a.h(13);
                        if (J.this.f38490i.get(iH2) == null) {
                            J.this.f38490i.put(iH2, new E(J.this.new b(iH2)));
                            J.m(J.this);
                        }
                    }
                }
                if (J.this.f38482a != 2) {
                    J.this.f38490i.remove(0);
                }
            }
        }

        @Override // p322y1.D
        public void a(H h10, r rVar, K.d dVar) {
        }
    }

    private class b implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A f38505a = new A(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f38506b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f38507c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f38508d;

        public b(int i10) {
            this.f38508d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        private K.b c(B b10, int i10) {
            int i11;
            int iF = b10.f();
            int i12 = iF + i10;
            int i13 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iH = 0;
            while (b10.f() < i12) {
                int iH2 = b10.H();
                int iF2 = b10.f() + b10.H();
                if (iF2 > i12) {
                    break;
                }
                if (iH2 == 5) {
                    long J10 = b10.J();
                    if (J10 == 1094921523) {
                        i13 = 129;
                    } else if (J10 == 1161904947) {
                        i13 = 135;
                    } else if (J10 == 1094921524) {
                        i13 = 172;
                    } else if (J10 == 1212503619) {
                        i13 = 36;
                    }
                } else if (iH2 == 106) {
                    i13 = 129;
                } else if (iH2 == 122) {
                    i13 = 135;
                } else if (iH2 == 127) {
                    int iH3 = b10.H();
                    if (iH3 == 21) {
                        i13 = 172;
                    } else if (iH3 == 14) {
                        i13 = 136;
                    } else if (iH3 == 33) {
                        i13 = 139;
                    }
                } else {
                    if (iH2 == 123) {
                        i11 = 138;
                    } else if (iH2 == 10) {
                        String strTrim = b10.E(3).trim();
                        iH = b10.H();
                        str = strTrim;
                    } else if (iH2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (b10.f() < iF2) {
                            String strTrim2 = b10.E(3).trim();
                            int iH4 = b10.H();
                            byte[] bArr = new byte[4];
                            b10.l(bArr, 0, 4);
                            arrayList2.add(new K.a(strTrim2, iH4, bArr));
                        }
                        arrayList = arrayList2;
                        i13 = 89;
                    } else if (iH2 == 111) {
                        i11 = 257;
                    }
                    i13 = i11;
                }
                b10.V(iF2 - b10.f());
            }
            b10.U(i12);
            return new K.b(i13, str, iH, arrayList, Arrays.copyOfRange(b10.e(), iF, i12));
        }

        @Override // p322y1.D
        public void b(B b10) {
            H h10;
            if (b10.H() != 2) {
                return;
            }
            if (J.this.f38482a == 1 || J.this.f38482a == 2 || J.this.f38496o == 1) {
                h10 = (H) J.this.f38485d.get(0);
            } else {
                h10 = new H(((H) J.this.f38485d.get(0)).d());
                J.this.f38485d.add(h10);
            }
            if ((b10.H() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                return;
            }
            b10.V(1);
            int iN = b10.N();
            int i10 = 3;
            b10.V(3);
            b10.k(this.f38505a, 2);
            this.f38505a.r(3);
            int i11 = 13;
            J.this.f38502u = this.f38505a.h(13);
            b10.k(this.f38505a, 2);
            int i12 = 4;
            this.f38505a.r(4);
            b10.V(this.f38505a.h(12));
            if (J.this.f38482a == 2 && J.this.f38500s == null) {
                K.b bVar = new K.b(21, null, 0, null, N.f33114f);
                J j10 = J.this;
                j10.f38500s = j10.f38488g.b(21, bVar);
                if (J.this.f38500s != null) {
                    J.this.f38500s.a(h10, J.this.f38495n, new K.d(iN, 21, 8192));
                }
            }
            this.f38506b.clear();
            this.f38507c.clear();
            int iA = b10.a();
            while (iA > 0) {
                b10.k(this.f38505a, 5);
                int iH = this.f38505a.h(8);
                this.f38505a.r(i10);
                int iH2 = this.f38505a.h(i11);
                this.f38505a.r(i12);
                int iH3 = this.f38505a.h(12);
                K.b bVarC = c(b10, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.f38513a;
                }
                iA -= iH3 + 5;
                int i13 = J.this.f38482a == 2 ? iH : iH2;
                if (!J.this.f38491j.get(i13)) {
                    K kB = (J.this.f38482a == 2 && iH == 21) ? J.this.f38500s : J.this.f38488g.b(iH, bVarC);
                    if (J.this.f38482a != 2 || iH2 < this.f38507c.get(i13, 8192)) {
                        this.f38507c.put(i13, iH2);
                        this.f38506b.put(i13, kB);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f38507c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f38507c.keyAt(i14);
                int iValueAt = this.f38507c.valueAt(i14);
                J.this.f38491j.put(iKeyAt, true);
                J.this.f38492k.put(iValueAt, true);
                K k10 = (K) this.f38506b.valueAt(i14);
                if (k10 != null) {
                    if (k10 != J.this.f38500s) {
                        k10.a(h10, J.this.f38495n, new K.d(iN, iKeyAt, 8192));
                    }
                    J.this.f38490i.put(iValueAt, k10);
                }
            }
            if (J.this.f38482a == 2) {
                if (J.this.f38497p) {
                    return;
                }
                J.this.f38495n.r();
                J.this.f38496o = 0;
                J.this.f38497p = true;
                return;
            }
            J.this.f38490i.remove(this.f38508d);
            J j11 = J.this;
            j11.f38496o = j11.f38482a == 1 ? 0 : J.this.f38496o - 1;
            if (J.this.f38496o == 0) {
                J.this.f38495n.r();
                J.this.f38497p = true;
            }
        }

        @Override // p322y1.D
        public void a(H h10, r rVar, K.d dVar) {
        }
    }
}
