package L5;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static r f4544d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f4545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GoogleSignInAccount f4546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    GoogleSignInOptions f4547c;

    private r(Context context) {
        c cVarB = c.b(context);
        this.f4545a = cVarB;
        this.f4546b = cVarB.c();
        this.f4547c = cVarB.d();
    }

    public static synchronized r c(Context context) {
        return f(context.getApplicationContext());
    }

    private static synchronized r f(Context context) {
        r rVar = f4544d;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(context);
        f4544d = rVar2;
        return rVar2;
    }

    public final synchronized GoogleSignInAccount a() {
        return this.f4546b;
    }

    public final synchronized GoogleSignInOptions b() {
        return this.f4547c;
    }

    public final synchronized void d() {
        this.f4545a.a();
        this.f4546b = null;
        this.f4547c = null;
    }

    public final synchronized void e(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f4545a.f(googleSignInAccount, googleSignInOptions);
        this.f4546b = googleSignInAccount;
        this.f4547c = googleSignInOptions;
    }
}
