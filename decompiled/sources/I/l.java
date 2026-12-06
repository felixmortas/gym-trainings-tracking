package I;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f3518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f3519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f3520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f3521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f3522e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f3518a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f3519b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f3520c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f3521d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f3522e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
