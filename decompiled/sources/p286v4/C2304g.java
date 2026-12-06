package p286v4;

import A4.a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.facebook.M;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: v4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2304g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2304g f36608a = new C2304g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f36609b = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    private C2304g() {
    }

    public static final String a() {
        if (a.c(C2304g.class)) {
            return null;
        }
        try {
            Context contextM = M.m();
            List<ResolveInfo> listQueryIntentServices = contextM.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
            q.f(listQueryIntentServices, "context.packageManager.q…ervices(serviceIntent, 0)");
            HashSet hashSetE0 = AbstractC2392i.e0(f36609b);
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && hashSetE0.contains(serviceInfo.packageName)) {
                    return serviceInfo.packageName;
                }
            }
            return null;
        } catch (Throwable th) {
            a.b(th, C2304g.class);
            return null;
        }
    }

    public static final String b() {
        if (a.c(C2304g.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + M.m().getPackageName();
        } catch (Throwable th) {
            a.b(th, C2304g.class);
            return null;
        }
    }

    public static final String c(String developerDefinedRedirectURI) {
        if (a.c(C2304g.class)) {
            return null;
        }
        try {
            q.g(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            if (Z.e(M.m(), developerDefinedRedirectURI)) {
                return developerDefinedRedirectURI;
            }
            return Z.e(M.m(), b()) ? b() : "";
        } catch (Throwable th) {
            a.b(th, C2304g.class);
            return null;
        }
    }
}
