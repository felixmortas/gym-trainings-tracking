package androidx.media3.exoplayer;

import android.util.Pair;
import com.google.common.collect.AbstractC1768x;
import java.util.ArrayList;
import java.util.List;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2252m;
import p295w0.InterfaceC2333a;

/* JADX INFO: loaded from: classes.dex */
final class a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2333a f14457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2252m f14458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X.a f14459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f14460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private X f14463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private X f14464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private X f14465k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14466l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f14467m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f14468n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ExoPlayer.c f14469o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0.K.b f14455a = new l0.K.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.K.c f14456b = new l0.K.c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f14470p = new ArrayList();

    public a0(InterfaceC2333a interfaceC2333a, InterfaceC2252m interfaceC2252m, X.a aVar, ExoPlayer.c cVar) {
        this.f14457c = interfaceC2333a;
        this.f14458d = interfaceC2252m;
        this.f14459e = aVar;
        this.f14469o = cVar;
    }

    private boolean A(p152l0.K k10, J0.D.b bVar) {
        if (y(bVar)) {
            return k10.n(k10.h(bVar.f3729a, this.f14455a).f31083c, this.f14456b).f31118o == k10.b(bVar.f3729a);
        }
        return false;
    }

    private static boolean C(l0.K.b bVar) {
        int iC = bVar.c();
        if (iC != 0 && ((iC != 1 || !bVar.r(0)) && bVar.s(bVar.p()))) {
            long jI = 0;
            if (bVar.e(0L) == -1) {
                if (bVar.f31084d == 0) {
                    return true;
                }
                int i10 = iC - (bVar.r(iC + (-1)) ? 2 : 1);
                for (int i11 = 0; i11 <= i10; i11++) {
                    jI += bVar.i(i11);
                }
                if (bVar.f31084d <= jI) {
                    return true;
                }
            }
        }
        return false;
    }

    private void D() {
        final AbstractC1768x.a aVarN = AbstractC1768x.n();
        for (X xK = this.f14463i; xK != null; xK = xK.k()) {
            aVarN.a(xK.f14427f.f14437a);
        }
        X x10 = this.f14464j;
        final J0.D.b bVar = x10 == null ? null : x10.f14427f.f14437a;
        this.f14458d.i(new Runnable() { // from class: androidx.media3.exoplayer.Z
            @Override // java.lang.Runnable
            public final void run() {
                this.f14446a.f14457c.L(aVarN.k(), bVar);
            }
        });
    }

    private void F(List list) {
        for (int i10 = 0; i10 < this.f14470p.size(); i10++) {
            ((X) this.f14470p.get(i10)).v();
        }
        this.f14470p = list;
    }

    private X I(Y y10) {
        for (int i10 = 0; i10 < this.f14470p.size(); i10++) {
            if (((X) this.f14470p.get(i10)).d(y10)) {
                return (X) this.f14470p.remove(i10);
            }
        }
        return null;
    }

    private static J0.D.b J(p152l0.K k10, Object obj, long j10, long j11, l0.K.c cVar, l0.K.b bVar) {
        k10.h(obj, bVar);
        k10.n(bVar.f31083c, cVar);
        for (int iB = k10.b(obj); C(bVar) && iB <= cVar.f31118o; iB++) {
            k10.g(iB, bVar, true);
            obj = AbstractC2240a.e(bVar.f31082b);
        }
        k10.h(obj, bVar);
        int iE = bVar.e(j10);
        return iE == -1 ? new J0.D.b(obj, j11, bVar.d(j10)) : new J0.D.b(obj, iE, bVar.l(iE), j11);
    }

    private long L(p152l0.K k10, Object obj) {
        int iB;
        int i10 = k10.h(obj, this.f14455a).f31083c;
        Object obj2 = this.f14467m;
        if (obj2 != null && (iB = k10.b(obj2)) != -1 && k10.f(iB, this.f14455a).f31083c == i10) {
            return this.f14468n;
        }
        for (X xK = this.f14463i; xK != null; xK = xK.k()) {
            if (xK.f14423b.equals(obj)) {
                return xK.f14427f.f14437a.f3732d;
            }
        }
        for (X xK2 = this.f14463i; xK2 != null; xK2 = xK2.k()) {
            int iB2 = k10.b(xK2.f14423b);
            if (iB2 != -1 && k10.f(iB2, this.f14455a).f31083c == i10) {
                return xK2.f14427f.f14437a.f3732d;
            }
        }
        long jM = M(obj);
        if (jM != -1) {
            return jM;
        }
        long j10 = this.f14460f;
        this.f14460f = 1 + j10;
        if (this.f14463i == null) {
            this.f14467m = obj;
            this.f14468n = j10;
        }
        return j10;
    }

    private long M(Object obj) {
        for (int i10 = 0; i10 < this.f14470p.size(); i10++) {
            X x10 = (X) this.f14470p.get(i10);
            if (x10.f14423b.equals(obj)) {
                return x10.f14427f.f14437a.f3732d;
            }
        }
        return -1L;
    }

    private boolean O(p152l0.K k10) {
        p152l0.K k11;
        X xK = this.f14463i;
        if (xK == null) {
            return true;
        }
        int iB = k10.b(xK.f14423b);
        while (true) {
            k11 = k10;
            iB = k11.d(iB, this.f14455a, this.f14456b, this.f14461g, this.f14462h);
            while (((X) AbstractC2240a.e(xK)).k() != null && !xK.f14427f.f14443g) {
                xK = xK.k();
            }
            X xK2 = xK.k();
            if (iB == -1 || xK2 == null || k11.b(xK2.f14423b) != iB) {
                break;
            }
            xK = xK2;
            k10 = k11;
        }
        boolean zH = H(xK);
        xK.f14427f = v(k11, xK.f14427f);
        return !zH;
    }

    static boolean d(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean e(Y y10, Y y11) {
        return y10.f14438b == y11.f14438b && y10.f14437a.equals(y11.f14437a);
    }

    private Pair h(p152l0.K k10, Object obj, long j10) {
        int iE = k10.e(k10.h(obj, this.f14455a).f31083c, this.f14461g, this.f14462h);
        if (iE != -1) {
            return k10.k(this.f14456b, this.f14455a, iE, -9223372036854775807L, j10);
        }
        return null;
    }

    private Y i(q0 q0Var) {
        return n(q0Var.f14979a, q0Var.f14980b, q0Var.f14981c, q0Var.f14997s);
    }

    private Y j(p152l0.K k10, X x10, long j10) {
        Object obj;
        long j11;
        Y y10 = x10.f14427f;
        int iD = k10.d(k10.b(y10.f14437a.f3729a), this.f14455a, this.f14456b, this.f14461g, this.f14462h);
        if (iD == -1) {
            return null;
        }
        int i10 = k10.g(iD, this.f14455a, true).f31083c;
        Object objE = AbstractC2240a.e(this.f14455a.f31082b);
        long j12 = y10.f14437a.f3732d;
        long j13 = 0;
        if (k10.n(i10, this.f14456b).f31117n == iD) {
            Pair pairK = k10.k(this.f14456b, this.f14455a, i10, -9223372036854775807L, Math.max(0L, j10));
            if (pairK == null) {
                return null;
            }
            Object obj2 = pairK.first;
            long jLongValue = ((Long) pairK.second).longValue();
            X xK = x10.k();
            if (xK == null || !xK.f14423b.equals(obj2)) {
                long jM = M(obj2);
                if (jM == -1) {
                    jM = this.f14460f;
                    this.f14460f = 1 + jM;
                }
                j12 = jM;
            } else {
                j12 = xK.f14427f.f14437a.f3732d;
            }
            obj = obj2;
            j11 = jLongValue;
            j13 = -9223372036854775807L;
        } else {
            obj = objE;
            j11 = 0;
        }
        J0.D.b bVarJ = J(k10, obj, j11, j12, this.f14456b, this.f14455a);
        if (j13 != -9223372036854775807L && y10.f14439c != -9223372036854775807L) {
            boolean zW = w(y10.f14437a.f3729a, k10);
            if (bVarJ.b() && zW) {
                j13 = y10.f14439c;
            } else if (zW) {
                j11 = y10.f14439c;
            }
        }
        return n(k10, bVarJ, j13, j11);
    }

    private Y k(p152l0.K k10, X x10, long j10) {
        Y y10 = x10.f14427f;
        long jM = (x10.m() + y10.f14441e) - j10;
        return y10.f14443g ? j(k10, x10, jM) : l(k10, x10, jM);
    }

    private Y l(p152l0.K k10, X x10, long j10) {
        Y y10 = x10.f14427f;
        J0.D.b bVar = y10.f14437a;
        k10.h(bVar.f3729a, this.f14455a);
        if (!bVar.b()) {
            int i10 = bVar.f3733e;
            if (i10 != -1 && this.f14455a.r(i10)) {
                return j(k10, x10, j10);
            }
            int iL = this.f14455a.l(bVar.f3733e);
            boolean z10 = this.f14455a.s(bVar.f3733e) && this.f14455a.h(bVar.f3733e, iL) == 3;
            if (iL == this.f14455a.a(bVar.f3733e) || z10) {
                return p(k10, bVar.f3729a, r(k10, bVar.f3729a, bVar.f3733e), y10.f14441e, bVar.f3732d);
            }
            return o(k10, bVar.f3729a, bVar.f3733e, iL, y10.f14441e, bVar.f3732d);
        }
        int i11 = bVar.f3730b;
        int iA = this.f14455a.a(i11);
        if (iA == -1) {
            return null;
        }
        int iM = this.f14455a.m(i11, bVar.f3731c);
        if (iM < iA) {
            return o(k10, bVar.f3729a, i11, iM, y10.f14439c, bVar.f3732d);
        }
        long jLongValue = y10.f14439c;
        if (jLongValue == -9223372036854775807L) {
            l0.K.c cVar = this.f14456b;
            l0.K.b bVar2 = this.f14455a;
            Pair pairK = k10.k(cVar, bVar2, bVar2.f31083c, -9223372036854775807L, Math.max(0L, j10));
            if (pairK == null) {
                return null;
            }
            jLongValue = ((Long) pairK.second).longValue();
        }
        return p(k10, bVar.f3729a, Math.max(r(k10, bVar.f3729a, bVar.f3730b), jLongValue), y10.f14439c, bVar.f3732d);
    }

    private Y n(p152l0.K k10, J0.D.b bVar, long j10, long j11) {
        k10.h(bVar.f3729a, this.f14455a);
        return bVar.b() ? o(k10, bVar.f3729a, bVar.f3730b, bVar.f3731c, j10, bVar.f3732d) : p(k10, bVar.f3729a, j11, j10, bVar.f3732d);
    }

    private Y o(p152l0.K k10, Object obj, int i10, int i11, long j10, long j11) {
        J0.D.b bVar = new J0.D.b(obj, i10, i11, j11);
        long jB = k10.h(bVar.f3729a, this.f14455a).b(bVar.f3730b, bVar.f3731c);
        long jG = i11 == this.f14455a.l(i10) ? this.f14455a.g() : 0L;
        boolean zS = this.f14455a.s(bVar.f3730b);
        if (jB != -9223372036854775807L && jG >= jB) {
            jG = Math.max(0L, jB - 1);
        }
        return new Y(bVar, jG, j10, -9223372036854775807L, jB, zS, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    private Y p(p152l0.K k10, Object obj, long j10, long j11, long j12) {
        boolean z10;
        long j13;
        long jF;
        long j14;
        long jMax = j10;
        k10.h(obj, this.f14455a);
        int iD = this.f14455a.d(jMax);
        boolean z11 = iD != -1 && this.f14455a.r(iD);
        if (iD == -1) {
            if (this.f14455a.c() > 0) {
                l0.K.b bVar = this.f14455a;
                if (bVar.s(bVar.p())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else if (this.f14455a.s(iD)) {
            long jF2 = this.f14455a.f(iD);
            l0.K.b bVar2 = this.f14455a;
            if (jF2 == bVar2.f31084d && bVar2.q(iD)) {
                z10 = true;
                iD = -1;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        J0.D.b bVar3 = new J0.D.b(obj, j12, iD);
        boolean zY = y(bVar3);
        boolean zA = A(k10, bVar3);
        boolean z12 = z(k10, bVar3, zY);
        boolean z13 = (iD == -1 || !this.f14455a.s(iD) || z11) ? false : true;
        if (iD == -1 || z11) {
            if (z10) {
                jF = this.f14455a.f31084d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.f14455a.f31084d;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L && jMax >= j14) {
                jMax = Math.max(0L, j14 - ((long) ((z12 && z10) ? 0 : 1)));
            }
            return new Y(bVar3, jMax, j11, j13, j14, z13, zY, zA, z12);
        }
        jF = this.f14455a.f(iD);
        j13 = jF;
        if (j13 != -9223372036854775807L) {
            j14 = this.f14455a.f31084d;
        } else {
            j14 = this.f14455a.f31084d;
        }
        if (j14 != -9223372036854775807L) {
            jMax = Math.max(0L, j14 - ((long) ((z12 && z10) ? 0 : 1)));
        }
        return new Y(bVar3, jMax, j11, j13, j14, z13, zY, zA, z12);
    }

    private Y q(p152l0.K k10, Object obj, long j10, long j11) {
        J0.D.b bVarJ = J(k10, obj, j10, j11, this.f14456b, this.f14455a);
        return bVarJ.b() ? o(k10, bVarJ.f3729a, bVarJ.f3730b, bVarJ.f3731c, j10, bVarJ.f3732d) : p(k10, bVarJ.f3729a, j10, -9223372036854775807L, bVarJ.f3732d);
    }

    private long r(p152l0.K k10, Object obj, int i10) {
        k10.h(obj, this.f14455a);
        long jF = this.f14455a.f(i10);
        return jF == Long.MIN_VALUE ? this.f14455a.f31084d : jF + this.f14455a.i(i10);
    }

    private boolean w(Object obj, p152l0.K k10) {
        int iC = k10.h(obj, this.f14455a).c();
        int iP = this.f14455a.p();
        if (iC <= 0 || !this.f14455a.s(iP)) {
            return false;
        }
        return iC > 1 || this.f14455a.f(iP) != Long.MIN_VALUE;
    }

    private boolean y(J0.D.b bVar) {
        return !bVar.b() && bVar.f3733e == -1;
    }

    private boolean z(p152l0.K k10, J0.D.b bVar, boolean z10) {
        int iB = k10.b(bVar.f3729a);
        return !k10.n(k10.f(iB, this.f14455a).f31083c, this.f14456b).f31112i && k10.r(iB, this.f14455a, this.f14456b, this.f14461g, this.f14462h) && z10;
    }

    public boolean B(J0.C c10) {
        X x10 = this.f14465k;
        return x10 != null && x10.f14422a == c10;
    }

    public void E(long j10) {
        X x10 = this.f14465k;
        if (x10 != null) {
            x10.u(j10);
        }
    }

    public void G() {
        if (this.f14470p.isEmpty()) {
            return;
        }
        F(new ArrayList());
    }

    public boolean H(X x10) {
        AbstractC2240a.i(x10);
        boolean z10 = false;
        if (x10.equals(this.f14465k)) {
            return false;
        }
        this.f14465k = x10;
        while (x10.k() != null) {
            x10 = (X) AbstractC2240a.e(x10.k());
            if (x10 == this.f14464j) {
                this.f14464j = this.f14463i;
                z10 = true;
            }
            x10.v();
            this.f14466l--;
        }
        ((X) AbstractC2240a.e(this.f14465k)).y(null);
        D();
        return z10;
    }

    public J0.D.b K(p152l0.K k10, Object obj, long j10) {
        long jL = L(k10, obj);
        k10.h(obj, this.f14455a);
        k10.n(this.f14455a.f31083c, this.f14456b);
        boolean z10 = false;
        for (int iB = k10.b(obj); iB >= this.f14456b.f31117n; iB--) {
            k10.g(iB, this.f14455a, true);
            boolean z11 = this.f14455a.c() > 0;
            z10 |= z11;
            l0.K.b bVar = this.f14455a;
            if (bVar.e(bVar.f31084d) != -1) {
                obj = AbstractC2240a.e(this.f14455a.f31082b);
            }
            if (z10 && (!z11 || this.f14455a.f31084d != 0)) {
                break;
            }
        }
        return J(k10, obj, j10, jL, this.f14456b, this.f14455a);
    }

    public boolean N() {
        X x10 = this.f14465k;
        if (x10 != null) {
            return !x10.f14427f.f14445i && x10.s() && this.f14465k.f14427f.f14441e != -9223372036854775807L && this.f14466l < 100;
        }
        return true;
    }

    public void P(p152l0.K k10, ExoPlayer.c cVar) {
        this.f14469o = cVar;
        x(k10);
    }

    public boolean Q(p152l0.K k10, long j10, long j11) {
        Y yV;
        X xK = this.f14463i;
        X x10 = null;
        while (xK != null) {
            Y y10 = xK.f14427f;
            if (x10 == null) {
                yV = v(k10, y10);
            } else {
                Y yK = k(k10, x10, j10);
                if (yK == null) {
                    return !H(x10);
                }
                if (!e(y10, yK)) {
                    return !H(x10);
                }
                yV = yK;
            }
            xK.f14427f = yV.a(y10.f14439c);
            if (!d(y10.f14441e, yV.f14441e)) {
                xK.C();
                long j12 = yV.f14441e;
                return (H(xK) || (xK == this.f14464j && !xK.f14427f.f14442f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : xK.B(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : xK.B(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            x10 = xK;
            xK = xK.k();
        }
        return true;
    }

    public boolean R(p152l0.K k10, int i10) {
        this.f14461g = i10;
        return O(k10);
    }

    public boolean S(p152l0.K k10, boolean z10) {
        this.f14462h = z10;
        return O(k10);
    }

    public X b() {
        X x10 = this.f14463i;
        if (x10 == null) {
            return null;
        }
        if (x10 == this.f14464j) {
            this.f14464j = x10.k();
        }
        this.f14463i.v();
        int i10 = this.f14466l - 1;
        this.f14466l = i10;
        if (i10 == 0) {
            this.f14465k = null;
            X x11 = this.f14463i;
            this.f14467m = x11.f14423b;
            this.f14468n = x11.f14427f.f14437a.f3732d;
        }
        this.f14463i = this.f14463i.k();
        D();
        return this.f14463i;
    }

    public X c() {
        this.f14464j = ((X) AbstractC2240a.i(this.f14464j)).k();
        D();
        return (X) AbstractC2240a.i(this.f14464j);
    }

    public void f() {
        if (this.f14466l == 0) {
            return;
        }
        X xK = (X) AbstractC2240a.i(this.f14463i);
        this.f14467m = xK.f14423b;
        this.f14468n = xK.f14427f.f14437a.f3732d;
        while (xK != null) {
            xK.v();
            xK = xK.k();
        }
        this.f14463i = null;
        this.f14465k = null;
        this.f14464j = null;
        this.f14466l = 0;
        D();
    }

    public X g(Y y10) {
        X x10 = this.f14465k;
        long jM = x10 == null ? 1000000000000L : (x10.m() + this.f14465k.f14427f.f14441e) - y10.f14438b;
        X xI = I(y10);
        if (xI == null) {
            xI = this.f14459e.a(y10, jM);
        } else {
            xI.f14427f = y10;
            xI.z(jM);
        }
        X x11 = this.f14465k;
        if (x11 != null) {
            x11.y(xI);
        } else {
            this.f14463i = xI;
            this.f14464j = xI;
        }
        this.f14467m = null;
        this.f14465k = xI;
        this.f14466l++;
        D();
        return xI;
    }

    public X m() {
        return this.f14465k;
    }

    public Y s(long j10, q0 q0Var) {
        X x10 = this.f14465k;
        return x10 == null ? i(q0Var) : k(q0Var.f14979a, x10, j10);
    }

    public X t() {
        return this.f14463i;
    }

    public X u() {
        return this.f14464j;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    public Y v(p152l0.K k10, Y y10) {
        long jK;
        long j10;
        int i10;
        boolean zS;
        int i11;
        J0.D.b bVar = y10.f14437a;
        boolean zY = y(bVar);
        boolean zA = A(k10, bVar);
        boolean z10 = z(k10, bVar, zY);
        k10.h(y10.f14437a.f3729a, this.f14455a);
        long jF = (bVar.b() || (i11 = bVar.f3733e) == -1) ? -9223372036854775807L : this.f14455a.f(i11);
        if (!bVar.b()) {
            if (jF == -9223372036854775807L || jF == Long.MIN_VALUE) {
                jK = this.f14455a.k();
            } else {
                j10 = jF;
            }
            if (bVar.b()) {
                zS = this.f14455a.s(bVar.f3730b);
            } else {
                i10 = bVar.f3733e;
                if (i10 == -1 && this.f14455a.s(i10)) {
                    zS = true;
                } else {
                    zS = false;
                }
            }
            return new Y(bVar, y10.f14438b, y10.f14439c, jF, j10, zS, zY, zA, z10);
        }
        jK = this.f14455a.b(bVar.f3730b, bVar.f3731c);
        j10 = jK;
        if (bVar.b()) {
            zS = this.f14455a.s(bVar.f3730b);
        } else {
            i10 = bVar.f3733e;
            if (i10 == -1) {
                zS = false;
            } else {
                zS = false;
            }
        }
        return new Y(bVar, y10.f14438b, y10.f14439c, jF, j10, zS, zY, zA, z10);
    }

    public void x(p152l0.K k10) {
        X x10;
        if (this.f14469o.f14233a == -9223372036854775807L || (x10 = this.f14465k) == null) {
            G();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair pairH = h(k10, x10.f14427f.f14437a.f3729a, 0L);
        if (pairH != null && !k10.n(k10.h(pairH.first, this.f14455a).f31083c, this.f14456b).f()) {
            long jM = M(pairH.first);
            if (jM == -1) {
                jM = this.f14460f;
                this.f14460f = 1 + jM;
            }
            Y yQ = q(k10, pairH.first, ((Long) pairH.second).longValue(), jM);
            X xI = I(yQ);
            if (xI == null) {
                xI = this.f14459e.a(yQ, (x10.m() + x10.f14427f.f14441e) - yQ.f14438b);
            }
            arrayList.add(xI);
        }
        F(arrayList);
    }
}
