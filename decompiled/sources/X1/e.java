package X1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BroadcastReceiver f9305f;

    public static final class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            q.g(context, "context");
            q.g(intent, "intent");
            e.this.k(intent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, p003a2.b taskExecutor) {
        super(context, taskExecutor);
        q.g(context, "context");
        q.g(taskExecutor, "taskExecutor");
        this.f9305f = new a();
    }

    @Override // X1.h
    public void h() {
        T1.k.e().a(f.f9307a, getClass().getSimpleName() + ": registering receiver");
        d().registerReceiver(this.f9305f, j());
    }

    @Override // X1.h
    public void i() {
        T1.k.e().a(f.f9307a, getClass().getSimpleName() + ": unregistering receiver");
        d().unregisterReceiver(this.f9305f);
    }

    public abstract IntentFilter j();

    public abstract void k(Intent intent);
}
