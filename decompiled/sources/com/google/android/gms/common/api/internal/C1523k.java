package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.C0849b;
import R5.InterfaceC0854g;
import S5.AbstractC0905q;
import android.app.Activity;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1523k extends h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p242s.b f21041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C1515c f21042g;

    C1523k(InterfaceC0854g interfaceC0854g, C1515c c1515c, P5.h hVar) {
        super(interfaceC0854g, hVar);
        this.f21041f = new p242s.b();
        this.f21042g = c1515c;
        this.f20919a.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C1515c c1515c, C0849b c0849b) {
        InterfaceC0854g interfaceC0854gD = LifecycleCallback.d(activity);
        C1523k c1523k = (C1523k) interfaceC0854gD.d("ConnectionlessLifecycleHelper", C1523k.class);
        if (c1523k == null) {
            c1523k = new C1523k(interfaceC0854gD, c1515c, P5.h.p());
        }
        AbstractC0905q.m(c0849b, "ApiKey cannot be null");
        c1523k.f21041f.add(c0849b);
        c1515c.b(c1523k);
    }

    private final void v() {
        if (this.f21041f.isEmpty()) {
            return;
        }
        this.f21042g.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.h0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.h0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.f21042g.c(this);
    }

    @Override // com.google.android.gms.common.api.internal.h0
    protected final void m(C0838b c0838b, int i10) {
        this.f21042g.D(c0838b, i10);
    }

    @Override // com.google.android.gms.common.api.internal.h0
    protected final void n() {
        this.f21042g.E();
    }

    final p242s.b t() {
        return this.f21041f;
    }
}
