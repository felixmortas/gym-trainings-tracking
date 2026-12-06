package com.onesignal.location.internal.controller.impl;

import P5.C0838b;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q5.f f24961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f24962b;

    public c(Q5.f realInstance) {
        q.g(realInstance, "realInstance");
        this.f24961a = realInstance;
        this.f24962b = realInstance.getClass();
    }

    public final C0838b a() {
        try {
            Object objInvoke = this.f24962b.getMethod("blockingConnect", new Class[0]).invoke(this.f24961a, new Object[0]);
            q.e(objInvoke, "null cannot be cast to non-null type com.google.android.gms.common.ConnectionResult");
            return (C0838b) objInvoke;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final void b() {
        try {
            this.f24962b.getMethod("disconnect", new Class[0]).invoke(this.f24961a, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final Q5.f c() {
        return this.f24961a;
    }
}
