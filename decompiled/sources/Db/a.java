package Db;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: Db.a$a, reason: collision with other inner class name */
    private static final class C0033a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0033a f1622a = new C0033a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f1623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f1624c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            q.d(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (q.b(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    q.f(parameterTypes, "getParameterTypes(...)");
                    if (q.b(AbstractC2392i.c0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f1623b = method2;
            for (Method method3 : methods) {
                if (q.b(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f1624c = method;
        }

        private C0033a() {
        }
    }

    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        q.g(cause, "cause");
        q.g(exception, "exception");
        Method method = C0033a.f1623b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public Mb.c b() {
        return new Mb.b();
    }
}
