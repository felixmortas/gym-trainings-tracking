package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1214a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RunnableC0267a f14450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14451c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$a, reason: collision with other inner class name */
    private final class RunnableC0267a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f14452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f14453b;

        public RunnableC0267a(Handler handler, b bVar) {
            this.f14453b = handler;
            this.f14452a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f14453b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1214a.this.f14451c) {
                this.f14452a.k();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$b */
    public interface b {
        void k();
    }

    public C1214a(Context context, Handler handler, b bVar) {
        this.f14449a = context.getApplicationContext();
        this.f14450b = new RunnableC0267a(handler, bVar);
    }

    public void b(boolean z10) {
        if (z10 && !this.f14451c) {
            this.f14449a.registerReceiver(this.f14450b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f14451c = true;
        } else {
            if (z10 || !this.f14451c) {
                return;
            }
            this.f14449a.unregisterReceiver(this.f14450b);
            this.f14451c = false;
        }
    }
}
