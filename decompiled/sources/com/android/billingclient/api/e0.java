package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p167m2.m f18641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f18642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f18643d = new d0(this, true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f18644e = new d0(this, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18645f;

    e0(Context context, p167m2.m mVar, p167m2.B b10, p167m2.s sVar, p167m2.p pVar, V v10) {
        this.f18640a = context;
        this.f18641b = mVar;
        this.f18642c = v10;
    }

    static /* bridge */ /* synthetic */ p167m2.s a(e0 e0Var) {
        e0Var.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ p167m2.p e(e0 e0Var) {
        e0Var.getClass();
        return null;
    }

    final p167m2.m d() {
        return this.f18641b;
    }

    final void f() {
        d0 d0Var = this.f18643d;
        Context context = this.f18640a;
        d0Var.c(context);
        this.f18644e.c(context);
    }

    final void g(boolean z10) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f18645f = z10;
        d0 d0Var = this.f18644e;
        Context context = this.f18640a;
        d0Var.a(context, intentFilter2);
        if (this.f18645f) {
            this.f18643d.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f18643d.a(context, intentFilter);
        }
    }
}
