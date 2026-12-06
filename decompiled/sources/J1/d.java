package J1;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f4125a = new d();

    private d() {
    }

    public static final File a(Context context) {
        q.g(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        q.f(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
