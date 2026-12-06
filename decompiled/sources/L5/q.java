package L5;

import R5.C0857j;
import S5.AbstractC0903o;
import S5.AbstractC0905q;
import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C1515c;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final V5.a f4543a = new V5.a("GoogleSignInCommon", new String[0]);

    public static Intent a(Context context, GoogleSignInOptions googleSignInOptions) {
        f4543a.a("getFallbackSignInIntent()", new Object[0]);
        Intent intentC = c(context, googleSignInOptions);
        intentC.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return intentC;
    }

    public static Intent b(Context context, GoogleSignInOptions googleSignInOptions) {
        f4543a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent intentC = c(context, googleSignInOptions);
        intentC.setAction("com.google.android.gms.auth.NO_IMPL");
        return intentC;
    }

    public static Intent c(Context context, GoogleSignInOptions googleSignInOptions) {
        f4543a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static K5.b d(Intent intent) {
        if (intent == null) {
            return new K5.b(null, Status.f20847h);
        }
        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount != null) {
            return new K5.b(googleSignInAccount, Status.f20845f);
        }
        if (status == null) {
            status = Status.f20847h;
        }
        return new K5.b(null, status);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001f  */
    public static Q5.g e(Q5.f fVar, Context context, GoogleSignInOptions googleSignInOptions, boolean z10) {
        GoogleSignInAccount googleSignInAccountA;
        K5.b bVar;
        V5.a aVar = f4543a;
        aVar.a("silentSignIn()", new Object[0]);
        aVar.a("getEligibleSavedSignInResult()", new Object[0]);
        AbstractC0905q.l(googleSignInOptions);
        GoogleSignInOptions googleSignInOptionsB = r.c(context).b();
        if (googleSignInOptionsB == null) {
            bVar = null;
        } else {
            Account accountD = googleSignInOptionsB.d();
            Account accountD2 = googleSignInOptions.d();
            if (accountD != null ? !accountD.equals(accountD2) : accountD2 != null) {
                bVar = null;
            } else if (!googleSignInOptions.z() && ((!googleSignInOptions.y() || (googleSignInOptionsB.y() && AbstractC0903o.a(googleSignInOptions.w(), googleSignInOptionsB.w()))) && new HashSet(googleSignInOptionsB.v()).containsAll(new HashSet(googleSignInOptions.v())) && (googleSignInAccountA = r.c(context).a()) != null && !googleSignInAccountA.C())) {
                bVar = new K5.b(googleSignInAccountA, Status.f20845f);
            } else {
                bVar = null;
            }
        }
        if (bVar != null) {
            aVar.a("Eligible saved sign in result found", new Object[0]);
            return Q5.i.b(bVar, fVar);
        }
        if (z10) {
            return Q5.i.b(new K5.b(null, new Status(4)), fVar);
        }
        aVar.a("trySilentSignIn()", new Object[0]);
        return new C0857j(fVar.e(new k(fVar, context, googleSignInOptions)));
    }

    public static Q5.h f(Q5.f fVar, Context context, boolean z10) {
        f4543a.a("Revoking access", new Object[0]);
        String strE = c.b(context).e();
        h(context);
        return z10 ? f.a(strE) : fVar.f(new o(fVar));
    }

    public static Q5.h g(Q5.f fVar, Context context, boolean z10) {
        f4543a.a("Signing out", new Object[0]);
        h(context);
        return z10 ? Q5.i.c(Status.f20845f, fVar) : fVar.f(new m(fVar));
    }

    private static void h(Context context) {
        r.c(context).d();
        Iterator it = Q5.f.g().iterator();
        while (it.hasNext()) {
            ((Q5.f) it.next()).m();
        }
        C1515c.a();
    }
}
