package p307x;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Arrays;
import p294w.d;
import p320y.b;
import p320y.e;

/* JADX INFO: loaded from: classes.dex */
public class f extends m {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    int f37645C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    int f37646D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    int f37647E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    int f37648F0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    b f37663x0 = new b(this);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public e f37664y0 = new e(this);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    protected b.InterfaceC0663b f37665z0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private boolean f37643A0 = false;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    protected d f37644B0 = new d();

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    int f37649G0 = 0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    int f37650H0 = 0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    c[] f37651I0 = new c[4];

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    c[] f37652J0 = new c[4];

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f37653K0 = false;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f37654L0 = false;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f37655M0 = false;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f37656N0 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f37657O0 = 0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f37658P0 = 263;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f37659Q0 = false;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f37660R0 = false;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f37661S0 = false;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    int f37662T0 = 0;

    private void P0(e eVar) {
        int i10 = this.f37649G0 + 1;
        c[] cVarArr = this.f37652J0;
        if (i10 >= cVarArr.length) {
            this.f37652J0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f37652J0[this.f37649G0] = new c(eVar, 0, a1());
        this.f37649G0++;
    }

    private void Q0(e eVar) {
        int i10 = this.f37650H0 + 1;
        c[] cVarArr = this.f37651I0;
        if (i10 >= cVarArr.length) {
            this.f37651I0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f37651I0[this.f37650H0] = new c(eVar, 1, a1());
        this.f37650H0++;
    }

    private void e1() {
        this.f37649G0 = 0;
        this.f37650H0 = 0;
    }

    @Override // p307x.e
    public void I0(boolean z10, boolean z11) {
        super.I0(z10, z11);
        int size = this.f37732w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.f37732w0.get(i10)).I0(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01cb A[PHI: r0 r12
      0x01cb: PHI (r0v26 boolean) = (r0v25 boolean), (r0v28 boolean), (r0v28 boolean), (r0v28 boolean) binds: [B:69:0x0190, B:77:0x01b3, B:78:0x01b5, B:80:0x01bb] A[DONT_GENERATE, DONT_INLINE]
      0x01cb: PHI (r12v5 boolean) = (r12v4 boolean), (r12v7 boolean), (r12v7 boolean), (r12v7 boolean) binds: [B:69:0x0190, B:77:0x01b3, B:78:0x01b5, B:80:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [int] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // p307x.m
    public void K0() {
        boolean z10;
        boolean z11 = false;
        this.f37581S = 0;
        this.f37582T = 0;
        int iMax = Math.max(0, P());
        int iMax2 = Math.max(0, v());
        this.f37660R0 = false;
        this.f37661S0 = false;
        boolean z12 = d1(64) || d1(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        d dVar = this.f37644B0;
        dVar.f37138g = false;
        dVar.f37139h = false;
        if (this.f37658P0 != 0 && z12) {
            dVar.f37139h = true;
        }
        e.b[] bVarArr = this.f37575M;
        e.b bVar = bVarArr[1];
        e.b bVar2 = bVarArr[0];
        ArrayList arrayList = this.f37732w0;
        e.b bVarY = y();
        e.b bVar3 = e.b.WRAP_CONTENT;
        boolean z13 = bVarY == bVar3 || M() == bVar3;
        e1();
        int size = this.f37732w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) this.f37732w0.get(i10);
            if (eVar instanceof m) {
                ((m) eVar).K0();
            }
        }
        int i11 = 0;
        boolean z14 = false;
        boolean zO0 = true;
        while (zO0) {
            int i12 = i11 + 1;
            try {
                this.f37644B0.D();
                e1();
                l(this.f37644B0);
                for (?? r10 = z11; r10 < size; r10++) {
                    ((e) this.f37732w0.get(r10)).l(this.f37644B0);
                }
                zO0 = O0(this.f37644B0);
                if (zO0) {
                    this.f37644B0.z();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                System.out.println("EXCEPTION : " + e10);
            }
            if (zO0) {
                i1(this.f37644B0, k.f37718a);
            } else {
                J0(this.f37644B0);
                for (?? r11 = z11; r11 < size; r11++) {
                    ((e) this.f37732w0.get(r11)).J0(this.f37644B0);
                }
            }
            if (z13 && i12 < 8 && k.f37718a[2]) {
                boolean z15 = z11;
                boolean z16 = z15;
                ?? Max = z16;
                ?? r12 = z15;
                ?? Max2 = z16;
                while (r12 < size) {
                    e eVar2 = (e) this.f37732w0.get(r12);
                    r12++;
                    Max2 = Math.max((int) Max2, eVar2.f37581S + eVar2.P());
                    Max = Math.max((int) Max, eVar2.f37582T + eVar2.v());
                }
                int iMax3 = Math.max(this.f37588Z, (int) Max2);
                int iMax4 = Math.max(this.f37590a0, (int) Max);
                e.b bVar4 = e.b.WRAP_CONTENT;
                if (bVar2 != bVar4 || P() >= iMax3) {
                    z10 = z11;
                    z14 = z14;
                } else {
                    E0(iMax3);
                    this.f37575M[z11] = bVar4;
                    z10 = true;
                    z14 = true;
                }
                if (bVar == bVar4 && v() < iMax4) {
                    h0(iMax4);
                    this.f37575M[1] = bVar4;
                    z10 = true;
                    z14 = true;
                }
            } else {
                z10 = z11;
            }
            int iMax5 = Math.max(this.f37588Z, P());
            boolean z17 = z14;
            if (iMax5 > P()) {
                E0(iMax5);
                this.f37575M[z11] = e.b.FIXED;
                z10 = true;
                z17 = true;
            }
            int iMax6 = Math.max(this.f37590a0, v());
            boolean z18 = z17;
            if (iMax6 > v()) {
                h0(iMax6);
                this.f37575M[1] = e.b.FIXED;
                z10 = true;
                z18 = true;
            }
            if (z18) {
                zO0 = z10;
            } else {
                e.b bVar5 = this.f37575M[z11];
                e.b bVar6 = e.b.WRAP_CONTENT;
                z18 = z18;
                z18 = z18;
                if (bVar5 == bVar6 && iMax > 0) {
                    z18 = z18;
                    if (P() > iMax) {
                        this.f37660R0 = true;
                        this.f37575M[z11] = e.b.FIXED;
                        E0(iMax);
                        z10 = true;
                        z18 = true;
                    }
                }
                if (this.f37575M[1] != bVar6 || iMax2 <= 0 || v() <= iMax2) {
                    zO0 = z10;
                } else {
                    this.f37661S0 = true;
                    this.f37575M[1] = e.b.FIXED;
                    h0(iMax2);
                    zO0 = true;
                    z18 = true;
                }
            }
            i11 = i12;
            z11 = z11;
            z14 = z18;
        }
        boolean z19 = z11;
        this.f37732w0 = arrayList;
        if (z14) {
            e.b[] bVarArr2 = this.f37575M;
            bVarArr2[z19 ? 1 : 0] = bVar2;
            bVarArr2[1] = bVar;
        }
        a0(this.f37644B0.v());
    }

    void N0(e eVar, int i10) {
        if (i10 == 0) {
            P0(eVar);
        } else if (i10 == 1) {
            Q0(eVar);
        }
    }

    public boolean O0(d dVar) {
        f(dVar);
        int size = this.f37732w0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) this.f37732w0.get(i10);
            eVar.o0(0, false);
            eVar.o0(1, false);
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar2 = (e) this.f37732w0.get(i11);
                if (eVar2 instanceof a) {
                    ((a) eVar2).N0();
                }
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            e eVar3 = (e) this.f37732w0.get(i12);
            if (eVar3.e()) {
                eVar3.f(dVar);
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            e eVar4 = (e) this.f37732w0.get(i13);
            if (eVar4 instanceof f) {
                e.b[] bVarArr = eVar4.f37575M;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                e.b bVar3 = e.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    eVar4.l0(e.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(e.b.FIXED);
                }
                eVar4.f(dVar);
                if (bVar == bVar3) {
                    eVar4.l0(bVar);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(bVar2);
                }
            } else {
                k.a(this, dVar, eVar4);
                if (!eVar4.e()) {
                    eVar4.f(dVar);
                }
            }
        }
        if (this.f37649G0 > 0) {
            b.a(this, dVar, 0);
        }
        if (this.f37650H0 > 0) {
            b.a(this, dVar, 1);
        }
        return true;
    }

    public boolean R0(boolean z10) {
        return this.f37664y0.f(z10);
    }

    public boolean S0(boolean z10) {
        return this.f37664y0.g(z10);
    }

    public boolean T0(boolean z10, int i10) {
        return this.f37664y0.h(z10, i10);
    }

    public b.InterfaceC0663b U0() {
        return this.f37665z0;
    }

    public int V0() {
        return this.f37658P0;
    }

    public boolean W0() {
        return false;
    }

    public void X0() {
        this.f37664y0.j();
    }

    @Override // p307x.m, p307x.e
    public void Y() {
        this.f37644B0.D();
        this.f37645C0 = 0;
        this.f37647E0 = 0;
        this.f37646D0 = 0;
        this.f37648F0 = 0;
        this.f37659Q0 = false;
        super.Y();
    }

    public void Y0() {
        this.f37664y0.k();
    }

    public boolean Z0() {
        return this.f37661S0;
    }

    public boolean a1() {
        return this.f37643A0;
    }

    public boolean b1() {
        return this.f37660R0;
    }

    public long c1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f37645C0 = i17;
        this.f37646D0 = i18;
        return this.f37663x0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean d1(int i10) {
        return (this.f37658P0 & i10) == i10;
    }

    public void f1(b.InterfaceC0663b interfaceC0663b) {
        this.f37665z0 = interfaceC0663b;
        this.f37664y0.n(interfaceC0663b);
    }

    public void g1(int i10) {
        this.f37658P0 = i10;
        d.f37129r = k.b(i10, 256);
    }

    public void h1(boolean z10) {
        this.f37643A0 = z10;
    }

    public void i1(d dVar, boolean[] zArr) {
        zArr[2] = false;
        J0(dVar);
        int size = this.f37732w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.f37732w0.get(i10)).J0(dVar);
        }
    }

    public void j1() {
        this.f37663x0.e(this);
    }
}
