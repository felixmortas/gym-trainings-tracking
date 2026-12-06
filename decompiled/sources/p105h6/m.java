package p105h6;

import Q5.f;
import S5.C0893e;
import X5.b;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.internal.C1516d;
import com.google.android.gms.location.LocationRequest;
import p145k6.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends x {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final l f29382R;

    public m(Context context, Looper looper, f.b bVar, f.c cVar, String str, C0893e c0893e) {
        super(context, looper, bVar, cVar, str, c0893e);
        this.f29382R = new l(context, this.f29404Q);
    }

    @Override // S5.AbstractC0891c
    public final boolean T() {
        return true;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final void disconnect() {
        synchronized (this.f29382R) {
            if (isConnected()) {
                try {
                    this.f29382R.f();
                    this.f29382R.g();
                } catch (Exception e10) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e10);
                }
                super.disconnect();
            } else {
                super.disconnect();
            }
            throw th;
        }
    }

    public final void o0(LocationRequest locationRequest, C1516d c1516d, g gVar) {
        synchronized (this.f29382R) {
            this.f29382R.c(locationRequest, c1516d, gVar);
        }
    }

    public final void p0(C1516d.a aVar, g gVar) {
        this.f29382R.d(aVar, gVar);
    }

    public final Location q0(String str) {
        return b.b(o(), n.f30817c) ? this.f29382R.a(str) : this.f29382R.b();
    }
}
