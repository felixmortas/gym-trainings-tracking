package p105h6;

import P5.C0840d;
import Q5.f;
import S5.AbstractC0896h;
import S5.C0893e;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p145k6.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x extends AbstractC0896h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final String f29403I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    protected final s f29404Q;

    public x(Context context, Looper looper, f.b bVar, f.c cVar, String str, C0893e c0893e) {
        super(context, looper, 23, c0893e, bVar, cVar);
        this.f29404Q = new w(this);
        this.f29403I = str;
    }

    @Override // S5.AbstractC0891c
    protected final Bundle C() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.f29403I);
        return bundle;
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 11717000;
    }

    @Override // S5.AbstractC0891c
    protected final /* bridge */ /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new h(iBinder);
    }

    @Override // S5.AbstractC0891c
    public final C0840d[] x() {
        return n.f30820f;
    }
}
