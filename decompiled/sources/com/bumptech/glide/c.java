package com.bumptech.glide;

import H2.A;
import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.AbstractActivityC1191u;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile c f18945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f18946l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2.k f18947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.d f18948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2.h f18949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f18950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B2.b f18951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.manager.n f18952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.c f18953g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f18955i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f18954h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f18956j = g.NORMAL;

    public interface a {
        com.bumptech.glide.request.h a();
    }

    c(Context context, A2.k kVar, C2.h hVar, B2.d dVar, B2.b bVar, com.bumptech.glide.manager.n nVar, com.bumptech.glide.manager.c cVar, int i10, a aVar, Map map, List list, List list2, N2.a aVar2, f fVar) {
        this.f18947a = kVar;
        this.f18948b = dVar;
        this.f18951e = bVar;
        this.f18949c = hVar;
        this.f18952f = nVar;
        this.f18953g = cVar;
        this.f18955i = aVar;
        this.f18950d = new e(context, bVar, k.d(this, list2, aVar2), new P2.g(), aVar, map, list, kVar, fVar, i10);
    }

    public static m B(Activity activity) {
        return D(activity.getApplicationContext());
    }

    public static m C(Fragment fragment) {
        Activity activity = fragment.getActivity();
        S2.k.e(activity, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return D(activity.getApplicationContext());
    }

    public static m D(Context context) {
        return p(context).f(context);
    }

    public static m E(View view) {
        return p(view.getContext()).g(view);
    }

    public static m F(androidx.fragment.app.Fragment fragment) {
        return p(fragment.getContext()).h(fragment);
    }

    public static m G(AbstractActivityC1191u abstractActivityC1191u) {
        return p(abstractActivityC1191u).i(abstractActivityC1191u);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f18946l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f18946l = true;
        try {
            s(context, generatedAppGlideModule);
        } finally {
            f18946l = false;
        }
    }

    public static void d() {
        A.b().h();
    }

    public static c e(Context context) {
        if (f18945k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleF = f(context.getApplicationContext());
            synchronized (c.class) {
                try {
                    if (f18945k == null) {
                        a(context, generatedAppGlideModuleF);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18945k;
    }

    private static GeneratedAppGlideModule f(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e10) {
            y(e10);
            return null;
        } catch (InstantiationException e11) {
            y(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            y(e12);
            return null;
        } catch (InvocationTargetException e13) {
            y(e13);
            return null;
        }
    }

    public static File l(Context context) {
        return m(context, "image_manager_disk_cache");
    }

    public static File m(Context context, String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            if (Log.isLoggable("Glide", 6)) {
                Log.e("Glide", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private static com.bumptech.glide.manager.n p(Context context) {
        S2.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return e(context).o();
    }

    public static void q(Context context, d dVar) {
        GeneratedAppGlideModule generatedAppGlideModuleF = f(context);
        synchronized (c.class) {
            try {
                if (f18945k != null) {
                    x();
                }
                t(context, dVar, generatedAppGlideModuleF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void r(c cVar) {
        try {
            if (f18945k != null) {
                x();
            }
            f18945k = cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void s(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        t(context, new d(), generatedAppGlideModule);
    }

    private static void t(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            listB = new N2.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.a().isEmpty()) {
            Set setA = generatedAppGlideModule.a();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                N2.b bVar = (N2.b) it.next();
                if (setA.contains(bVar.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + bVar);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + ((N2.b) it2.next()).getClass());
            }
        }
        dVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.b() : null);
        Iterator it3 = listB.iterator();
        while (it3.hasNext()) {
            ((N2.b) it3.next()).a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(cVarA);
        f18945k = cVarA;
    }

    public static synchronized boolean u() {
        return f18945k != null;
    }

    public static void x() {
        synchronized (c.class) {
            try {
                if (f18945k != null) {
                    f18945k.j().getApplicationContext().unregisterComponentCallbacks(f18945k);
                    f18945k.f18947a.m();
                }
                f18945k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void y(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    void A(m mVar) {
        synchronized (this.f18954h) {
            try {
                if (!this.f18954h.contains(mVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f18954h.remove(mVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        S2.l.a();
        this.f18947a.e();
    }

    public void c() {
        S2.l.b();
        this.f18949c.b();
        this.f18948b.b();
        this.f18951e.b();
    }

    public B2.b g() {
        return this.f18951e;
    }

    public B2.d h() {
        return this.f18948b;
    }

    com.bumptech.glide.manager.c i() {
        return this.f18953g;
    }

    public Context j() {
        return this.f18950d.getBaseContext();
    }

    e k() {
        return this.f18950d;
    }

    public j n() {
        return this.f18950d.i();
    }

    public com.bumptech.glide.manager.n o() {
        return this.f18952f;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        z(i10);
    }

    void v(m mVar) {
        synchronized (this.f18954h) {
            try {
                if (this.f18954h.contains(mVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f18954h.add(mVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean w(P2.j jVar) {
        synchronized (this.f18954h) {
            try {
                Iterator it = this.f18954h.iterator();
                while (it.hasNext()) {
                    if (((m) it.next()).untrack(jVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(int i10) {
        S2.l.b();
        synchronized (this.f18954h) {
            try {
                Iterator it = this.f18954h.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).onTrimMemory(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f18949c.a(i10);
        this.f18948b.a(i10);
        this.f18951e.a(i10);
    }
}
