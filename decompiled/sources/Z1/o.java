package Z1;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final void a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        kotlin.jvm.internal.q.g(connectivityManager, "<this>");
        kotlin.jvm.internal.q.g(networkCallback, "networkCallback");
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
