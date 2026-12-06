package p285v3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f36421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0639a f36422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0639a f36423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f36424d;

        /* JADX INFO: renamed from: v3.i$a$a, reason: collision with other inner class name */
        private static final class C0639a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f36425a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f36426b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0639a f36427c;

            private C0639a() {
            }
        }

        private C0639a d() {
            C0639a c0639a = new C0639a();
            this.f36423c.f36427c = c0639a;
            this.f36423c = c0639a;
            return c0639a;
        }

        private a e(String str, Object obj) {
            C0639a c0639aD = d();
            c0639aD.f36426b = obj;
            c0639aD.f36425a = (String) k.g(str);
            return this;
        }

        public a a(String str, int i10) {
            return e(str, String.valueOf(i10));
        }

        public a b(String str, Object obj) {
            return e(str, obj);
        }

        public a c(String str, boolean z10) {
            return e(str, String.valueOf(z10));
        }

        public String toString() {
            boolean z10 = this.f36424d;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f36421a);
            sb2.append('{');
            String str = "";
            for (C0639a c0639a = this.f36422b.f36427c; c0639a != null; c0639a = c0639a.f36427c) {
                Object obj = c0639a.f36426b;
                if (!z10 || obj != null) {
                    sb2.append(str);
                    String str2 = c0639a.f36425a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private a(String str) {
            C0639a c0639a = new C0639a();
            this.f36422b = c0639a;
            this.f36423c = c0639a;
            this.f36424d = false;
            this.f36421a = (String) k.g(str);
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static a b(Object obj) {
        return new a(obj.getClass().getSimpleName());
    }
}
