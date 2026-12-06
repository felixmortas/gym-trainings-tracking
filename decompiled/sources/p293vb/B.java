package p293vb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class B implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36848b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36849a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ B(long j10) {
        this.f36849a = j10;
    }

    public static final /* synthetic */ B a(long j10) {
        return new B(j10);
    }

    public static boolean c(long j10, Object obj) {
        return (obj instanceof B) && j10 == ((B) obj).g();
    }

    public static int e(long j10) {
        return Long.hashCode(j10);
    }

    public static String f(long j10) {
        return J.c(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return J.b(g(), ((B) obj).g());
    }

    public boolean equals(Object obj) {
        return c(this.f36849a, obj);
    }

    public final /* synthetic */ long g() {
        return this.f36849a;
    }

    public int hashCode() {
        return e(this.f36849a);
    }

    public String toString() {
        return f(this.f36849a);
    }

    public static long b(long j10) {
        return j10;
    }
}
