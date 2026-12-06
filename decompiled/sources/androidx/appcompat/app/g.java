package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.q0;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static v.a f10780a = new v.a(new v.b());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f10781b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static I.h f10782c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static I.h f10783d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f10784e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f10785f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p242s.b f10786g = new p242s.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f10787h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f10788i = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    g() {
    }

    static void G(g gVar) {
        synchronized (f10787h) {
            H(gVar);
        }
    }

    private static void H(g gVar) {
        synchronized (f10787h) {
            try {
                Iterator it = f10786g.iterator();
                while (it.hasNext()) {
                    g gVar2 = (g) ((WeakReference) it.next()).get();
                    if (gVar2 == gVar || gVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void J(boolean z10) {
        q0.c(z10);
    }

    public static void N(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f10781b != i10) {
            f10781b = i10;
            g();
        }
    }

    static void T(final Context context) {
        if (x(context)) {
            if (I.a.c()) {
                if (f10785f) {
                    return;
                }
                f10780a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.c(context);
                    }
                });
                return;
            }
            synchronized (f10788i) {
                try {
                    I.h hVar = f10782c;
                    if (hVar == null) {
                        if (f10783d == null) {
                            f10783d = I.h.b(v.b(context));
                        }
                        if (f10783d.f()) {
                        } else {
                            f10782c = f10783d;
                        }
                    } else if (!hVar.equals(f10783d)) {
                        I.h hVar2 = f10782c;
                        f10783d = hVar2;
                        v.a(context, hVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        v.c(context);
        f10785f = true;
    }

    static void d(g gVar) {
        synchronized (f10787h) {
            H(gVar);
            f10786g.add(new WeakReference(gVar));
        }
    }

    private static void g() {
        synchronized (f10787h) {
            try {
                Iterator it = f10786g.iterator();
                while (it.hasNext()) {
                    g gVar = (g) ((WeakReference) it.next()).get();
                    if (gVar != null) {
                        gVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g j(Activity activity, e eVar) {
        return new h(activity, eVar);
    }

    public static g k(Dialog dialog, e eVar) {
        return new h(dialog, eVar);
    }

    public static I.h m() {
        if (I.a.c()) {
            Object objR = r();
            if (objR != null) {
                return I.h.i(b.a(objR));
            }
        } else {
            I.h hVar = f10782c;
            if (hVar != null) {
                return hVar;
            }
        }
        return I.h.e();
    }

    public static int o() {
        return f10781b;
    }

    static Object r() {
        Context contextN;
        Iterator it = f10786g.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((WeakReference) it.next()).get();
            if (gVar != null && (contextN = gVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static I.h t() {
        return f10782c;
    }

    static boolean x(Context context) {
        if (f10784e == null) {
            try {
                Bundle bundle = t.a(context).metaData;
                if (bundle != null) {
                    f10784e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f10784e = Boolean.FALSE;
            }
        }
        return f10784e.booleanValue();
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public abstract boolean I(int i10);

    public abstract void K(int i10);

    public abstract void L(View view);

    public abstract void M(View view, ViewGroup.LayoutParams layoutParams);

    public void O(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void P(Toolbar toolbar);

    public abstract void Q(int i10);

    public abstract void R(CharSequence charSequence);

    public abstract androidx.appcompat.view.b S(androidx.appcompat.view.b.a aVar);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f();

    public void h(Context context) {
    }

    public Context i(Context context) {
        h(context);
        return context;
    }

    public abstract View l(int i10);

    public abstract Context n();

    public abstract InterfaceC1069b p();

    public abstract int q();

    public abstract MenuInflater s();

    public abstract AbstractC1068a u();

    public abstract void v();

    public abstract void w();

    public abstract void y(Configuration configuration);

    public abstract void z(Bundle bundle);
}
