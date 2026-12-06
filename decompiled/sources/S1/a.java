package S1;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements S1.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f6791c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6793b;

    /* JADX INFO: renamed from: S1.a$a, reason: collision with other inner class name */
    private static class C0143a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Set f6794a = new HashSet(Arrays.asList(s.d().a()));
    }

    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return true;
        }
    }

    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return true;
        }
    }

    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return false;
        }
    }

    public static class e extends a {
        e(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // S1.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.f6792a = str;
        this.f6793b = str2;
        f6791c.add(this);
    }

    public static Set e() {
        return Collections.unmodifiableSet(f6791c);
    }

    @Override // S1.h
    public boolean a() {
        return c() || d();
    }

    @Override // S1.h
    public String b() {
        return this.f6792a;
    }

    public abstract boolean c();

    public boolean d() {
        return Ec.a.b(C0143a.f6794a, this.f6793b);
    }
}
