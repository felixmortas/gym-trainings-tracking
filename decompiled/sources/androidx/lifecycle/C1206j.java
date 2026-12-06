package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.lifecycle.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1206j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1206j f14145a = new C1206j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f14146b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: androidx.lifecycle.j$a */
    public static final class a extends AbstractC1200d {
        @Override // androidx.lifecycle.AbstractC1200d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.q.g(activity, "activity");
            y.f14164b.c(activity);
        }
    }

    private C1206j() {
    }

    public static final void a(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        if (f14146b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.q.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
