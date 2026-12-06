package J1;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4127a = new f();

    private f() {
    }

    public static final List a(Cursor cursor) {
        q.g(cursor, "cursor");
        List<Uri> notificationUris = cursor.getNotificationUris();
        q.d(notificationUris);
        return notificationUris;
    }

    public static final void b(Cursor cursor, ContentResolver cr, List uris) {
        q.g(cursor, "cursor");
        q.g(cr, "cr");
        q.g(uris, "uris");
        cursor.setNotificationUris(cr, uris);
    }
}
