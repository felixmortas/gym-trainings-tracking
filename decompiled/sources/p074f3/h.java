package p074f3;

import A4.a;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p088g3.e;
import p286v4.C2315s;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f27894a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f27895b = new AtomicBoolean(false);

    private h() {
    }

    private final void d(u.a aVar, String str) {
        if (a.c(this)) {
            return;
        }
        try {
            boolean zE = r.e();
            if (zE) {
                r.g();
            }
            if (aVar == u.a.V2_V4) {
                l.b bVar = l.f27903q;
                r.d(bVar.c(), bVar.e(), false, str, aVar, zE);
                r.d(bVar.f(), bVar.e(), true, str, aVar, zE);
                bVar.c().clear();
                bVar.f().clear();
            } else {
                o.a aVar2 = o.f27939N;
                r.d(aVar2.c(), aVar2.e(), false, str, aVar, zE);
                r.d(aVar2.f(), aVar2.e(), true, str, aVar, zE);
                aVar2.c().clear();
                aVar2.f().clear();
            }
            if (zE) {
                r.h();
            }
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final synchronized void e(final Context context, final u.a billingClientVersion) {
        if (a.c(h.class)) {
            return;
        }
        try {
            q.g(context, "context");
            q.g(billingClientVersion, "billingClientVersion");
            AtomicBoolean atomicBoolean = f27895b;
            if (atomicBoolean.get()) {
                return;
            }
            final J j10 = new J();
            u.a aVar = u.a.V2_V4;
            if (billingClientVersion == aVar) {
                j10.f30994a = l.f27903q.d(context);
            } else if (billingClientVersion == u.a.V5_V7) {
                j10.f30994a = o.f27939N.d(context);
            }
            if (j10.f30994a == null) {
                atomicBoolean.set(true);
                return;
            }
            if (!C2315s.g(C2315s.b.AndroidIAPSubscriptionAutoLogging) || (e.d() && billingClientVersion != aVar)) {
                ((i) j10.f30994a).a(u.b.INAPP, new Runnable() { // from class: f3.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.h(billingClientVersion, context);
                    }
                });
            } else {
                ((i) j10.f30994a).a(u.b.INAPP, new Runnable() { // from class: f3.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.f(j10, billingClientVersion, context);
                    }
                });
            }
        } catch (Throwable th) {
            a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(J billingClientWrapper, final u.a billingClientVersion, final Context context) {
        if (a.c(h.class)) {
            return;
        }
        try {
            q.g(billingClientWrapper, "$billingClientWrapper");
            q.g(billingClientVersion, "$billingClientVersion");
            q.g(context, "$context");
            ((i) billingClientWrapper.f30994a).a(u.b.SUBS, new Runnable() { // from class: f3.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.g(billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(u.a billingClientVersion, Context context) {
        if (a.c(h.class)) {
            return;
        }
        try {
            q.g(billingClientVersion, "$billingClientVersion");
            q.g(context, "$context");
            h hVar = f27894a;
            String packageName = context.getPackageName();
            q.f(packageName, "context.packageName");
            hVar.d(billingClientVersion, packageName);
        } catch (Throwable th) {
            a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(u.a billingClientVersion, Context context) {
        if (a.c(h.class)) {
            return;
        }
        try {
            q.g(billingClientVersion, "$billingClientVersion");
            q.g(context, "$context");
            h hVar = f27894a;
            String packageName = context.getPackageName();
            q.f(packageName, "context.packageName");
            hVar.d(billingClientVersion, packageName);
        } catch (Throwable th) {
            a.b(th, h.class);
        }
    }
}
