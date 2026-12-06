package S5;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractC0891c f7185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7186b;

    public j0(AbstractC0891c abstractC0891c, int i10) {
        this.f7185a = abstractC0891c;
        this.f7186b = i10;
    }

    @Override // S5.InterfaceC0900l
    public final void P(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // S5.InterfaceC0900l
    public final void R(int i10, IBinder iBinder, n0 n0Var) {
        AbstractC0891c abstractC0891c = this.f7185a;
        AbstractC0905q.m(abstractC0891c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC0905q.l(n0Var);
        AbstractC0891c.d0(abstractC0891c, n0Var);
        w(i10, iBinder, n0Var.f7201a);
    }

    @Override // S5.InterfaceC0900l
    public final void w(int i10, IBinder iBinder, Bundle bundle) {
        AbstractC0905q.m(this.f7185a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f7185a.P(i10, iBinder, bundle, this.f7186b);
        this.f7185a = null;
    }
}
