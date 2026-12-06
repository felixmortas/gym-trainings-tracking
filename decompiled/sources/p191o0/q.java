package p191o0;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f33185b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f33186c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f33184a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f33187d = a.f33188a;

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f33188a = new C0600a();

        /* JADX INFO: renamed from: o0.q$a$a, reason: collision with other inner class name */
        class C0600a implements a {
            C0600a() {
            }

            @Override // o0.q.a
            public void a(String str, String str2, Throwable th) {
                Log.d(str, q.a(str2, th));
            }

            @Override // o0.q.a
            public void b(String str, String str2, Throwable th) {
                Log.w(str, q.a(str2, th));
            }

            @Override // o0.q.a
            public void c(String str, String str2, Throwable th) {
                Log.i(str, q.a(str2, th));
            }

            @Override // o0.q.a
            public void e(String str, String str2, Throwable th) {
                Log.e(str, q.a(str2, th));
            }
        }

        void a(String str, String str2, Throwable th);

        void b(String str, String str2, Throwable th);

        void c(String str, String str2, Throwable th);

        void e(String str, String str2, Throwable th);
    }

    public static String a(String str, Throwable th) {
        String strE = e(th);
        if (TextUtils.isEmpty(strE)) {
            return str;
        }
        return str + "\n  " + strE.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\n  ") + '\n';
    }

    public static void b(String str, String str2) {
        synchronized (f33184a) {
            try {
                if (f33185b == 0) {
                    f33187d.a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(String str, String str2) {
        synchronized (f33184a) {
            try {
                if (f33185b <= 3) {
                    f33187d.e(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2, Throwable th) {
        synchronized (f33184a) {
            try {
                if (f33185b <= 3) {
                    f33187d.e(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String e(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f33184a) {
            try {
                if (g(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f33186c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void f(String str, String str2) {
        synchronized (f33184a) {
            try {
                if (f33185b <= 1) {
                    f33187d.c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void h(String str, String str2) {
        synchronized (f33184a) {
            try {
                if (f33185b <= 2) {
                    f33187d.b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(String str, String str2, Throwable th) {
        synchronized (f33184a) {
            try {
                if (f33185b <= 2) {
                    f33187d.b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
