package L3;

import android.content.Context;
import io.sentry.Session;
import java.lang.reflect.InvocationTargetException;
import p089g4.C2015t;
import p089g4.C2016u;
import p089g4.x;
import p089g4.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f4488a = d.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f4489b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f4490c = false;

    public static C2015t a() {
        return b().j();
    }

    public static x b() {
        return x.l();
    }

    public static boolean c() {
        return f4490c;
    }

    public static void d(Context context) {
        e(context, null, null);
    }

    public static void e(Context context, C2016u c2016u, b bVar) {
        f(context, c2016u, bVar, true);
    }

    public static void f(Context context, C2016u c2016u, b bVar, boolean z10) {
        if (p221q4.b.d()) {
            p221q4.b.a("Fresco#initialize");
        }
        if (f4490c) {
            p298w3.a.E(f4488a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            f4490c = true;
        }
        y.b(z10);
        if (!T4.a.c()) {
            if (p221q4.b.d()) {
                p221q4.b.a("Fresco.initialize->SoLoader.init");
            }
            try {
                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod(Session.JsonKeys.INIT, Context.class).invoke(null, context);
            } catch (IllegalAccessException unused) {
                T4.a.b(new T4.c());
            } catch (InvocationTargetException unused2) {
                T4.a.b(new T4.c());
            } catch (ClassNotFoundException unused3) {
                T4.a.b(new T4.c());
            } catch (NoSuchMethodException unused4) {
                T4.a.b(new T4.c());
            } finally {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (c2016u == null) {
            x.q(applicationContext);
        } else {
            x.r(c2016u);
        }
        g(applicationContext, bVar);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    private static void g(Context context, b bVar) {
        if (p221q4.b.d()) {
            p221q4.b.a("Fresco.initializeDrawee");
        }
        g gVar = new g(context, bVar);
        f4489b = gVar;
        com.facebook.drawee.view.e.c(gVar);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    public static f h() {
        return f4489b.get();
    }
}
