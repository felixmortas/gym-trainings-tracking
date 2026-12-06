package com.google.android.gms.common.api.internal;

import P5.C0838b;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class O implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0838b f20935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ P f20936b;

    O(P p10, C0838b c0838b) {
        this.f20936b = p10;
        this.f20935a = c0838b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P p10 = this.f20936b;
        M m10 = (M) p10.f20942f.f20986j.get(p10.f20938b);
        if (m10 == null) {
            return;
        }
        if (!this.f20935a.w()) {
            m10.H(this.f20935a, null);
            return;
        }
        this.f20936b.f20941e = true;
        if (this.f20936b.f20937a.j()) {
            this.f20936b.i();
            return;
        }
        try {
            P p11 = this.f20936b;
            p11.f20937a.p(null, p11.f20937a.k());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            this.f20936b.f20937a.c("Failed to get service from broker.");
            m10.H(new C0838b(10), null);
        }
    }
}
