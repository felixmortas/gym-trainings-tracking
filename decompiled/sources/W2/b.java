package W2;

import android.app.Activity;
import com.facebook.M;
import kotlin.jvm.internal.q;
import p286v4.A;
import p286v4.C2299b;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8887a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8888b = b.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f8889c;

    private b() {
    }

    public static final void b() {
        try {
            if (A4.a.c(b.class)) {
                return;
            }
            try {
                M.u().execute(new Runnable() { // from class: W2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c();
                    }
                });
            } catch (Exception e10) {
                Y.k0(f8888b, e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, b.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        if (A4.a.c(b.class)) {
            return;
        }
        try {
            if (C2299b.f36532f.h(M.m())) {
                return;
            }
            f8887a.e();
            f8889c = true;
        } catch (Throwable th) {
            A4.a.b(th, b.class);
        }
    }

    public static final void d(Activity activity) {
        if (A4.a.c(b.class)) {
            return;
        }
        try {
            q.g(activity, "activity");
            try {
                if (f8889c && !d.f8891d.c().isEmpty()) {
                    f.f8898e.e(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            A4.a.b(th, b.class);
        }
    }

    private final void e() {
        String strQ;
        if (A4.a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null || (strQ = c2319wV.q()) == null) {
                return;
            }
            d.f8891d.d(strQ);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
