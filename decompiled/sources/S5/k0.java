package S5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0891c f7188b;

    public k0(AbstractC0891c abstractC0891c, int i10) {
        this.f7188b = abstractC0891c;
        this.f7187a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0891c abstractC0891c = this.f7188b;
        if (iBinder == null) {
            AbstractC0891c.e0(abstractC0891c, 16);
            return;
        }
        synchronized (abstractC0891c.f7113n) {
            try {
                AbstractC0891c abstractC0891c2 = this.f7188b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0891c2.f7114o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0901m)) ? new d0(iBinder) : (InterfaceC0901m) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f7188b.f0(0, null, this.f7187a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f7188b.f7113n) {
            this.f7188b.f7114o = null;
        }
        AbstractC0891c abstractC0891c = this.f7188b;
        int i10 = this.f7187a;
        Handler handler = abstractC0891c.f7111l;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
