package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.AbstractBinderC1669m;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class S implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ T f18517a;

    /* synthetic */ S(T t10, p167m2.w wVar) {
        Objects.requireNonNull(t10);
        this.f18517a = t10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.V.l("BillingClientTesting", "Billing Override Service connected.");
        T t10 = this.f18517a;
        t10.f18520M = AbstractBinderC1669m.b(iBinder);
        t10.f18519L = 2;
        t10.c1(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.V.m("BillingClientTesting", "Billing Override Service disconnected.");
        T t10 = this.f18517a;
        t10.f18520M = null;
        t10.f18519L = 0;
    }
}
