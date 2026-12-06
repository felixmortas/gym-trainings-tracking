package Y2;

import V2.C1012p;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.M;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9761a = new b();

    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Z2.a f9762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference f9763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference f9764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View.OnClickListener f9765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9766e;

        public a(Z2.a mapping, View rootView, View hostView) {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            this.f9762a = mapping;
            this.f9763b = new WeakReference(hostView);
            this.f9764c = new WeakReference(rootView);
            this.f9765d = Z2.f.g(hostView);
            this.f9766e = true;
        }

        public final boolean a() {
            return this.f9766e;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                if (A4.a.c(this)) {
                    return;
                }
                try {
                    q.g(view, "view");
                    View.OnClickListener onClickListener = this.f9765d;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View view2 = (View) this.f9764c.get();
                    View view3 = (View) this.f9763b.get();
                    if (view2 == null || view3 == null) {
                        return;
                    }
                    b.d(this.f9762a, view2, view3);
                    return;
                } catch (Throwable th) {
                    A4.a.b(th, this);
                    return;
                }
                A4.a.b(th, this);
            } catch (Throwable th2) {
                A4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: renamed from: Y2.b$b, reason: collision with other inner class name */
    public static final class C0200b implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Z2.a f9767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference f9768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference f9769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AdapterView.OnItemClickListener f9770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9771e;

        public C0200b(Z2.a mapping, View rootView, AdapterView hostView) {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            this.f9767a = mapping;
            this.f9768b = new WeakReference(hostView);
            this.f9769c = new WeakReference(rootView);
            this.f9770d = hostView.getOnItemClickListener();
            this.f9771e = true;
        }

        public final boolean a() {
            return this.f9771e;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            q.g(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.f9770d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i10, j10);
            }
            View view2 = (View) this.f9769c.get();
            AdapterView adapterView2 = (AdapterView) this.f9768b.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            b.d(this.f9767a, view2, adapterView2);
        }
    }

    private b() {
    }

    public static final a b(Z2.a mapping, View rootView, View hostView) {
        if (A4.a.c(b.class)) {
            return null;
        }
        try {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            A4.a.b(th, b.class);
            return null;
        }
    }

    public static final C0200b c(Z2.a mapping, View rootView, AdapterView hostView) {
        if (A4.a.c(b.class)) {
            return null;
        }
        try {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            return new C0200b(mapping, rootView, hostView);
        } catch (Throwable th) {
            A4.a.b(th, b.class);
            return null;
        }
    }

    public static final void d(Z2.a mapping, View rootView, View hostView) {
        if (A4.a.c(b.class)) {
            return;
        }
        try {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            final String strB = mapping.b();
            final Bundle bundleB = g.f9784f.b(mapping, rootView, hostView);
            f9761a.f(bundleB);
            M.u().execute(new Runnable() { // from class: Y2.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.e(strB, bundleB);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, b.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(String eventName, Bundle parameters) {
        if (A4.a.c(b.class)) {
            return;
        }
        try {
            q.g(eventName, "$eventName");
            q.g(parameters, "$parameters");
            C1012p.f8694b.h(M.m()).f(eventName, parameters);
        } catch (Throwable th) {
            A4.a.b(th, b.class);
        }
    }

    public final void f(Bundle parameters) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(parameters, "parameters");
            String string = parameters.getString("_valueToSum");
            if (string != null) {
                parameters.putDouble("_valueToSum", p102h3.h.f(string));
            }
            parameters.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
