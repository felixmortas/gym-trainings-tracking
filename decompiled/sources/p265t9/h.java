package p265t9;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.statusbar.StatusBarModule;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;
import p213p9.a;
import p293vb.r;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f36022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Method f36023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Method f36024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f36025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Method f36026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Method f36027f;

    public h(ReactApplicationContext reactContext) {
        Object objB;
        Object objB2;
        Class cls = Boolean.TYPE;
        q.g(reactContext, "reactContext");
        try {
            StatusBarModule.Companion companion = StatusBarModule.Companion;
            this.f36022a = StatusBarModule.class.getConstructor(ReactApplicationContext.class).newInstance(reactContext);
            this.f36023b = StatusBarModule.class.getMethod("setHidden", cls);
            this.f36026e = StatusBarModule.class.getMethod("setStyle", String.class);
            this.f36027f = StatusBarModule.class.getMethod("getConstants", new Class[0]);
            try {
                r.a aVar = r.f36884b;
                objB = r.b(StatusBarModule.class.getMethod("setColor", Double.TYPE, cls));
            } catch (Throwable th) {
                r.a aVar2 = r.f36884b;
                objB = r.b(s.a(th));
            }
            Object obj = null;
            this.f36024c = (Method) (r.g(objB) ? null : objB);
            try {
                objB2 = r.b(StatusBarModule.class.getMethod("setTranslucent", cls));
            } catch (Throwable th2) {
                r.a aVar3 = r.f36884b;
                objB2 = r.b(s.a(th2));
            }
            if (!r.g(objB2)) {
                obj = objB2;
            }
            this.f36025d = (Method) obj;
        } catch (Exception e10) {
            a.f34551a.c(i.f36028a, "Failed to initialize StatusBarModule via reflection", e10);
        }
    }

    public final Map a() {
        try {
            Method method = this.f36027f;
            Object objInvoke = method != null ? method.invoke(this.f36022a, new Object[0]) : null;
            if (O.l(objInvoke)) {
                return (Map) objInvoke;
            }
            return null;
        } catch (Exception e10) {
            a.f34551a.c(i.f36028a, "Error invoking StatusBarModule.getConstants method", e10);
            return null;
        }
    }

    public final void b(double d10, boolean z10) {
        try {
            Method method = this.f36024c;
            if (method != null) {
                method.invoke(this.f36022a, Double.valueOf(d10), Boolean.valueOf(z10));
            }
        } catch (Exception e10) {
            a.f34551a.c(i.f36028a, "Error invoking StatusBarModule.setColor method", e10);
        }
    }

    public final void c(String style) {
        q.g(style, "style");
        try {
            Method method = this.f36026e;
            if (method != null) {
                method.invoke(this.f36022a, style);
            }
        } catch (Exception e10) {
            a.f34551a.c(i.f36028a, "Error invoking StatusBarModule.setStyle method", e10);
        }
    }

    public final void d(boolean z10) {
        try {
            Method method = this.f36025d;
            if (method != null) {
                method.invoke(this.f36022a, Boolean.valueOf(z10));
            }
        } catch (Exception e10) {
            a.f34551a.c(i.f36028a, "Error invoking StatusBarModule.setTranslucent method", e10);
        }
    }
}
