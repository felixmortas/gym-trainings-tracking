package com.onesignal.user.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements p080f9.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.d f25979a;

    public i(com.onesignal.user.internal.subscriptions.d model) {
        q.g(model, "model");
        this.f25979a = model;
    }

    public final com.onesignal.user.internal.subscriptions.d g() {
        return this.f25979a;
    }

    @Override // p080f9.e
    public String getId() {
        return com.onesignal.common.c.f23648a.b(this.f25979a.getId()) ? "" : this.f25979a.getId();
    }
}
