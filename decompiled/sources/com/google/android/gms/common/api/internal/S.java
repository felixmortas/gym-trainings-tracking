package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.C0849b;
import S5.AbstractC0891c;
import S5.C0894f;
import S5.C0902n;
import S5.C0906s;
import android.os.SystemClock;
import com.facebook.react.uimanager.ReactStage;
import com.google.android.gms.common.api.Status;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2258d;

/* JADX INFO: loaded from: classes2.dex */
final class S implements InterfaceC2258d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1515c f20945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0849b f20947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f20948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20949e;

    S(C1515c c1515c, int i10, C0849b c0849b, long j10, long j11, String str, String str2) {
        this.f20945a = c1515c;
        this.f20946b = i10;
        this.f20947c = c0849b;
        this.f20948d = j10;
        this.f20949e = j11;
    }

    static S b(C1515c c1515c, int i10, C0849b c0849b) {
        boolean zV;
        if (!c1515c.e()) {
            return null;
        }
        C0906s c0906sA = S5.r.b().a();
        if (c0906sA == null) {
            zV = true;
        } else {
            if (!c0906sA.o()) {
                return null;
            }
            zV = c0906sA.v();
            M mT = c1515c.t(c0849b);
            if (mT != null) {
                if (!(mT.v() instanceof AbstractC0891c)) {
                    return null;
                }
                AbstractC0891c abstractC0891c = (AbstractC0891c) mT.v();
                if (abstractC0891c.L() && !abstractC0891c.d()) {
                    C0894f c0894fC = c(mT, abstractC0891c, i10);
                    if (c0894fC == null) {
                        return null;
                    }
                    mT.G();
                    zV = c0894fC.w();
                }
            }
        }
        return new S(c1515c, i10, c0849b, zV ? System.currentTimeMillis() : 0L, zV ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C0894f c(M m10, AbstractC0891c abstractC0891c, int i10) {
        int[] iArrJ;
        int[] iArrO;
        C0894f c0894fJ = abstractC0891c.J();
        if (c0894fJ == null || !c0894fJ.v() || ((iArrJ = c0894fJ.j()) != null ? !X5.b.a(iArrJ, i10) : !((iArrO = c0894fJ.o()) == null || !X5.b.a(iArrO, i10))) || m10.t() >= c0894fJ.d()) {
            return null;
        }
        return c0894fJ;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
      0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p197o6.InterfaceC2258d
    public final void a(AbstractC2263i abstractC2263i) {
        M mT;
        int iW;
        int i10;
        int i11;
        int iD;
        long j10;
        long j11;
        if (this.f20945a.e()) {
            C0906s c0906sA = S5.r.b().a();
            if ((c0906sA == null || c0906sA.o()) && (mT = this.f20945a.t(this.f20947c)) != null && (mT.v() instanceof AbstractC0891c)) {
                AbstractC0891c abstractC0891c = (AbstractC0891c) mT.v();
                int i12 = 0;
                boolean zV = this.f20948d > 0;
                int iB = abstractC0891c.B();
                int iJ = 100;
                if (c0906sA != null) {
                    zV &= c0906sA.v();
                    int iD2 = c0906sA.d();
                    int iJ2 = c0906sA.j();
                    iW = c0906sA.w();
                    if (abstractC0891c.L() && !abstractC0891c.d()) {
                        C0894f c0894fC = c(mT, abstractC0891c, this.f20946b);
                        if (c0894fC == null) {
                            return;
                        }
                        boolean z10 = c0894fC.w() && this.f20948d > 0;
                        iJ2 = c0894fC.d();
                        zV = z10;
                    }
                    i11 = iD2;
                    i10 = iJ2;
                } else {
                    iW = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                C1515c c1515c = this.f20945a;
                int iElapsedRealtime = -1;
                if (abstractC2263i.o()) {
                    iD = 0;
                } else if (abstractC2263i.m()) {
                    i12 = iJ;
                    iD = -1;
                } else {
                    Exception excJ = abstractC2263i.j();
                    if (excJ instanceof Q5.b) {
                        Status statusA = ((Q5.b) excJ).a();
                        iJ = statusA.j();
                        C0838b c0838bD = statusA.d();
                        if (c0838bD == null) {
                            i12 = iJ;
                            iD = -1;
                        } else {
                            iD = c0838bD.d();
                            i12 = iJ;
                        }
                    } else {
                        i12 = ReactStage.ON_ATTACH_TO_INSTANCE;
                        iD = -1;
                    }
                }
                if (zV) {
                    long j12 = this.f20948d;
                    long j13 = this.f20949e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
                    j11 = jCurrentTimeMillis;
                    j10 = j12;
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                c1515c.C(new C0902n(this.f20946b, i12, iD, j10, j11, null, null, iB, iElapsedRealtime), iW, i11, i10);
            }
        }
    }
}
