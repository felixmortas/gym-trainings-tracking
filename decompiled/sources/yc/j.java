package yc;

import java.lang.reflect.Method;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f38935d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f38936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f38937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f38938c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method = cls.getMethod(com.amazon.a.a.o.b.au, new Class[0]);
                method3 = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method = null;
                method2 = null;
                method3 = null;
            }
            return new j(method, method3, method2);
        }

        private a() {
        }
    }

    public j(Method method, Method method2, Method method3) {
        this.f38936a = method;
        this.f38937b = method2;
        this.f38938c = method3;
    }

    public final Object a(String closer) {
        q.g(closer, "closer");
        Method method = this.f38936a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, new Object[0]);
                Method method2 = this.f38937b;
                q.d(method2);
                method2.invoke(objInvoke, closer);
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean b(Object obj) {
        if (obj != null) {
            try {
                Method method = this.f38938c;
                q.d(method);
                method.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
