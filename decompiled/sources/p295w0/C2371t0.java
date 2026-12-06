package p295w0;

import J0.D;
import K6.r;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p152l0.K;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: w0.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2371t0 implements w1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f37360i = new r() { // from class: w0.s0
        @Override // K6.r
        public final Object get() {
            return C2371t0.m();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f37361j = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K.c f37362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K.b f37363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f37364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f37365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w1.a f37366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private K f37367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f37368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f37369h;

    /* JADX INFO: renamed from: w0.t0$a */
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f37370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f37371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f37372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private D.b f37373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f37374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f37375f;

        public a(String str, int i10, D.b bVar) {
            this.f37370a = str;
            this.f37371b = i10;
            this.f37372c = bVar == null ? -1L : bVar.f3732d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f37373d = bVar;
        }

        private int l(K k10, K k11, int i10) {
            if (i10 >= k10.p()) {
                if (i10 < k11.p()) {
                    return i10;
                }
                return -1;
            }
            k10.n(i10, C2371t0.this.f37362a);
            for (int i11 = C2371t0.this.f37362a.f31117n; i11 <= C2371t0.this.f37362a.f31118o; i11++) {
                int iB = k11.b(k10.m(i11));
                if (iB != -1) {
                    return k11.f(iB, C2371t0.this.f37363b).f31083c;
                }
            }
            return -1;
        }

        public boolean i(int i10, D.b bVar) {
            if (bVar == null) {
                return i10 == this.f37371b;
            }
            D.b bVar2 = this.f37373d;
            if (bVar2 == null) {
                return !bVar.b() && bVar.f3732d == this.f37372c;
            }
            return bVar.f3732d == bVar2.f3732d && bVar.f3730b == bVar2.f3730b && bVar.f3731c == bVar2.f3731c;
        }

        public boolean j(InterfaceC2335b.a aVar) {
            D.b bVar = aVar.f37262d;
            if (bVar == null) {
                return this.f37371b != aVar.f37261c;
            }
            long j10 = this.f37372c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f3732d > j10) {
                return true;
            }
            if (this.f37373d == null) {
                return false;
            }
            int iB = aVar.f37260b.b(bVar.f3729a);
            int iB2 = aVar.f37260b.b(this.f37373d.f3729a);
            D.b bVar2 = aVar.f37262d;
            if (bVar2.f3732d < this.f37373d.f3732d || iB < iB2) {
                return false;
            }
            if (iB > iB2) {
                return true;
            }
            if (!bVar2.b()) {
                int i10 = aVar.f37262d.f3733e;
                return i10 == -1 || i10 > this.f37373d.f3730b;
            }
            D.b bVar3 = aVar.f37262d;
            int i11 = bVar3.f3730b;
            int i12 = bVar3.f3731c;
            D.b bVar4 = this.f37373d;
            int i13 = bVar4.f3730b;
            return i11 > i13 || (i11 == i13 && i12 > bVar4.f3731c);
        }

        public void k(int i10, D.b bVar) {
            if (this.f37372c != -1 || i10 != this.f37371b || bVar == null || bVar.f3732d < C2371t0.this.n()) {
                return;
            }
            this.f37372c = bVar.f3732d;
        }

        public boolean m(K k10, K k11) {
            int iL = l(k10, k11, this.f37371b);
            this.f37371b = iL;
            if (iL == -1) {
                return false;
            }
            D.b bVar = this.f37373d;
            return bVar == null || k11.b(bVar.f3729a) != -1;
        }
    }

    public C2371t0() {
        this(f37360i);
    }

    private void l(a aVar) {
        if (aVar.f37372c != -1) {
            this.f37369h = aVar.f37372c;
        }
        this.f37368g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m() {
        byte[] bArr = new byte[12];
        f37361j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long n() {
        a aVar = (a) this.f37364c.get(this.f37368g);
        return (aVar == null || aVar.f37372c == -1) ? this.f37369h + 1 : aVar.f37372c;
    }

    private a o(int i10, D.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f37364c.values()) {
            aVar2.k(i10, bVar);
            if (aVar2.i(i10, bVar)) {
                long j11 = aVar2.f37372c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) N.i(aVar)).f37373d != null && aVar2.f37373d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.f37365d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f37364c.put(str, aVar3);
        return aVar3;
    }

    private void p(InterfaceC2335b.a aVar) {
        if (aVar.f37260b.q()) {
            String str = this.f37368g;
            if (str != null) {
                l((a) AbstractC2240a.e((a) this.f37364c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = (a) this.f37364c.get(this.f37368g);
        a aVarO = o(aVar.f37261c, aVar.f37262d);
        this.f37368g = aVarO.f37370a;
        g(aVar);
        D.b bVar = aVar.f37262d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f37372c == aVar.f37262d.f3732d && aVar2.f37373d != null && aVar2.f37373d.f3730b == aVar.f37262d.f3730b && aVar2.f37373d.f3731c == aVar.f37262d.f3731c) {
            return;
        }
        D.b bVar2 = aVar.f37262d;
        this.f37366e.D(aVar, o(aVar.f37261c, new D.b(bVar2.f3729a, bVar2.f3732d)).f37370a, aVarO.f37370a);
    }

    @Override // p295w0.w1
    public synchronized String a() {
        return this.f37368g;
    }

    @Override // p295w0.w1
    public synchronized void b(InterfaceC2335b.a aVar) {
        try {
            AbstractC2240a.e(this.f37366e);
            K k10 = this.f37367f;
            this.f37367f = aVar.f37260b;
            Iterator it = this.f37364c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (!aVar2.m(k10, this.f37367f) || aVar2.j(aVar)) {
                    it.remove();
                    if (aVar2.f37374e) {
                        if (aVar2.f37370a.equals(this.f37368g)) {
                            l(aVar2);
                        }
                        this.f37366e.h0(aVar, aVar2.f37370a, false);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p295w0.w1
    public synchronized void c(InterfaceC2335b.a aVar) {
        w1.a aVar2;
        try {
            String str = this.f37368g;
            if (str != null) {
                l((a) AbstractC2240a.e((a) this.f37364c.get(str)));
            }
            Iterator it = this.f37364c.values().iterator();
            while (it.hasNext()) {
                a aVar3 = (a) it.next();
                it.remove();
                if (aVar3.f37374e && (aVar2 = this.f37366e) != null) {
                    aVar2.h0(aVar, aVar3.f37370a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p295w0.w1
    public synchronized String d(K k10, D.b bVar) {
        return o(k10.h(bVar.f3729a, this.f37363b).f31083c, bVar).f37370a;
    }

    @Override // p295w0.w1
    public void e(w1.a aVar) {
        this.f37366e = aVar;
    }

    @Override // p295w0.w1
    public synchronized void f(InterfaceC2335b.a aVar, int i10) {
        try {
            AbstractC2240a.e(this.f37366e);
            boolean z10 = i10 == 0;
            Iterator it = this.f37364c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (aVar2.j(aVar)) {
                    it.remove();
                    if (aVar2.f37374e) {
                        boolean zEquals = aVar2.f37370a.equals(this.f37368g);
                        boolean z11 = z10 && zEquals && aVar2.f37375f;
                        if (zEquals) {
                            l(aVar2);
                        }
                        this.f37366e.h0(aVar, aVar2.f37370a, z11);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p295w0.w1
    public synchronized void g(InterfaceC2335b.a aVar) {
        AbstractC2240a.e(this.f37366e);
        if (aVar.f37260b.q()) {
            return;
        }
        D.b bVar = aVar.f37262d;
        if (bVar != null) {
            if (bVar.f3732d < n()) {
                return;
            }
            a aVar2 = (a) this.f37364c.get(this.f37368g);
            if (aVar2 != null && aVar2.f37372c == -1 && aVar2.f37371b != aVar.f37261c) {
                return;
            }
        }
        a aVarO = o(aVar.f37261c, aVar.f37262d);
        if (this.f37368g == null) {
            this.f37368g = aVarO.f37370a;
        }
        D.b bVar2 = aVar.f37262d;
        if (bVar2 != null && bVar2.b()) {
            D.b bVar3 = aVar.f37262d;
            D.b bVar4 = new D.b(bVar3.f3729a, bVar3.f3732d, bVar3.f3730b);
            a aVarO2 = o(aVar.f37261c, bVar4);
            if (!aVarO2.f37374e) {
                aVarO2.f37374e = true;
                aVar.f37260b.h(aVar.f37262d.f3729a, this.f37363b);
                this.f37366e.Z(new InterfaceC2335b.a(aVar.f37259a, aVar.f37260b, aVar.f37261c, bVar4, Math.max(0L, N.A1(this.f37363b.f(aVar.f37262d.f3730b)) + this.f37363b.n()), aVar.f37264f, aVar.f37265g, aVar.f37266h, aVar.f37267i, aVar.f37268j), aVarO2.f37370a);
            }
        }
        if (!aVarO.f37374e) {
            aVarO.f37374e = true;
            this.f37366e.Z(aVar, aVarO.f37370a);
        }
        if (aVarO.f37370a.equals(this.f37368g) && !aVarO.f37375f) {
            aVarO.f37375f = true;
            this.f37366e.k(aVar, aVarO.f37370a);
        }
    }

    public C2371t0(r rVar) {
        this.f37365d = rVar;
        this.f37362a = new K.c();
        this.f37363b = new K.b();
        this.f37364c = new HashMap();
        this.f37367f = K.f31072a;
        this.f37369h = -1L;
    }
}
