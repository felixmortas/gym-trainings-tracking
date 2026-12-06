package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f13628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f13629b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I.k f13630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f13631b;

        public a(I.k callback, boolean z10) {
            kotlin.jvm.internal.q.g(callback, "callback");
            this.f13630a = callback;
            this.f13631b = z10;
        }

        public final I.k a() {
            return this.f13630a;
        }

        public final boolean b() {
            return this.f13631b;
        }
    }

    public B(I fragmentManager) {
        kotlin.jvm.internal.q.g(fragmentManager, "fragmentManager");
        this.f13628a = fragmentManager;
        this.f13629b = new CopyOnWriteArrayList();
    }

    public final void a(Fragment f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().a(f10, bundle, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentActivityCreated(this.f13628a, f10, bundle);
            }
        }
    }

    public final void b(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Context contextF = this.f13628a.A0().f();
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().b(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentAttached(this.f13628a, f10, contextF);
            }
        }
    }

    public final void c(Fragment f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().c(f10, bundle, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentCreated(this.f13628a, f10, bundle);
            }
        }
    }

    public final void d(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().d(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentDestroyed(this.f13628a, f10);
            }
        }
    }

    public final void e(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().e(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentDetached(this.f13628a, f10);
            }
        }
    }

    public final void f(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().f(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentPaused(this.f13628a, f10);
            }
        }
    }

    public final void g(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Context contextF = this.f13628a.A0().f();
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().g(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentPreAttached(this.f13628a, f10, contextF);
            }
        }
    }

    public final void h(Fragment f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().h(f10, bundle, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentPreCreated(this.f13628a, f10, bundle);
            }
        }
    }

    public final void i(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().i(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentResumed(this.f13628a, f10);
            }
        }
    }

    public final void j(Fragment f10, Bundle outState, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        kotlin.jvm.internal.q.g(outState, "outState");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().j(f10, outState, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentSaveInstanceState(this.f13628a, f10, outState);
            }
        }
    }

    public final void k(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().k(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentStarted(this.f13628a, f10);
            }
        }
    }

    public final void l(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().l(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentStopped(this.f13628a, f10);
            }
        }
    }

    public final void m(Fragment f10, View v10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        kotlin.jvm.internal.q.g(v10, "v");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().m(f10, v10, bundle, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentViewCreated(this.f13628a, f10, v10, bundle);
            }
        }
    }

    public final void n(Fragment f10, boolean z10) {
        kotlin.jvm.internal.q.g(f10, "f");
        Fragment fragmentD0 = this.f13628a.D0();
        if (fragmentD0 != null) {
            I parentFragmentManager = fragmentD0.getParentFragmentManager();
            kotlin.jvm.internal.q.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.C0().n(f10, true);
        }
        for (a aVar : this.f13629b) {
            if (!z10 || aVar.b()) {
                aVar.a().onFragmentViewDestroyed(this.f13628a, f10);
            }
        }
    }

    public final void o(I.k cb2, boolean z10) {
        kotlin.jvm.internal.q.g(cb2, "cb");
        this.f13629b.add(new a(cb2, z10));
    }

    public final void p(I.k cb2) {
        kotlin.jvm.internal.q.g(cb2, "cb");
        synchronized (this.f13629b) {
            try {
                int size = this.f13629b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((a) this.f13629b.get(i10)).a() == cb2) {
                        this.f13629b.remove(i10);
                        break;
                    }
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
