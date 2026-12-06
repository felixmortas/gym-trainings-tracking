package p035c6;

import H5.a;
import S5.AbstractC0896h;
import S5.C0893e;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends AbstractC0896h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final a.C0072a f17182I;

    public f(Context context, Looper looper, C0893e c0893e, a.C0072a c0072a, Q5.f.b bVar, Q5.f.c cVar) {
        super(context, looper, 68, c0893e, bVar, cVar);
        a.C0072a.C0073a c0073a = new a.C0072a.C0073a(c0072a == null ? a.C0072a.f3464d : c0072a);
        c0073a.a(c.a());
        this.f17182I = new a.C0072a(c0073a);
    }

    @Override // S5.AbstractC0891c
    protected final Bundle C() {
        return this.f17182I.a();
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 12800000;
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }
}
