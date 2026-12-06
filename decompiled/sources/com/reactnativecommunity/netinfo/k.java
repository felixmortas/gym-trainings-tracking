package com.reactnativecommunity.netinfo;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes2.dex */
public class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f26288j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Network f26289k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private NetworkCapabilities f26290l;

    private class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            k.this.f26289k = network;
            k.this.q(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            k.this.f26289k = network;
            k.this.f26290l = networkCapabilities;
            k.this.s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (k.this.f26289k != null) {
                k.this.f26289k = network;
            }
            k.this.q(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i10) {
            k.this.f26289k = network;
            k.this.s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            k.this.f26289k = null;
            k.this.f26290l = null;
            k.this.s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            k.this.f26289k = null;
            k.this.f26290l = null;
            k.this.s();
        }

        private a() {
        }
    }

    public k(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f26289k = null;
        this.f26290l = null;
        this.f26288j = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(int i10) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.reactnativecommunity.netinfo.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f26287a.r();
            }
        }, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        try {
            this.f26290l = c().getNetworkCapabilities(this.f26289k);
            s();
        } catch (SecurityException unused) {
        }
    }

    @Override // com.reactnativecommunity.netinfo.e
    public void g() {
        try {
            this.f26289k = c().getActiveNetwork();
            q(0);
            c().registerDefaultNetworkCallback(this.f26288j);
        } catch (SecurityException unused) {
        }
    }

    @Override // com.reactnativecommunity.netinfo.e
    public void j() {
        try {
            c().unregisterNetworkCallback(this.f26288j);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
    }

    void s() {
        NetworkInfo networkInfo;
        boolean z10;
        p122i9.b bVar = p122i9.b.UNKNOWN;
        Network network = this.f26289k;
        NetworkCapabilities networkCapabilities = this.f26290l;
        p122i9.a aVarB = null;
        boolean z11 = false;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(2)) {
                bVar = p122i9.b.BLUETOOTH;
            } else if (networkCapabilities.hasTransport(0)) {
                bVar = p122i9.b.CELLULAR;
            } else if (networkCapabilities.hasTransport(3)) {
                bVar = p122i9.b.ETHERNET;
            } else if (networkCapabilities.hasTransport(1)) {
                bVar = p122i9.b.WIFI;
            } else if (networkCapabilities.hasTransport(4)) {
                bVar = p122i9.b.VPN;
            }
            if (network != null) {
                try {
                    networkInfo = c().getNetworkInfo(network);
                } catch (SecurityException unused) {
                    networkInfo = null;
                }
            } else {
                networkInfo = null;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                z10 = !networkCapabilities.hasCapability(21);
            } else {
                z10 = (network == null || networkInfo == null || networkInfo.getDetailedState().equals(NetworkInfo.DetailedState.CONNECTED)) ? false : true;
            }
            boolean z12 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && !z10;
            if (!networkCapabilities.hasTransport(4)) {
                z11 = z12;
            } else if (z12 && networkCapabilities.getLinkDownstreamBandwidthKbps() != 0) {
                z11 = true;
            }
            if (network != null && bVar == p122i9.b.CELLULAR && z11) {
                aVarB = p122i9.a.b(networkInfo);
            }
        } else {
            bVar = p122i9.b.NONE;
        }
        k(bVar, aVarB, z11);
    }
}
