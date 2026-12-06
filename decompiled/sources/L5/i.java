package L5;

import S5.AbstractC0896h;
import S5.C0893e;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AbstractC0896h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final GoogleSignInOptions f4537I;

    public i(Context context, Looper looper, C0893e c0893e, GoogleSignInOptions googleSignInOptions, Q5.f.b bVar, Q5.f.c cVar) {
        super(context, looper, 91, c0893e, bVar, cVar);
        GoogleSignInOptions.a aVar = googleSignInOptions != null ? new GoogleSignInOptions.a(googleSignInOptions) : new GoogleSignInOptions.a();
        aVar.i(p035c6.c.a());
        if (!c0893e.d().isEmpty()) {
            Iterator it = c0893e.d().iterator();
            while (it.hasNext()) {
                aVar.e((Scope) it.next(), new Scope[0]);
            }
        }
        this.f4537I = aVar.a();
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final boolean b() {
        return true;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 12451000;
    }

    public final GoogleSignInOptions n0() {
        return this.f4537I;
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final Intent s() {
        return q.c(A(), this.f4537I);
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof w ? (w) iInterfaceQueryLocalInterface : new w(iBinder);
    }
}
