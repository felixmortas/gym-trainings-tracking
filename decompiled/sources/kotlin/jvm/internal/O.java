package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class O {
    public static Collection a(Object obj) {
        if ((obj instanceof Kb.a) && !(obj instanceof Kb.b)) {
            p(obj, "kotlin.collections.MutableCollection");
        }
        return f(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof Kb.a) && !(obj instanceof Kb.c)) {
            p(obj, "kotlin.collections.MutableIterable");
        }
        return g(obj);
    }

    public static List c(Object obj) {
        if ((obj instanceof Kb.a) && !(obj instanceof Kb.d)) {
            p(obj, "kotlin.collections.MutableList");
        }
        return h(obj);
    }

    public static Map d(Object obj) {
        if ((obj instanceof Kb.a) && !(obj instanceof Kb.e)) {
            p(obj, "kotlin.collections.MutableMap");
        }
        return i(obj);
    }

    public static Object e(Object obj, int i10) {
        if (obj != null && !k(obj, i10)) {
            p(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Collection f(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw o(e10);
        }
    }

    public static Iterable g(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw o(e10);
        }
    }

    public static List h(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw o(e10);
        }
    }

    public static Map i(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw o(e10);
        }
    }

    public static int j(Object obj) {
        if (obj instanceof InterfaceC2190l) {
            return ((InterfaceC2190l) obj).getArity();
        }
        if (obj instanceof Function0) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof Jb.n) {
            return 3;
        }
        if (obj instanceof Jb.o) {
            return 4;
        }
        if (obj instanceof Jb.q) {
            return 6;
        }
        return obj instanceof Jb.s ? 8 : -1;
    }

    public static boolean k(Object obj, int i10) {
        return (obj instanceof Function) && j(obj) == i10;
    }

    public static boolean l(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof Kb.a) || (obj instanceof Kb.e);
        }
        return false;
    }

    public static boolean m(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof Kb.a) || (obj instanceof Kb.e.a);
        }
        return false;
    }

    private static Throwable n(Throwable th) {
        return q.n(th, O.class.getName());
    }

    public static ClassCastException o(ClassCastException classCastException) {
        throw ((ClassCastException) n(classCastException));
    }

    public static void p(Object obj, String str) {
        q((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void q(String str) {
        throw o(new ClassCastException(str));
    }
}
