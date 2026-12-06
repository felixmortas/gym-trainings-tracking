package androidx.media3.exoplayer;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f15101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15103d;

    public x0(Context context) {
        this.f15100a = context.getApplicationContext();
    }

    private void c() {
        PowerManager.WakeLock wakeLock = this.f15101b;
        if (wakeLock == null) {
            return;
        }
        if (this.f15102c && this.f15103d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z10) {
        if (z10 && this.f15101b == null) {
            PowerManager powerManager = (PowerManager) this.f15100a.getSystemService("power");
            if (powerManager == null) {
                p191o0.q.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f15101b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f15102c = z10;
        c();
    }

    public void b(boolean z10) {
        this.f15103d = z10;
        c();
    }
}
