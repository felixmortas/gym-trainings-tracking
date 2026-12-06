package X1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f9319a;

    static {
        String strI = T1.k.i("NetworkStateTracker");
        q.f(strI, "tagWithPrefix(\"NetworkStateTracker\")");
        f9319a = strI;
    }

    public static final h a(Context context, p003a2.b taskExecutor) {
        q.g(context, "context");
        q.g(taskExecutor, "taskExecutor");
        return new j(context, taskExecutor);
    }

    public static final V1.b c(ConnectivityManager connectivityManager) {
        q.g(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zD = d(connectivityManager);
        boolean zA = H.a.a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new V1.b(z11, zD, zA, z10);
    }

    public static final boolean d(ConnectivityManager connectivityManager) {
        q.g(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilitiesA = Z1.m.a(connectivityManager, Z1.n.a(connectivityManager));
            if (networkCapabilitiesA != null) {
                return Z1.m.b(networkCapabilitiesA, 16);
            }
            return false;
        } catch (SecurityException e10) {
            T1.k.e().d(f9319a, "Unable to validate active network", e10);
            return false;
        }
    }
}
