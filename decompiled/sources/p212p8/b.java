package p212p8;

import android.content.Context;
import com.huawei.hms.location.LocationCallback;
import com.onesignal.common.AndroidUtils;
import kotlin.jvm.internal.q;
import p145k6.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f34550a = new b();

    private b() {
    }

    public final boolean a() {
        try {
            return AndroidUtils.f23642a.opaqueHasClass(c.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public final boolean b() {
        try {
            return AndroidUtils.f23642a.opaqueHasClass(LocationCallback.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public final boolean c(Context context) {
        q.g(context, "context");
        return androidx.core.content.c.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || androidx.core.content.c.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }
}
