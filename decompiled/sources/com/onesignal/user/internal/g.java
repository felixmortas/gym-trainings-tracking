package com.onesignal.user.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class g extends i implements p080f9.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.common.events.b f25977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p080f9.g f25978c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.onesignal.user.internal.subscriptions.d model) {
        super(model);
        q.g(model, "model");
        this.f25977b = new com.onesignal.common.events.b();
        this.f25978c = h();
    }

    private final p080f9.g h() {
        return new p080f9.g(getId(), c(), b());
    }

    @Override // p080f9.b
    public void a() {
        com.onesignal.common.modeling.g.u0(g(), "optedIn", true, null, true, 4, null);
    }

    @Override // p080f9.b
    public boolean b() {
        return g().getOptedIn() && g().getStatus() != com.onesignal.user.internal.subscriptions.f.NO_PERMISSION;
    }

    @Override // p080f9.b
    public String c() {
        return g().getAddress();
    }

    @Override // p080f9.b
    public void d() {
        g().c1(false);
    }

    @Override // p080f9.b
    public void e(p080f9.c observer) {
        q.g(observer, "observer");
        this.f25977b.B(observer);
    }

    @Override // p080f9.b
    public void f(p080f9.c observer) {
        q.g(observer, "observer");
        this.f25977b.k(observer);
    }

    public final com.onesignal.common.events.b i() {
        return this.f25977b;
    }

    public final p080f9.g j() {
        return this.f25978c;
    }

    public final p080f9.g k() {
        p080f9.g gVarH = h();
        this.f25978c = gVarH;
        return gVarH;
    }
}
