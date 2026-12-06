package com.bumptech.glide.manager;

import H2.A;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f19104f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.m f19105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f19106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p242s.a f19107c = new p242s.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f19108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f19109e;

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.n.b
        public com.bumptech.glide.m a(com.bumptech.glide.c cVar, j jVar, o oVar, Context context) {
            return new com.bumptech.glide.m(cVar, jVar, oVar, context);
        }
    }

    public interface b {
        com.bumptech.glide.m a(com.bumptech.glide.c cVar, j jVar, o oVar, Context context);
    }

    public n(b bVar) {
        bVar = bVar == null ? f19104f : bVar;
        this.f19106b = bVar;
        this.f19109e = new l(bVar);
        this.f19108d = b();
    }

    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (A.f3351f && A.f3350e) ? new h() : new f();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private static void d(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager().z0(), map);
            }
        }
    }

    private Fragment e(View view, AbstractActivityC1191u abstractActivityC1191u) {
        this.f19107c.clear();
        d(abstractActivityC1191u.getSupportFragmentManager().z0(), this.f19107c);
        View viewFindViewById = abstractActivityC1191u.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f19107c.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f19107c.clear();
        return fragment;
    }

    private com.bumptech.glide.m j(Context context) {
        if (this.f19105a == null) {
            synchronized (this) {
                try {
                    if (this.f19105a == null) {
                        this.f19105a = this.f19106b.a(com.bumptech.glide.c.e(context.getApplicationContext()), new com.bumptech.glide.manager.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f19105a;
    }

    private static boolean k(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public com.bumptech.glide.m f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (S2.l.s() && !(context instanceof Application)) {
            if (context instanceof AbstractActivityC1191u) {
                return i((AbstractActivityC1191u) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        return j(context);
    }

    public com.bumptech.glide.m g(View view) {
        if (S2.l.r()) {
            return f(view.getContext().getApplicationContext());
        }
        S2.k.d(view);
        S2.k.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == null) {
            return f(view.getContext().getApplicationContext());
        }
        if (!(activityC instanceof AbstractActivityC1191u)) {
            return f(view.getContext().getApplicationContext());
        }
        AbstractActivityC1191u abstractActivityC1191u = (AbstractActivityC1191u) activityC;
        Fragment fragmentE = e(view, abstractActivityC1191u);
        return fragmentE != null ? h(fragmentE) : i(abstractActivityC1191u);
    }

    public com.bumptech.glide.m h(Fragment fragment) {
        S2.k.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (S2.l.r()) {
            return f(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f19108d.a(fragment.getActivity());
        }
        I childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f19109e.b(context, com.bumptech.glide.c.e(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    public com.bumptech.glide.m i(AbstractActivityC1191u abstractActivityC1191u) {
        if (S2.l.r()) {
            return f(abstractActivityC1191u.getApplicationContext());
        }
        a(abstractActivityC1191u);
        this.f19108d.a(abstractActivityC1191u);
        boolean zK = k(abstractActivityC1191u);
        return this.f19109e.b(abstractActivityC1191u, com.bumptech.glide.c.e(abstractActivityC1191u.getApplicationContext()), abstractActivityC1191u.getLifecycle(), abstractActivityC1191u.getSupportFragmentManager(), zK);
    }
}
