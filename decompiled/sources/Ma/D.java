package Ma;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f4880a = b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Unsafe f4881a = b();

        private static Unsafe b() {
            try {
                Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                return (Unsafe) declaredField.get(null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    static int a(Class cls) {
        return a.f4881a.arrayBaseOffset(cls);
    }

    private static boolean b() {
        double d10 = d();
        if (!Boolean.parseBoolean(p053da.g.d("otel.java.experimental.exporter.unsafe.enabled", (d10 == -1.0d || d10 > 22.0d) ? "false" : com.amazon.a.a.o.b.af))) {
            return false;
        }
        try {
            Class.forName("sun.misc.Unsafe", false, D.class.getClassLoader());
            return a.f4881a != null;
        } catch (ClassNotFoundException unused) {
        }
    }

    static byte c(Object obj, long j10) {
        return a.f4881a.getByte(obj, j10);
    }

    private static double d() {
        String property = System.getProperty("java.specification.version");
        if (property == null) {
            return -1.0d;
        }
        try {
            return Double.parseDouble(property);
        } catch (NumberFormatException unused) {
            return -1.0d;
        }
    }

    static long e(Object obj, long j10) {
        return a.f4881a.getLong(obj, j10);
    }

    static Object f(Object obj, long j10) {
        return a.f4881a.getObject(obj, j10);
    }

    static boolean g() {
        return f4880a;
    }

    static long h(Field field) {
        return a.f4881a.objectFieldOffset(field);
    }
}
