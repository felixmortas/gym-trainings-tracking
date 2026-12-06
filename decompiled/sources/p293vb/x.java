package p293vb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36898b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f36899a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ x(byte b10) {
        this.f36899a = b10;
    }

    public static final /* synthetic */ x a(byte b10) {
        return new x(b10);
    }

    public static boolean c(byte b10, Object obj) {
        return (obj instanceof x) && b10 == ((x) obj).g();
    }

    public static int e(byte b10) {
        return Byte.hashCode(b10);
    }

    public static String f(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return q.i(g() & 255, ((x) obj).g() & 255);
    }

    public boolean equals(Object obj) {
        return c(this.f36899a, obj);
    }

    public final /* synthetic */ byte g() {
        return this.f36899a;
    }

    public int hashCode() {
        return e(this.f36899a);
    }

    public String toString() {
        return f(this.f36899a);
    }

    public static byte b(byte b10) {
        return b10;
    }
}
