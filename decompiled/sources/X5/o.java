package X5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import io.sentry.rrweb.RRWebVideoEvent;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f9496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f9497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f9498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f9499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f9500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Method f9501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Method f9502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Method f9503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Method f9504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Boolean f9505j;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class cls = Integer.TYPE;
        f9496a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f9497b = method;
        if (j.c()) {
            try {
                method2 = WorkSource.class.getMethod("add", cls, String.class);
            } catch (Exception unused2) {
                method2 = null;
            }
        } else {
            method2 = null;
        }
        f9498c = method2;
        try {
            method3 = WorkSource.class.getMethod(RRWebVideoEvent.JsonKeys.SIZE, new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f9499d = method3;
        try {
            method4 = WorkSource.class.getMethod(com.amazon.a.a.o.b.au, cls);
        } catch (Exception unused4) {
            method4 = null;
        }
        f9500e = method4;
        if (j.c()) {
            try {
                method5 = WorkSource.class.getMethod("getName", cls);
            } catch (Exception unused5) {
                method5 = null;
            }
        } else {
            method5 = null;
        }
        f9501f = method5;
        if (j.i()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception e10) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e10);
                method6 = null;
            }
        } else {
            method6 = null;
        }
        f9502g = method6;
        if (j.i()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e11) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e11);
                method7 = null;
            }
        } else {
            method7 = null;
        }
        f9503h = method7;
        if (j.i()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", new Class[0]);
                try {
                    method8.setAccessible(true);
                } catch (Exception unused6) {
                }
            } catch (Exception unused7) {
                method8 = null;
            }
        } else {
            method8 = null;
        }
        f9504i = method8;
        f9505j = null;
    }

    public static void a(WorkSource workSource, int i10, String str) {
        Method method = f9498c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i10), str);
                return;
            } catch (Exception e10) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                return;
            }
        }
        Method method2 = f9497b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i10));
            } catch (Exception e11) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
            }
        }
    }

    public static WorkSource b(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoB = Z5.d.a(context).b(str, 0);
                if (applicationInfoB == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i10 = applicationInfoB.uid;
                WorkSource workSource = new WorkSource();
                a(workSource, i10, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static synchronized boolean c(Context context) {
        Boolean bool = f9505j;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        boolean z10 = androidx.core.content.c.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
        f9505j = Boolean.valueOf(z10);
        return z10;
    }
}
