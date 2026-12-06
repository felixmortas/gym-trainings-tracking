package U5;

import P5.C0840d;
import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import S5.AbstractC0896h;
import S5.C0893e;
import S5.C0911x;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC0896h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C0911x f8398I;

    public e(Context context, Looper looper, C0893e c0893e, C0911x c0911x, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
        super(context, looper, 270, c0893e, interfaceC0851d, interfaceC0856i);
        this.f8398I = c0911x;
    }

    @Override // S5.AbstractC0891c
    protected final Bundle C() {
        return this.f8398I.b();
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // S5.AbstractC0891c
    protected final boolean K() {
        return true;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 203400000;
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // S5.AbstractC0891c
    public final C0840d[] x() {
        return p063e6.d.f27667b;
    }
}
