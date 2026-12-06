package G5;

import P5.ServiceConnectionC0837a;
import P5.j;
import P5.k;
import P5.m;
import S5.AbstractC0897i;
import S5.AbstractC0905q;
import android.accounts.Account;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.internal.auth.AbstractBinderC1569k0;
import com.google.android.gms.internal.auth.AbstractC1588q1;
import com.google.android.gms.internal.auth.C1556g;
import com.google.android.gms.internal.auth.EnumC1562i;
import com.google.android.gms.internal.auth.H1;
import com.google.android.gms.internal.auth.InterfaceC1546c1;
import com.google.android.gms.internal.auth.M;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import p197o6.AbstractC2263i;
import p197o6.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f3049a = {"com.google", "com.google.work", "cn.google"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f3050b = "androidPackageName";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ComponentName f3051c = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final V5.a f3052d = d.a("GoogleAuthUtil");

    public static void a(Context context, String str) throws a, IOException {
        g(context, str, 0L);
    }

    public static String b(Context context, Account account, String str) {
        return c(context, account, str, new Bundle());
    }

    public static String c(Context context, Account account, String str, Bundle bundle) {
        o(account);
        return d(context, account, str, bundle).d();
    }

    public static TokenData d(Context context, final Account account, final String str, Bundle bundle) throws a, IOException {
        AbstractC0905q.k("Calling this from your main thread can lead to deadlock");
        AbstractC0905q.g(str, "Scope cannot be empty or null.");
        o(account);
        l(context, 8400000);
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        n(context, bundle2);
        M.e(context);
        if (H1.d() && p(context)) {
            try {
                Bundle bundle3 = (Bundle) j(AbstractC1588q1.a(context).f(account, str, bundle2), "token retrieval");
                k(bundle3);
                return h(bundle3);
            } catch (Q5.b e10) {
                m(e10, "token retrieval");
            }
        }
        return (TokenData) i(context, f3051c, new h() { // from class: G5.f
            @Override // G5.h
            public final Object a(IBinder iBinder) {
                return i.e(account, str, bundle2, iBinder);
            }
        }, 0L);
    }

    static /* synthetic */ TokenData e(Account account, String str, Bundle bundle, IBinder iBinder) throws IOException {
        Bundle bundleN = AbstractBinderC1569k0.b(iBinder).N(account, str, bundle);
        if (bundleN != null) {
            return h(bundleN);
        }
        throw new IOException("Service call returned null");
    }

    static /* bridge */ /* synthetic */ Object f(Object obj) throws IOException {
        k(obj);
        return obj;
    }

    public static void g(Context context, String str, long j10) throws a, IOException {
        AbstractC0905q.k("Calling this from your main thread can lead to deadlock");
        l(context, 8400000);
        Bundle bundle = new Bundle();
        n(context, bundle);
        M.e(context);
        if (H1.d() && p(context)) {
            InterfaceC1546c1 interfaceC1546c1A = AbstractC1588q1.a(context);
            C1556g c1556g = new C1556g();
            c1556g.d(str);
            try {
                j(interfaceC1546c1A.d(c1556g), "clear token");
                return;
            } catch (Q5.b e10) {
                m(e10, "clear token");
            }
        }
        i(context, f3051c, new g(str, bundle), 0L);
    }

    private static TokenData h(Bundle bundle) throws a, IOException {
        TokenData tokenData;
        Parcelable.Creator<TokenData> creator = TokenData.CREATOR;
        ClassLoader classLoader = TokenData.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        Bundle bundle2 = bundle.getBundle("tokenDetails");
        if (bundle2 == null) {
            tokenData = null;
        } else {
            if (classLoader != null) {
                bundle2.setClassLoader(classLoader);
            }
            tokenData = (TokenData) bundle2.getParcelable("TokenData");
        }
        if (tokenData != null) {
            return tokenData;
        }
        String string = bundle.getString("Error");
        AbstractC0905q.l(string);
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        EnumC1562i enumC1562iA = EnumC1562i.a(string);
        if (EnumC1562i.b(enumC1562iA)) {
            f3052d.e("isUserRecoverableError status: ".concat(String.valueOf(enumC1562iA)), new Object[0]);
            throw new UserRecoverableAuthException(string, intent);
        }
        if (EnumC1562i.NETWORK_ERROR.equals(enumC1562iA) || EnumC1562i.SERVICE_UNAVAILABLE.equals(enumC1562iA) || EnumC1562i.INTNERNAL_ERROR.equals(enumC1562iA) || EnumC1562i.AUTH_SECURITY_ERROR.equals(enumC1562iA) || EnumC1562i.ACCOUNT_NOT_PRESENT.equals(enumC1562iA)) {
            throw new IOException(string);
        }
        throw new a(string);
    }

    private static Object i(Context context, ComponentName componentName, h hVar, long j10) throws IOException {
        ServiceConnectionC0837a serviceConnectionC0837a = new ServiceConnectionC0837a();
        AbstractC0897i abstractC0897iB = AbstractC0897i.b(context);
        try {
            try {
                if (!abstractC0897iB.a(componentName, serviceConnectionC0837a, "GoogleAuthUtil")) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    Object objA = hVar.a(serviceConnectionC0837a.a());
                    abstractC0897iB.d(componentName, serviceConnectionC0837a, "GoogleAuthUtil");
                    return objA;
                } catch (RemoteException | InterruptedException | TimeoutException e10) {
                    Log.i("GoogleAuthUtil", "Error on service connection.", e10);
                    throw new IOException("Error on service connection.", e10);
                }
            } catch (Throwable th) {
                abstractC0897iB.d(componentName, serviceConnectionC0837a, "GoogleAuthUtil");
                throw th;
            }
        } catch (SecurityException e11) {
            Log.w("GoogleAuthUtil", String.format("SecurityException while bind to auth service: %s", e11.getMessage()));
            throw new IOException("SecurityException while binding to Auth service.", e11);
        }
    }

    private static Object j(AbstractC2263i abstractC2263i, String str) throws IOException, Q5.b {
        try {
            return l.a(abstractC2263i);
        } catch (InterruptedException e10) {
            String str2 = String.format("Interrupted while waiting for the task of %s to finish.", str);
            f3052d.e(str2, new Object[0]);
            throw new IOException(str2, e10);
        } catch (CancellationException e11) {
            String str3 = String.format("Canceled while waiting for the task of %s to finish.", str);
            f3052d.e(str3, new Object[0]);
            throw new IOException(str3, e11);
        } catch (ExecutionException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof Q5.b) {
                throw ((Q5.b) cause);
            }
            String str4 = String.format("Unable to get a result for %s due to ExecutionException.", str);
            f3052d.e(str4, new Object[0]);
            throw new IOException(str4, e12);
        }
    }

    private static Object k(Object obj) throws IOException {
        if (obj != null) {
            return obj;
        }
        f3052d.e("Service call returned null.", new Object[0]);
        throw new IOException("Service unavailable.");
    }

    private static void l(Context context, int i10) throws a {
        try {
            m.b(context.getApplicationContext(), i10);
        } catch (j | GooglePlayServicesIncorrectManifestValueException e10) {
            throw new a(e10.getMessage(), e10);
        } catch (k e11) {
            throw new c(e11.b(), e11.getMessage(), e11.a());
        }
    }

    private static void m(Q5.b bVar, String str) {
        f3052d.e("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", str, Log.getStackTraceString(bVar));
    }

    private static void n(Context context, Bundle bundle) {
        String str = context.getApplicationInfo().packageName;
        bundle.putString("clientPackageName", str);
        String str2 = f3050b;
        if (TextUtils.isEmpty(bundle.getString(str2))) {
            bundle.putString(str2, str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    private static void o(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        String[] strArr = f3049a;
        for (int i10 = 0; i10 < 3; i10++) {
            if (strArr[i10].equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    private static boolean p(Context context) {
        if (P5.h.p().i(context, 17895000) != 0) {
            return false;
        }
        List listN = H1.b().n();
        String str = context.getApplicationInfo().packageName;
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }
}
