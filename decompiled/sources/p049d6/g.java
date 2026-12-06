package p049d6;

import P5.C0840d;
import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import S5.AbstractC0896h;
import S5.C0893e;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends AbstractC0896h {
    public g(Context context, Looper looper, C0893e c0893e, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
        super(context, looper, 258, c0893e, interfaceC0851d, interfaceC0856i);
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.auth.blockstore.service.START";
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
    public final int n() {
        return 17895000;
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        return iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new h(iBinder);
    }

    @Override // S5.AbstractC0891c
    public final C0840d[] x() {
        return c.f27473l;
    }
}
