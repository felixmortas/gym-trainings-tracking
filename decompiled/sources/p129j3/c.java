package p129j3;

import A4.a;
import V2.C1001e;
import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.M;
import java.util.Set;
import kotlin.jvm.internal.q;
import p286v4.Y;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30495a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f30496b = U.i("fb_mobile_purchase", "StartTrial", "Subscribe");

    private c() {
    }

    private final boolean c(C1001e c1001e) {
        if (a.c(this)) {
            return false;
        }
        try {
            return !c1001e.h() || (c1001e.h() && f30496b.contains(c1001e.f()));
        } catch (Throwable th) {
            a.b(th, this);
            return false;
        }
    }

    public static final boolean d() {
        if (a.c(c.class)) {
            return false;
        }
        try {
            return (M.B(M.m()) || Y.b0() || !e.b()) ? false : true;
        } catch (Throwable th) {
            a.b(th, c.class);
            return false;
        }
    }

    public static final void e(final String applicationId, final C1001e event) {
        if (a.c(c.class)) {
            return;
        }
        try {
            q.g(applicationId, "applicationId");
            q.g(event, "event");
            if (f30495a.c(event)) {
                M.u().execute(new Runnable() { // from class: j3.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.f(applicationId, event);
                    }
                });
            }
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(String applicationId, C1001e event) {
        if (a.c(c.class)) {
            return;
        }
        try {
            q.g(applicationId, "$applicationId");
            q.g(event, "$event");
            e.c(applicationId, AbstractC2399p.e(event));
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }

    public static final void g(final String str, final String str2) {
        if (a.c(c.class)) {
            return;
        }
        try {
            final Context contextM = M.m();
            if (contextM == null || str == null || str2 == null) {
                return;
            }
            M.u().execute(new Runnable() { // from class: j3.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.h(contextM, str2, str);
                }
            });
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Context context, String str, String str2) {
        if (a.c(c.class)) {
            return;
        }
        try {
            q.g(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String str3 = str2 + "pingForOnDevice";
            if (sharedPreferences.getLong(str3, 0L) == 0) {
                e.e(str2);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str3, System.currentTimeMillis());
                editorEdit.apply();
            }
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }
}
