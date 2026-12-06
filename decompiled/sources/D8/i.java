package D8;

import T1.v;
import android.content.Context;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f1619a = new i();

    private i() {
    }

    private final void b(Context context) {
        try {
            context.getApplicationContext();
            androidx.work.a aVarA = new androidx.work.a.b().a();
            q.d(aVarA);
            v.i(context, aVarA);
        } catch (IllegalStateException e10) {
            com.onesignal.debug.internal.logging.a.w("OSWorkManagerHelper initializing WorkManager failed: ", e10);
        }
    }

    public final synchronized v a(Context context) {
        v vVarH;
        q.g(context, "context");
        try {
            vVarH = v.h(context);
            q.d(vVarH);
        } catch (IllegalStateException e10) {
            com.onesignal.debug.internal.logging.a.w("OSWorkManagerHelper.getInstance failed, attempting to initialize: ", e10);
            b(context);
            vVarH = v.h(context);
            q.d(vVarH);
        }
        return vVarH;
    }
}
