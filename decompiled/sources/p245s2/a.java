package p245s2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.content.c;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f35565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f35566b;

    public a(Context context) {
        q.g(context, "context");
        this.f35565a = b.f35567P.a();
        Context applicationContext = context.getApplicationContext();
        q.f(applicationContext, "getApplicationContext(...)");
        this.f35566b = applicationContext;
    }

    public final void a() {
        this.f35565a = b.f35567P.a();
        try {
            this.f35566b.unregisterReceiver(this);
        } catch (Exception unused) {
        }
    }

    public final void b(b listener) {
        q.g(listener, "listener");
        this.f35565a = listener;
        c.k(this.f35566b, this, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"), 4);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !q.b("android.media.AUDIO_BECOMING_NOISY", intent.getAction())) {
            return;
        }
        this.f35565a.k();
    }
}
