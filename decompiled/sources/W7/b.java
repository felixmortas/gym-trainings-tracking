package W7;

import Gb.j;
import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9043a = new b();

    private b() {
    }

    public final void a(Context context) {
        File[] fileArrListFiles;
        q.g(context, "context");
        try {
            File file = new File(context.getDataDir(), "shared_prefs");
            File file2 = new File(file, "OneSignal.xml");
            if (file.exists() && file.isDirectory() && !file2.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file3 : fileArrListFiles) {
                    q.d(file3);
                    if (context.getSharedPreferences(j.q(file3), 0).contains("GT_PLAYER_ID")) {
                        file3.renameTo(file2);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.m(Z7.b.ERROR, "error attempting to fix obfuscated preference store", th);
        }
    }
}
