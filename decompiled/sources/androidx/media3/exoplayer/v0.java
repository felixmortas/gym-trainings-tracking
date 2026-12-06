package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f15089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f15090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f15091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f15092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15095h;

    public interface b {
        void E(int i10, boolean z10);

        void j(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = v0.this.f15089b;
            final v0 v0Var = v0.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.w0
                @Override // java.lang.Runnable
                public final void run() {
                    v0Var.i();
                }
            });
        }
    }

    public v0(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f15088a = applicationContext;
        this.f15089b = handler;
        this.f15090c = bVar;
        AudioManager audioManager = (AudioManager) AbstractC2240a.i((AudioManager) applicationContext.getSystemService("audio"));
        this.f15091d = audioManager;
        this.f15093f = 3;
        this.f15094g = f(audioManager, 3);
        this.f15095h = e(audioManager, this.f15093f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f15092e = cVar;
        } catch (RuntimeException e10) {
            p191o0.q.i("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    private static boolean e(AudioManager audioManager, int i10) {
        if (p191o0.N.f33109a >= 23) {
            return audioManager.isStreamMute(i10);
        }
        return f(audioManager, i10) == 0;
    }

    private static int f(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            p191o0.q.i("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.f15091d, this.f15093f);
        boolean zE = e(this.f15091d, this.f15093f);
        if (this.f15094g == iF && this.f15095h == zE) {
            return;
        }
        this.f15094g = iF;
        this.f15095h = zE;
        this.f15090c.E(iF, zE);
    }

    public int c() {
        return this.f15091d.getStreamMaxVolume(this.f15093f);
    }

    public int d() {
        if (p191o0.N.f33109a >= 28) {
            return this.f15091d.getStreamMinVolume(this.f15093f);
        }
        return 0;
    }

    public void g() {
        c cVar = this.f15092e;
        if (cVar != null) {
            try {
                this.f15088a.unregisterReceiver(cVar);
            } catch (RuntimeException e10) {
                p191o0.q.i("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f15092e = null;
        }
    }

    public void h(int i10) {
        if (this.f15093f == i10) {
            return;
        }
        this.f15093f = i10;
        i();
        this.f15090c.j(i10);
    }
}
