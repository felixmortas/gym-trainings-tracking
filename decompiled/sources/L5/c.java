package L5;

import S5.AbstractC0905q;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.revenuecat.purchases.common.Constants;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lock f4528c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f4529d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f4530a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f4531b;

    c(Context context) {
        this.f4531b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static c b(Context context) {
        AbstractC0905q.l(context);
        f4528c.lock();
        try {
            if (f4529d == null) {
                f4529d = new c(context.getApplicationContext());
            }
            return f4529d;
        } finally {
            f4528c.unlock();
        }
    }

    private static final String i(String str, String str2) {
        return str + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str2;
    }

    public void a() {
        this.f4530a.lock();
        try {
            this.f4531b.edit().clear().apply();
        } finally {
            this.f4530a.unlock();
        }
    }

    public GoogleSignInAccount c() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strG2) && (strG = g(i("googleSignInAccount", strG2))) != null) {
            try {
                return GoogleSignInAccount.E(strG);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public GoogleSignInOptions d() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strG2) && (strG = g(i("googleSignInOptions", strG2))) != null) {
            try {
                return GoogleSignInOptions.B(strG);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        AbstractC0905q.l(googleSignInAccount);
        AbstractC0905q.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.F());
        AbstractC0905q.l(googleSignInAccount);
        AbstractC0905q.l(googleSignInOptions);
        String strF = googleSignInAccount.F();
        h(i("googleSignInAccount", strF), googleSignInAccount.G());
        h(i("googleSignInOptions", strF), googleSignInOptions.F());
    }

    protected final String g(String str) {
        this.f4530a.lock();
        try {
            return this.f4531b.getString(str, null);
        } finally {
            this.f4530a.unlock();
        }
    }

    protected final void h(String str, String str2) {
        this.f4530a.lock();
        try {
            this.f4531b.edit().putString(str, str2).apply();
        } finally {
            this.f4530a.unlock();
        }
    }
}
