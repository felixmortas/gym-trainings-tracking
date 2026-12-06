package Z1;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final Network a(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.q.g(connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
