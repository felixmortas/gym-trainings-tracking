package J1;

import android.database.Cursor;
import android.os.Bundle;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f4126a = new e();

    private e() {
    }

    public static final void a(Cursor cursor, Bundle extras) {
        q.g(cursor, "cursor");
        q.g(extras, "extras");
        cursor.setExtras(extras);
    }
}
