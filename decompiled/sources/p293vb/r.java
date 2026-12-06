package p293vb;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36884b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f36885a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f36886a;

        public b(Throwable exception) {
            q.g(exception, "exception");
            this.f36886a = exception;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && q.b(this.f36886a, ((b) obj).f36886a);
        }

        public int hashCode() {
            return this.f36886a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f36886a + ')';
        }
    }

    private /* synthetic */ r(Object obj) {
        this.f36885a = obj;
    }

    public static final /* synthetic */ r a(Object obj) {
        return new r(obj);
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof r) && q.b(obj, ((r) obj2).j());
    }

    public static final boolean d(Object obj, Object obj2) {
        return q.b(obj, obj2);
    }

    public static final Throwable e(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f36886a;
        }
        return null;
    }

    public static int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean g(Object obj) {
        return obj instanceof b;
    }

    public static final boolean h(Object obj) {
        return !(obj instanceof b);
    }

    public static String i(Object obj) {
        if (obj instanceof b) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f36885a, obj);
    }

    public int hashCode() {
        return f(this.f36885a);
    }

    public final /* synthetic */ Object j() {
        return this.f36885a;
    }

    public String toString() {
        return i(this.f36885a);
    }

    public static Object b(Object obj) {
        return obj;
    }
}
