package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: loaded from: classes2.dex */
final class f0 extends R5.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f21012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g0 f21013b;

    f0(g0 g0Var, Dialog dialog) {
        this.f21013b = g0Var;
        this.f21012a = dialog;
    }

    @Override // R5.x
    public final void a() {
        this.f21013b.f21029b.o();
        if (this.f21012a.isShowing()) {
            this.f21012a.dismiss();
        }
    }
}
