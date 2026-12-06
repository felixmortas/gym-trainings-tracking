package com.google.android.gms.common.api.internal;

import P5.C0838b;
import S5.AbstractC0905q;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1534w implements Q5.f.b, Q5.f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1536y f21063a;

    /* synthetic */ C1534w(C1536y c1536y, R5.q qVar) {
        this.f21063a = c1536y;
    }

    @Override // R5.InterfaceC0856i
    public final void a(C0838b c0838b) {
        this.f21063a.f21066b.lock();
        try {
            if (this.f21063a.q(c0838b)) {
                this.f21063a.i();
                this.f21063a.n();
            } else {
                this.f21063a.l(c0838b);
            }
        } finally {
            this.f21063a.f21066b.unlock();
        }
    }

    @Override // R5.InterfaceC0851d
    public final void b(Bundle bundle) {
        ((p158l6.e) AbstractC0905q.l(this.f21063a.f21075k)).f(new BinderC1533v(this.f21063a));
    }

    @Override // R5.InterfaceC0851d
    public final void c(int i10) {
    }
}
