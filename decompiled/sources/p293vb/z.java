package p293vb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36903b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36904a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ z(int i10) {
        this.f36904a = i10;
    }

    public static final /* synthetic */ z a(int i10) {
        return new z(i10);
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof z) && i10 == ((z) obj).g();
    }

    public static int e(int i10) {
        return Integer.hashCode(i10);
    }

    public static String f(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return J.a(g(), ((z) obj).g());
    }

    public boolean equals(Object obj) {
        return c(this.f36904a, obj);
    }

    public final /* synthetic */ int g() {
        return this.f36904a;
    }

    public int hashCode() {
        return e(this.f36904a);
    }

    public String toString() {
        return f(this.f36904a);
    }

    public static int b(int i10) {
        return i10;
    }
}
