package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: classes.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f15106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15108d;

    public y0(Context context) {
        this.f15105a = context.getApplicationContext();
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f15106b;
        if (wifiLock == null) {
            return;
        }
        if (this.f15107c && this.f15108d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z10) {
        if (z10 && this.f15106b == null) {
            WifiManager wifiManager = (WifiManager) this.f15105a.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                p191o0.q.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f15106b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f15107c = z10;
        c();
    }

    public void b(boolean z10) {
        this.f15108d = z10;
        c();
    }
}
