package X1;

import Z1.o;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConnectivityManager f9316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f9317g;

    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            q.g(network, "network");
            q.g(capabilities, "capabilities");
            T1.k.e().a(k.f9319a, "Network capabilities changed: " + capabilities);
            j jVar = j.this;
            jVar.g(k.c(jVar.f9316f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            q.g(network, "network");
            T1.k.e().a(k.f9319a, "Network connection lost");
            j jVar = j.this;
            jVar.g(k.c(jVar.f9316f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, p003a2.b taskExecutor) {
        super(context, taskExecutor);
        q.g(context, "context");
        q.g(taskExecutor, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        q.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f9316f = (ConnectivityManager) systemService;
        this.f9317g = new a();
    }

    @Override // X1.h
    public void h() {
        try {
            T1.k.e().a(k.f9319a, "Registering network callback");
            o.a(this.f9316f, this.f9317g);
        } catch (IllegalArgumentException e10) {
            T1.k.e().d(k.f9319a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            T1.k.e().d(k.f9319a, "Received exception while registering network callback", e11);
        }
    }

    @Override // X1.h
    public void i() {
        try {
            T1.k.e().a(k.f9319a, "Unregistering network callback");
            Z1.m.c(this.f9316f, this.f9317g);
        } catch (IllegalArgumentException e10) {
            T1.k.e().d(k.f9319a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            T1.k.e().d(k.f9319a, "Received exception while unregistering network callback", e11);
        }
    }

    @Override // X1.h
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public V1.b e() {
        return k.c(this.f9316f);
    }
}
