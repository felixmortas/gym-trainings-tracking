package com.google.android.gms.internal.auth;

import P5.C0840d;
import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import S5.AbstractC0896h;
import S5.C0893e;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class L1 extends AbstractC0896h {
    L1(Context context, Looper looper, C0893e c0893e, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
        super(context, looper, 224, c0893e, interfaceC0851d, interfaceC0856i);
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.auth.account.authapi.START";
    }

    @Override // S5.AbstractC0891c
    protected final boolean K() {
        return true;
    }

    @Override // S5.AbstractC0891c
    public final boolean T() {
        return true;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final void c(String str) {
        Log.w("GoogleAuthSvcClientImpl", "GoogleAuthServiceClientImpl disconnected with reason: ".concat(String.valueOf(str)));
        super.c(str);
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 17895000;
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        return iInterfaceQueryLocalInterface instanceof O1 ? (O1) iInterfaceQueryLocalInterface : new O1(iBinder);
    }

    @Override // S5.AbstractC0891c
    public final C0840d[] x() {
        return new C0840d[]{G5.e.f3040j, G5.e.f3039i, G5.e.f3031a};
    }
}
