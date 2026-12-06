package Z5;

import X5.j;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f10107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f10108b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f10107a;
        if (context2 != null && (bool = f10108b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f10108b = null;
        if (j.h()) {
            f10108b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f10108b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f10108b = Boolean.FALSE;
            }
        }
        f10107a = applicationContext;
        return f10108b.booleanValue();
    }
}
