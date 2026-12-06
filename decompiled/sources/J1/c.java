package J1;

import android.app.ActivityManager;
import android.database.Cursor;
import android.net.Uri;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f4124a = new c();

    private c() {
    }

    public static final Uri a(Cursor cursor) {
        q.g(cursor, "cursor");
        Uri notificationUri = cursor.getNotificationUri();
        q.f(notificationUri, "cursor.notificationUri");
        return notificationUri;
    }

    public static final boolean b(ActivityManager activityManager) {
        q.g(activityManager, "activityManager");
        return activityManager.isLowRamDevice();
    }
}
