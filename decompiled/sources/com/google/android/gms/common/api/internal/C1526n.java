package com.google.android.gms.common.api.internal;

import P5.C0838b;
import S5.AbstractC0905q;
import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1526n implements R5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f21047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21048b = false;

    public C1526n(G g10) {
        this.f21047a = g10;
    }

    @Override // R5.s
    public final void a(Bundle bundle) {
    }

    @Override // R5.s
    public final void b() {
    }

    @Override // R5.s
    public final void d() {
        if (this.f21048b) {
            this.f21048b = false;
            this.f21047a.q(new C1525m(this, this));
        }
    }

    @Override // R5.s
    public final void e(int i10) {
        this.f21047a.p(null);
        this.f21047a.f20912q.c(i10, this.f21048b);
    }

    @Override // R5.s
    public final AbstractC1514b f(AbstractC1514b abstractC1514b) {
        h(abstractC1514b);
        return abstractC1514b;
    }

    @Override // R5.s
    public final boolean g() {
        if (this.f21048b) {
            return false;
        }
        Set set = this.f21047a.f20911p.f20893w;
        if (set == null || set.isEmpty()) {
            this.f21047a.p(null);
            return true;
        }
        this.f21048b = true;
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    @Override // R5.s
    public final AbstractC1514b h(AbstractC1514b abstractC1514b) {
        try {
            this.f21047a.f20911p.f20894x.a(abstractC1514b);
            D d10 = this.f21047a.f20911p;
            Q5.a.f fVar = (Q5.a.f) d10.f20885o.get(abstractC1514b.r());
            AbstractC0905q.m(fVar, "Appropriate Api was not requested.");
            if (fVar.isConnected() || !this.f21047a.f20904g.containsKey(abstractC1514b.r())) {
                abstractC1514b.t(fVar);
                return abstractC1514b;
            }
            abstractC1514b.v(new Status(17));
            return abstractC1514b;
        } catch (DeadObjectException unused) {
            this.f21047a.q(new C1524l(this, this));
            return abstractC1514b;
        }
    }

    @Override // R5.s
    public final void c(C0838b c0838b, Q5.a aVar, boolean z10) {
    }
}
