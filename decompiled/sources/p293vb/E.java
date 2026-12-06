package p293vb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class E implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36854b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f36855a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ E(short s10) {
        this.f36855a = s10;
    }

    public static final /* synthetic */ E a(short s10) {
        return new E(s10);
    }

    public static boolean c(short s10, Object obj) {
        return (obj instanceof E) && s10 == ((E) obj).g();
    }

    public static int e(short s10) {
        return Short.hashCode(s10);
    }

    public static String f(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return q.i(g() & 65535, ((E) obj).g() & 65535);
    }

    public boolean equals(Object obj) {
        return c(this.f36855a, obj);
    }

    public final /* synthetic */ short g() {
        return this.f36855a;
    }

    public int hashCode() {
        return e(this.f36855a);
    }

    public String toString() {
        return f(this.f36855a);
    }

    public static short b(short s10) {
        return s10;
    }
}
