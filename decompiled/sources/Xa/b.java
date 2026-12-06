package Xa;

import p026bb.u;
import p096gb.J;
import p241rb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p149ka.a f9545a = p149ka.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f9546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J f9547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f9548d;

    b() {
    }

    public a a() {
        k kVarA = this.f9546b;
        if (kVarA == null) {
            kVarA = k.i().a();
        }
        J jA = this.f9547c;
        if (jA == null) {
            jA = J.k().a();
        }
        u uVarB = this.f9548d;
        if (uVarB == null) {
            uVarB = u.j().b();
        }
        return new a(kVarA, jA, uVarB, this.f9545a);
    }

    public b b(u uVar) {
        this.f9548d = uVar;
        return this;
    }
}
