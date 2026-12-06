package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f19391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k0.a f19392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19393c;

    private final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(intent, "intent");
            if (kotlin.jvm.internal.q.b("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED", intent.getAction())) {
                d0.this.b((a0) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_PROFILE"), (a0) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_PROFILE"));
            }
        }
    }

    public d0() {
        p286v4.Z.o();
        this.f19391a = new a();
        p139k0.a aVarB = p139k0.a.b(M.m());
        kotlin.jvm.internal.q.f(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.f19392b = aVarB;
        c();
    }

    private final void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        this.f19392b.c(this.f19391a, intentFilter);
    }

    protected abstract void b(a0 a0Var, a0 a0Var2);

    public final void c() {
        if (this.f19393c) {
            return;
        }
        a();
        this.f19393c = true;
    }

    public final void d() {
        if (this.f19393c) {
            this.f19392b.e(this.f19391a);
            this.f19393c = false;
        }
    }
}
