package com.google.android.gms.common.api.internal;

import P5.C0838b;
import S5.AbstractC0905q;
import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes2.dex */
final class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f21028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h0 f21029b;

    g0(h0 h0Var, e0 e0Var) {
        this.f21029b = h0Var;
        this.f21028a = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f21029b.f21032b) {
            C0838b c0838bB = this.f21028a.b();
            if (c0838bB.v()) {
                h0 h0Var = this.f21029b;
                h0Var.f20919a.startActivityForResult(GoogleApiActivity.a(h0Var.b(), (PendingIntent) AbstractC0905q.l(c0838bB.o()), this.f21028a.a(), false), 1);
                return;
            }
            h0 h0Var2 = this.f21029b;
            if (h0Var2.f21035e.c(h0Var2.b(), c0838bB.d(), null) != null) {
                h0 h0Var3 = this.f21029b;
                h0Var3.f21035e.y(h0Var3.b(), h0Var3.f20919a, c0838bB.d(), 2, this.f21029b);
                return;
            }
            if (c0838bB.d() != 18) {
                this.f21029b.l(c0838bB, this.f21028a.a());
                return;
            }
            h0 h0Var4 = this.f21029b;
            Dialog dialogT = h0Var4.f21035e.t(h0Var4.b(), h0Var4);
            h0 h0Var5 = this.f21029b;
            h0Var5.f21035e.u(h0Var5.b().getApplicationContext(), new f0(this, dialogT));
        }
    }
}
