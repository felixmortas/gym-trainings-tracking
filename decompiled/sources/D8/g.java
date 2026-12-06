package D8;

import android.content.Context;
import com.onesignal.common.AndroidUtils;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f1616a = new g();

    private g() {
    }

    public final boolean a(Context context) {
        q.g(context, "context");
        return !q.b("DISABLE", AndroidUtils.f23642a.e(context, "com.onesignal.NotificationOpened.DEFAULT"));
    }

    public final boolean b(Context context) {
        q.g(context, "context");
        return AndroidUtils.f23642a.f(context, "com.onesignal.suppressLaunchURLs");
    }
}
