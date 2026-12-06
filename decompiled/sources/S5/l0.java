package S5;

import P5.C0838b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends AbstractC0889a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f7189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC0891c f7190h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(AbstractC0891c abstractC0891c, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC0891c, i10, bundle);
        this.f7190h = abstractC0891c;
        this.f7189g = iBinder;
    }

    @Override // S5.AbstractC0889a0
    protected final void f(C0838b c0838b) {
        if (this.f7190h.f7121v != null) {
            this.f7190h.f7121v.a(c0838b);
        }
        this.f7190h.N(c0838b);
    }

    @Override // S5.AbstractC0889a0
    protected final boolean g() {
        try {
            IBinder iBinder = this.f7189g;
            AbstractC0905q.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f7190h.G().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f7190h.G() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceU = this.f7190h.u(this.f7189g);
            if (iInterfaceU == null || !(AbstractC0891c.h0(this.f7190h, 2, 4, iInterfaceU) || AbstractC0891c.h0(this.f7190h, 3, 4, iInterfaceU))) {
                return false;
            }
            this.f7190h.f7125z = null;
            AbstractC0891c abstractC0891c = this.f7190h;
            Bundle bundleZ = abstractC0891c.z();
            if (abstractC0891c.f7120u == null) {
                return true;
            }
            this.f7190h.f7120u.b(bundleZ);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
