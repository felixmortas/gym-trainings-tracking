package H5;

import L5.h;
import S5.AbstractC0903o;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q5.a f3454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q5.a f3455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Q5.a f3456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J5.a f3457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I5.a f3458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final K5.a f3459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Q5.a.g f3460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Q5.a.g f3461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Q5.a.AbstractC0132a f3462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Q5.a.AbstractC0132a f3463j;

    /* JADX INFO: renamed from: H5.a$a, reason: collision with other inner class name */
    public static class C0072a implements Q5.a.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0072a f3464d = new C0072a(new C0073a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3465a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f3467c;

        /* JADX INFO: renamed from: H5.a$a$a, reason: collision with other inner class name */
        public static class C0073a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected Boolean f3468a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected String f3469b;

            public C0073a() {
                this.f3468a = Boolean.FALSE;
            }

            public final C0073a a(String str) {
                this.f3469b = str;
                return this;
            }

            public C0073a(C0072a c0072a) {
                this.f3468a = Boolean.FALSE;
                C0072a.b(c0072a);
                this.f3468a = Boolean.valueOf(c0072a.f3466b);
                this.f3469b = c0072a.f3467c;
            }
        }

        public C0072a(C0073a c0073a) {
            this.f3466b = c0073a.f3468a.booleanValue();
            this.f3467c = c0073a.f3469b;
        }

        static /* bridge */ /* synthetic */ String b(C0072a c0072a) {
            String str = c0072a.f3465a;
            return null;
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putBoolean("force_save_dialog", this.f3466b);
            bundle.putString("log_session_id", this.f3467c);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0072a)) {
                return false;
            }
            C0072a c0072a = (C0072a) obj;
            String str = c0072a.f3465a;
            return AbstractC0903o.a(null, null) && this.f3466b == c0072a.f3466b && AbstractC0903o.a(this.f3467c, c0072a.f3467c);
        }

        public int hashCode() {
            return AbstractC0903o.b(null, Boolean.valueOf(this.f3466b), this.f3467c);
        }
    }

    static {
        Q5.a.g gVar = new Q5.a.g();
        f3460g = gVar;
        Q5.a.g gVar2 = new Q5.a.g();
        f3461h = gVar2;
        d dVar = new d();
        f3462i = dVar;
        e eVar = new e();
        f3463j = eVar;
        f3454a = b.f3470a;
        f3455b = new Q5.a("Auth.CREDENTIALS_API", dVar, gVar);
        f3456c = new Q5.a("Auth.GOOGLE_SIGN_IN_API", eVar, gVar2);
        f3457d = b.f3471b;
        f3458e = new p035c6.e();
        f3459f = new h();
    }
}
