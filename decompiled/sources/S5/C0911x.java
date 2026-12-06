package S5;

import android.os.Bundle;

/* JADX INFO: renamed from: S5.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0911x implements Q5.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0911x f7242b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7243a;

    /* JADX INFO: renamed from: S5.x$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7244a;

        /* synthetic */ a(B b10) {
        }

        public C0911x a() {
            return new C0911x(this.f7244a, null);
        }
    }

    /* synthetic */ C0911x(String str, C c10) {
        this.f7243a = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f7243a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0911x) {
            return AbstractC0903o.a(this.f7243a, ((C0911x) obj).f7243a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0903o.b(this.f7243a);
    }
}
