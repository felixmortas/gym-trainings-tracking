package p245s2;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.brentvatne.exoplayer.X;
import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f35570c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X f35571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThemedReactContext f35572b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(X view, ThemedReactContext context) {
        q.g(view, "view");
        q.g(context, "context");
        this.f35571a = view;
        this.f35572b = context;
    }

    public final PendingIntent a(boolean z10) {
        int i10 = z10 ? 1 : 2;
        Intent intentPutExtra = new Intent("rnv_media_control").putExtra("rnv_control_type", z10 ? 1 : 2);
        q.f(intentPutExtra, "putExtra(...)");
        intentPutExtra.setPackage(this.f35572b.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f35572b, i10, intentPutExtra, 201326592);
        q.f(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void b() {
        try {
            this.f35572b.unregisterReceiver(this);
        } catch (Exception unused) {
        }
    }

    public final void c() {
        androidx.core.content.c.k(this.f35572b, this, new IntentFilter("rnv_media_control"), 4);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && q.b(intent.getAction(), "rnv_media_control")) {
            int intExtra = intent.getIntExtra("rnv_control_type", 0);
            if (intExtra == 1) {
                this.f35571a.setPausedModifier(false);
            } else {
                if (intExtra != 2) {
                    return;
                }
                this.f35571a.setPausedModifier(true);
            }
        }
    }
}
