package I;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3503a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3507e;

    /* JADX INFO: renamed from: I.a$a, reason: collision with other inner class name */
    private static final class C0075a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0075a f3508a = new C0075a();

        private C0075a() {
        }

        public final int a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f3504b = i10 >= 30 ? C0075a.f3508a.a(30) : 0;
        f3505c = i10 >= 30 ? C0075a.f3508a.a(31) : 0;
        f3506d = i10 >= 30 ? C0075a.f3508a.a(33) : 0;
        f3507e = i10 >= 30 ? C0075a.f3508a.a(1000000) : 0;
    }

    private a() {
    }

    public static final boolean a(String codename, String buildCodename) {
        q.g(codename, "codename");
        q.g(buildCodename, "buildCodename");
        if (q.b("REL", buildCodename)) {
            return false;
        }
        Integer numB = b(buildCodename);
        Integer numB2 = b(codename);
        if (numB != null && numB2 != null) {
            return numB.intValue() >= numB2.intValue();
        }
        if (numB != null || numB2 != null) {
            return numB != null;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        q.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        q.f(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    private static final Integer b(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        q.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return q.b(upperCase, "BAKLAVA") ? 0 : null;
    }

    public static final boolean c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return true;
        }
        if (i10 < 32) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        q.f(CODENAME, "CODENAME");
        return a("Tiramisu", CODENAME);
    }
}
