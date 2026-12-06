package com.facebook.imagepipeline.image;

import android.graphics.ColorSpace;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import p285v3.n;
import p293vb.q;

/* JADX INFO: loaded from: classes.dex */
public class h implements Closeable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f19603n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p337z3.a f19604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f19605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p019b4.c f19606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p075f4.b f19613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorSpace f19614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f19615l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f19616m;

    public h(p337z3.a aVar) {
        this.f19606c = p019b4.c.f16862d;
        this.f19607d = -1;
        this.f19608e = 0;
        this.f19609f = -1;
        this.f19610g = -1;
        this.f19611h = 1;
        this.f19612i = -1;
        p285v3.k.b(Boolean.valueOf(p337z3.a.b0(aVar)));
        this.f19604a = aVar.clone();
        this.f19605b = null;
    }

    public static boolean B0(h hVar) {
        return hVar != null && hVar.q0();
    }

    private void O0() {
        if (this.f19609f < 0 || this.f19610g < 0) {
            N0();
        }
    }

    private p260t4.e R0() throws Throwable {
        InputStream inputStreamV;
        try {
            inputStreamV = V();
            try {
                p260t4.e eVarE = p260t4.c.e(inputStreamV);
                this.f19614k = eVarE.a();
                q qVarB = eVarE.b();
                if (qVarB != null) {
                    this.f19609f = ((Integer) qVarB.a()).intValue();
                    this.f19610g = ((Integer) qVarB.b()).intValue();
                }
                if (inputStreamV != null) {
                    try {
                        inputStreamV.close();
                    } catch (IOException unused) {
                    }
                }
                return eVarE;
            } catch (Throwable th) {
                th = th;
                if (inputStreamV != null) {
                    try {
                        inputStreamV.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamV = null;
        }
    }

    private q W0() {
        InputStream inputStreamV = V();
        if (inputStreamV == null) {
            return null;
        }
        q qVarF = p260t4.i.f(inputStreamV);
        if (qVarF != null) {
            this.f19609f = ((Integer) qVarF.a()).intValue();
            this.f19610g = ((Integer) qVarF.b()).intValue();
        }
        return qVarF;
    }

    public static h b(h hVar) {
        if (hVar != null) {
            return hVar.a();
        }
        return null;
    }

    public static void d(h hVar) {
        if (hVar != null) {
            hVar.close();
        }
    }

    private void f0() {
        p019b4.c cVarD = p019b4.e.d(V());
        this.f19606c = cVarD;
        q qVarW0 = p019b4.b.b(cVarD) ? W0() : R0().b();
        if (cVarD == p019b4.b.f16848b && this.f19607d == -1) {
            if (qVarW0 != null) {
                int iB = p260t4.f.b(V());
                this.f19608e = iB;
                this.f19607d = p260t4.f.a(iB);
                return;
            }
            return;
        }
        if (cVarD == p019b4.b.f16858l && this.f19607d == -1) {
            int iA = p260t4.d.a(V());
            this.f19608e = iA;
            this.f19607d = p260t4.f.a(iA);
        } else if (this.f19607d == -1) {
            this.f19607d = 0;
        }
    }

    public static boolean j0(h hVar) {
        return hVar.f19607d >= 0 && hVar.f19609f >= 0 && hVar.f19610g >= 0;
    }

    public int H0() {
        O0();
        return this.f19607d;
    }

    public p019b4.c M() {
        O0();
        return this.f19606c;
    }

    public void N0() {
        if (!f19603n) {
            f0();
        } else {
            if (this.f19616m) {
                return;
            }
            f0();
            this.f19616m = true;
        }
    }

    public InputStream V() {
        n nVar = this.f19605b;
        if (nVar != null) {
            return (InputStream) nVar.get();
        }
        p337z3.a aVarK = p337z3.a.k(this.f19604a);
        if (aVarK == null) {
            return null;
        }
        try {
            return new p324y3.j((p324y3.h) aVarK.v());
        } finally {
            p337z3.a.o(aVarK);
        }
    }

    public InputStream X() {
        return (InputStream) p285v3.k.g(V());
    }

    public int Y() {
        return this.f19611h;
    }

    public h a() {
        h hVar;
        n nVar = this.f19605b;
        if (nVar != null) {
            hVar = new h(nVar, this.f19612i);
        } else {
            p337z3.a aVarK = p337z3.a.k(this.f19604a);
            if (aVarK == null) {
                hVar = null;
            } else {
                try {
                    hVar = new h(aVarK);
                } catch (Throwable th) {
                    p337z3.a.o(aVarK);
                    throw th;
                }
            }
            p337z3.a.o(aVarK);
        }
        if (hVar != null) {
            hVar.i(this);
        }
        return hVar;
    }

    public int a0() {
        p337z3.a aVar = this.f19604a;
        return (aVar == null || aVar.v() == null) ? this.f19612i : ((p324y3.h) this.f19604a.v()).size();
    }

    public String b0() {
        return this.f19615l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p337z3.a.o(this.f19604a);
    }

    protected boolean d0() {
        return this.f19616m;
    }

    public void g1(p075f4.b bVar) {
        this.f19613j = bVar;
    }

    public int getHeight() {
        O0();
        return this.f19610g;
    }

    public int getWidth() {
        O0();
        return this.f19609f;
    }

    public void i(h hVar) {
        this.f19606c = hVar.M();
        this.f19609f = hVar.getWidth();
        this.f19610g = hVar.getHeight();
        this.f19607d = hVar.H0();
        this.f19608e = hVar.p0();
        this.f19611h = hVar.Y();
        this.f19612i = hVar.a0();
        this.f19613j = hVar.k();
        this.f19614k = hVar.o();
        this.f19616m = hVar.d0();
    }

    public boolean i0(int i10) {
        p019b4.c cVar = this.f19606c;
        if ((cVar != p019b4.b.f16848b && cVar != p019b4.b.f16859m) || this.f19605b != null) {
            return true;
        }
        p285v3.k.g(this.f19604a);
        p324y3.h hVar = (p324y3.h) this.f19604a.v();
        return i10 >= 2 && hVar.l(i10 + (-2)) == -1 && hVar.l(i10 - 1) == -39;
    }

    public void i1(int i10) {
        this.f19608e = i10;
    }

    public p337z3.a j() {
        return p337z3.a.k(this.f19604a);
    }

    public p075f4.b k() {
        return this.f19613j;
    }

    public ColorSpace o() {
        O0();
        return this.f19614k;
    }

    public void o1(int i10) {
        this.f19610g = i10;
    }

    public int p0() {
        O0();
        return this.f19608e;
    }

    public void p1(p019b4.c cVar) {
        this.f19606c = cVar;
    }

    public synchronized boolean q0() {
        return p337z3.a.b0(this.f19604a) || this.f19605b != null;
    }

    public void q1(int i10) {
        this.f19607d = i10;
    }

    public void r1(int i10) {
        this.f19611h = i10;
    }

    public void s1(String str) {
        this.f19615l = str;
    }

    public void t1(int i10) {
        this.f19609f = i10;
    }

    public String v(int i10) {
        p337z3.a aVarJ = j();
        if (aVarJ == null) {
            return "";
        }
        int iMin = Math.min(a0(), i10);
        byte[] bArr = new byte[iMin];
        try {
            p324y3.h hVar = (p324y3.h) aVarJ.v();
            if (hVar == null) {
                aVarJ.close();
                return "";
            }
            hVar.c(0, bArr, 0, iMin);
            aVarJ.close();
            StringBuilder sb2 = new StringBuilder(iMin * 2);
            for (int i11 = 0; i11 < iMin; i11++) {
                sb2.append(String.format("%02X", Byte.valueOf(bArr[i11])));
            }
            return sb2.toString();
        } catch (Throwable th) {
            aVarJ.close();
            throw th;
        }
    }

    public h(n nVar) {
        this.f19606c = p019b4.c.f16862d;
        this.f19607d = -1;
        this.f19608e = 0;
        this.f19609f = -1;
        this.f19610g = -1;
        this.f19611h = 1;
        this.f19612i = -1;
        p285v3.k.g(nVar);
        this.f19604a = null;
        this.f19605b = nVar;
    }

    public h(n nVar, int i10) {
        this(nVar);
        this.f19612i = i10;
    }
}
