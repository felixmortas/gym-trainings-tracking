package Xb;

import Wb.G;
import java.util.Arrays;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d[] f9550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f9553d;

    public final G d() {
        v vVar;
        synchronized (this) {
            vVar = this.f9553d;
            if (vVar == null) {
                vVar = new v(this.f9551b);
                this.f9553d = vVar;
            }
        }
        return vVar;
    }

    protected final d g() {
        d dVarH;
        v vVar;
        synchronized (this) {
            try {
                d[] dVarArrI = this.f9550a;
                if (dVarArrI == null) {
                    dVarArrI = i(2);
                    this.f9550a = dVarArrI;
                } else if (this.f9551b >= dVarArrI.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrI, dVarArrI.length * 2);
                    kotlin.jvm.internal.q.f(objArrCopyOf, "copyOf(this, newSize)");
                    this.f9550a = (d[]) objArrCopyOf;
                    dVarArrI = (d[]) objArrCopyOf;
                }
                int i10 = this.f9552c;
                do {
                    dVarH = dVarArrI[i10];
                    if (dVarH == null) {
                        dVarH = h();
                        dVarArrI[i10] = dVarH;
                    }
                    i10++;
                    if (i10 >= dVarArrI.length) {
                        i10 = 0;
                    }
                    kotlin.jvm.internal.q.e(dVarH, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVarH.a(this));
                this.f9552c = i10;
                this.f9551b++;
                vVar = this.f9553d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vVar != null) {
            vVar.a0(1);
        }
        return dVarH;
    }

    protected abstract d h();

    protected abstract d[] i(int i10);

    protected final void l(d dVar) {
        v vVar;
        int i10;
        Ab.d[] dVarArrB;
        synchronized (this) {
            try {
                int i11 = this.f9551b - 1;
                this.f9551b = i11;
                vVar = this.f9553d;
                if (i11 == 0) {
                    this.f9552c = 0;
                }
                kotlin.jvm.internal.q.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Ab.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                vb.r.a aVar = p293vb.r.f36884b;
                dVar2.resumeWith(p293vb.r.b(H.f36859a));
            }
        }
        if (vVar != null) {
            vVar.a0(-1);
        }
    }

    protected final int n() {
        return this.f9551b;
    }

    protected final d[] o() {
        return this.f9550a;
    }
}
