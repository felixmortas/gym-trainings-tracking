package L5;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4548a;

    public x(Context context) {
        this.f4548a = context;
    }

    private final void i0() {
        if (X5.n.a(this.f4548a, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // L5.t
    public final void m() {
        i0();
        r.c(this.f4548a).d();
    }

    @Override // L5.t
    public final void p() {
        i0();
        c cVarB = c.b(this.f4548a);
        GoogleSignInAccount googleSignInAccountC = cVarB.c();
        GoogleSignInOptions googleSignInOptionsD = GoogleSignInOptions.f20798l;
        if (googleSignInAccountC != null) {
            googleSignInOptionsD = cVarB.d();
        }
        com.google.android.gms.auth.api.signin.b bVarA = com.google.android.gms.auth.api.signin.a.a(this.f4548a, googleSignInOptionsD);
        if (googleSignInAccountC != null) {
            bVarA.z();
        } else {
            bVarA.A();
        }
    }
}
