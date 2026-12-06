package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.C1628d3;
import com.google.android.gms.internal.play_billing.C1638f3;
import com.google.android.gms.internal.play_billing.C1683o3;
import com.google.android.gms.internal.play_billing.C1712u3;
import com.google.android.gms.internal.play_billing.C3;
import com.google.android.gms.internal.play_billing.G3;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.w3;

/* JADX INFO: loaded from: classes.dex */
final class X implements V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C1638f3 f18557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y f18558c;

    X(Context context, C1638f3 c1638f3) {
        this.f18558c = new Y(context);
        this.f18557b = c1638f3;
    }

    private final void l(J2 j10, C1638f3 c1638f3) {
        if (j10 == null) {
            return;
        }
        try {
            C1712u3 c1712u3I = w3.I();
            c1712u3I.q(c1638f3);
            c1712u3I.n(j10);
            this.f18558c.a((w3) c1712u3I.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    private final void m(O2 o10, C1638f3 c1638f3) {
        if (o10 == null) {
            return;
        }
        try {
            C1712u3 c1712u3I = w3.I();
            c1712u3I.q(c1638f3);
            c1712u3I.o(o10);
            this.f18558c.a((w3) c1712u3I.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void a(J2 j10, int i10, long j11, boolean z10) {
        C1638f3 c1638f3;
        try {
            C1628d3 c1628d3 = (C1628d3) this.f18557b.p();
            c1628d3.p(i10);
            this.f18557b = (C1638f3) c1628d3.j();
            H2 h10 = (H2) j10.p();
            C1683o3 c1683o3 = (C1683o3) j10.D().p();
            c1683o3.n(z10);
            h10.q(c1683o3);
            J2 j12 = (J2) h10.j();
            if (j11 == 0) {
                c1638f3 = this.f18557b;
            } else {
                C1628d3 c1628d4 = (C1628d3) this.f18557b.p();
                c1628d4.r(j11);
                c1638f3 = (C1638f3) c1628d4.j();
            }
            l(j12, c1638f3);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void b(J2 j10) {
        try {
            l(j10, this.f18557b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void c(J2 j10, long j11, boolean z10) {
        C1638f3 c1638f3;
        try {
            H2 h10 = (H2) j10.p();
            C1683o3 c1683o3 = (C1683o3) j10.D().p();
            c1683o3.n(z10);
            h10.q(c1683o3);
            J2 j12 = (J2) h10.j();
            if (j11 == 0) {
                c1638f3 = this.f18557b;
            } else {
                C1628d3 c1628d3 = (C1628d3) this.f18557b.p();
                c1628d3.r(j11);
                c1638f3 = (C1638f3) c1628d3.j();
            }
            l(j12, c1638f3);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void d(J2 j10, int i10, long j11) {
        try {
            C1628d3 c1628d3 = (C1628d3) this.f18557b.p();
            c1628d3.p(i10);
            C1638f3 c1638f3 = (C1638f3) c1628d3.j();
            this.f18557b = c1638f3;
            if (j11 != 0) {
                C1628d3 c1628d4 = (C1628d3) c1638f3.p();
                c1628d4.r(j11);
                c1638f3 = (C1638f3) c1628d4.j();
            }
            l(j10, c1638f3);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void e(W2 w10) {
        try {
            C1712u3 c1712u3I = w3.I();
            c1712u3I.q(this.f18557b);
            c1712u3I.p(w10);
            this.f18558c.a((w3) c1712u3I.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void f(O2 o10, int i10) {
        try {
            C1628d3 c1628d3 = (C1628d3) this.f18557b.p();
            c1628d3.p(i10);
            this.f18557b = (C1638f3) c1628d3.j();
            i(o10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void g(C3 c10) {
        try {
            Y y10 = this.f18558c;
            C1712u3 c1712u3I = w3.I();
            c1712u3I.q(this.f18557b);
            c1712u3I.r(c10);
            y10.a((w3) c1712u3I.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void h(O2 o10, long j10, boolean z10) {
        C1638f3 c1638f3;
        try {
            L2 l10 = (L2) o10.p();
            C1683o3 c1683o3 = (C1683o3) o10.C().p();
            c1683o3.n(z10);
            l10.p(c1683o3);
            O2 o11 = (O2) l10.j();
            if (j10 == 0) {
                c1638f3 = this.f18557b;
            } else {
                C1628d3 c1628d3 = (C1628d3) this.f18557b.p();
                c1628d3.r(j10);
                c1638f3 = (C1638f3) c1628d3.j();
            }
            m(o11, c1638f3);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void i(O2 o10) {
        try {
            m(o10, this.f18557b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void j(G3 g10) {
        if (g10 == null) {
            return;
        }
        try {
            C1712u3 c1712u3I = w3.I();
            c1712u3I.q(this.f18557b);
            c1712u3I.s(g10);
            this.f18558c.a((w3) c1712u3I.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.V
    public final void k(J2 j10, int i10) {
        try {
            C1628d3 c1628d3 = (C1628d3) this.f18557b.p();
            c1628d3.p(i10);
            this.f18557b = (C1638f3) c1628d3.j();
            b(j10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to log.", th);
        }
    }
}
