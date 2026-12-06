package p074f3;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f28013a = new u();

    public enum a {
        NONE("none"),
        V1("Android-GPBL-V1"),
        V2_V4("Android-GPBL-V2-V4"),
        V5_V7("Android-GPBL-V5-V7");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28019a;

        a(String str) {
            this.f28019a = str;
        }

        public final String b() {
            return this.f28019a;
        }
    }

    public enum b {
        INAPP("inapp"),
        SUBS("subs");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28023a;

        b(String str) {
            this.f28023a = str;
        }

        public final String b() {
            return this.f28023a;
        }
    }

    private u() {
    }

    public static final Class a(String className) {
        if (A4.a.c(u.class)) {
            return null;
        }
        try {
            q.g(className, "className");
            try {
                return Class.forName(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, u.class);
            return null;
        }
    }

    public static final Class b(Context context, String className) {
        if (A4.a.c(u.class)) {
            return null;
        }
        try {
            q.g(context, "context");
            q.g(className, "className");
            try {
                return context.getClassLoader().loadClass(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, u.class);
            return null;
        }
    }

    public static final Method c(Class clazz, String methodName, Class... args) {
        if (A4.a.c(u.class)) {
            return null;
        }
        try {
            q.g(clazz, "clazz");
            q.g(methodName, "methodName");
            q.g(args, "args");
            try {
                return clazz.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, u.class);
            return null;
        }
    }

    public static final Method d(Class clazz, String methodName, Class... args) {
        if (A4.a.c(u.class)) {
            return null;
        }
        try {
            q.g(clazz, "clazz");
            q.g(methodName, "methodName");
            q.g(args, "args");
            try {
                return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, u.class);
            return null;
        }
    }

    public static final Object e(Class clazz, Method method, Object obj, Object... args) {
        if (A4.a.c(u.class)) {
            return null;
        }
        try {
            q.g(clazz, "clazz");
            q.g(method, "method");
            q.g(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, u.class);
            return null;
        }
    }
}
