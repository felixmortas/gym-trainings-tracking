package com.google.android.gms.internal.auth;

import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import S5.AbstractC0896h;
import S5.C0893e;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1547d extends AbstractC0896h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Bundle f21206I;

    public C1547d(Context context, Looper looper, C0893e c0893e, H5.c cVar, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
        super(context, looper, 16, c0893e, interfaceC0851d, interfaceC0856i);
        this.f21206I = new Bundle();
    }

    @Override // S5.AbstractC0891c
    protected final Bundle C() {
        return this.f21206I;
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // S5.AbstractC0891c
    public final boolean T() {
        return true;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final boolean j() {
        C0893e c0893eK0 = k0();
        return (TextUtils.isEmpty(c0893eK0.b()) || c0893eK0.e(H5.b.f3470a).isEmpty()) ? false : true;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 12451000;
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof C1550e ? (C1550e) iInterfaceQueryLocalInterface : new C1550e(iBinder);
    }
}
