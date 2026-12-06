package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H1 extends Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J1 f21452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected J1 f21453b;

    protected H1(J1 j10) {
        this.f21452a = j10;
        if (j10.B()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f21453b = j10.r();
    }

    private static void f(Object obj, Object obj2) {
        C1672m2.a().b(obj.getClass()).e(obj, obj2);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final H1 clone() {
        H1 h10 = (H1) this.f21452a.j(5, null, null);
        h10.f21453b = d();
        return h10;
    }

    public final H1 h(J1 j10) {
        if (!this.f21452a.equals(j10)) {
            if (!this.f21453b.B()) {
                m();
            }
            f(this.f21453b, j10);
        }
        return this;
    }

    public final J1 j() {
        J1 j1D = d();
        if (j1D.n()) {
            return j1D;
        }
        throw new C1711u2(j1D);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1632e2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public J1 d() {
        if (!this.f21453b.B()) {
            return this.f21453b;
        }
        this.f21453b.x();
        return this.f21453b;
    }

    protected final void l() {
        if (this.f21453b.B()) {
            return;
        }
        m();
    }

    protected void m() {
        J1 j1R = this.f21452a.r();
        f(j1R, this.f21453b);
        this.f21453b = j1R;
    }
}
