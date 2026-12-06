package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1650i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C1650i0 f21713d = new C1650i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f21714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f21715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C1650i0 f21716c;

    C1650i0() {
        this.f21714a = null;
        this.f21715b = null;
    }

    C1650i0(Runnable runnable, Executor executor) {
        this.f21714a = runnable;
        this.f21715b = executor;
    }
}
