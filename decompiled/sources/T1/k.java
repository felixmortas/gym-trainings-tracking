package T1;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f7590a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile k f7591b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7592c = 20;

    public static class a extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f7593d;

        public a(int i10) {
            super(i10);
            this.f7593d = i10;
        }

        @Override // T1.k
        public void a(String str, String str2) {
            if (this.f7593d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // T1.k
        public void b(String str, String str2, Throwable th) {
            if (this.f7593d <= 3) {
                Log.d(str, str2, th);
            }
        }

        @Override // T1.k
        public void c(String str, String str2) {
            if (this.f7593d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // T1.k
        public void d(String str, String str2, Throwable th) {
            if (this.f7593d <= 6) {
                Log.e(str, str2, th);
            }
        }

        @Override // T1.k
        public void f(String str, String str2) {
            if (this.f7593d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // T1.k
        public void g(String str, String str2, Throwable th) {
            if (this.f7593d <= 4) {
                Log.i(str, str2, th);
            }
        }

        @Override // T1.k
        public void j(String str, String str2) {
            if (this.f7593d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // T1.k
        public void k(String str, String str2) {
            if (this.f7593d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // T1.k
        public void l(String str, String str2, Throwable th) {
            if (this.f7593d <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public k(int i10) {
    }

    public static k e() {
        k kVar;
        synchronized (f7590a) {
            try {
                if (f7591b == null) {
                    f7591b = new a(3);
                }
                kVar = f7591b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    public static void h(k kVar) {
        synchronized (f7590a) {
            f7591b = kVar;
        }
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f7592c;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(String str, String str2);

    public abstract void b(String str, String str2, Throwable th);

    public abstract void c(String str, String str2);

    public abstract void d(String str, String str2, Throwable th);

    public abstract void f(String str, String str2);

    public abstract void g(String str, String str2, Throwable th);

    public abstract void j(String str, String str2);

    public abstract void k(String str, String str2);

    public abstract void l(String str, String str2, Throwable th);
}
