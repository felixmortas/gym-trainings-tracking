package p071f0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f27803a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0533c f27804b = C0533c.f27816d;

    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    public interface b {
    }

    /* JADX INFO: renamed from: f0.c$c, reason: collision with other inner class name */
    public static final class C0533c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f27815c = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0533c f27816d = new C0533c(U.e(), null, L.h());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f27817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f27818b;

        /* JADX INFO: renamed from: f0.c$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public C0533c(Set flags, b bVar, Map allowedViolations) {
            q.g(flags, "flags");
            q.g(allowedViolations, "allowedViolations");
            this.f27817a = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : allowedViolations.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f27818b = linkedHashMap;
        }

        public final Set a() {
            return this.f27817a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.f27818b;
        }
    }

    private c() {
    }

    private final C0533c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                I parentFragmentManager = fragment.getParentFragmentManager();
                q.f(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.G0() != null) {
                    C0533c c0533cG0 = parentFragmentManager.G0();
                    q.d(c0533cG0);
                    return c0533cG0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f27804b;
    }

    private final void c(C0533c c0533c, final m mVar) {
        Fragment fragmentA = mVar.a();
        final String name = fragmentA.getClass().getName();
        if (c0533c.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, mVar);
        }
        c0533c.b();
        if (c0533c.a().contains(a.PENALTY_DEATH)) {
            p(fragmentA, new Runnable() { // from class: f0.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.d(name, mVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, m violation) {
        q.g(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    private final void e(m mVar) {
        if (I.N0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + mVar.a().getClass().getName(), mVar);
        }
    }

    public static final void f(Fragment fragment, String previousFragmentId) {
        q.g(fragment, "fragment");
        q.g(previousFragmentId, "previousFragmentId");
        p071f0.a aVar = new p071f0.a(fragment, previousFragmentId);
        c cVar = f27803a;
        cVar.e(aVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_FRAGMENT_REUSE) && cVar.q(c0533cB, fragment.getClass(), aVar.getClass())) {
            cVar.c(c0533cB, aVar);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        q.g(fragment, "fragment");
        d dVar = new d(fragment, viewGroup);
        c cVar = f27803a;
        cVar.e(dVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && cVar.q(c0533cB, fragment.getClass(), dVar.getClass())) {
            cVar.c(c0533cB, dVar);
        }
    }

    public static final void h(Fragment fragment) {
        q.g(fragment, "fragment");
        e eVar = new e(fragment);
        c cVar = f27803a;
        cVar.e(eVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.q(c0533cB, fragment.getClass(), eVar.getClass())) {
            cVar.c(c0533cB, eVar);
        }
    }

    public static final void i(Fragment fragment) {
        q.g(fragment, "fragment");
        f fVar = new f(fragment);
        c cVar = f27803a;
        cVar.e(fVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.q(c0533cB, fragment.getClass(), fVar.getClass())) {
            cVar.c(c0533cB, fVar);
        }
    }

    public static final void j(Fragment fragment) {
        q.g(fragment, "fragment");
        g gVar = new g(fragment);
        c cVar = f27803a;
        cVar.e(gVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.q(c0533cB, fragment.getClass(), gVar.getClass())) {
            cVar.c(c0533cB, gVar);
        }
    }

    public static final void k(Fragment fragment) {
        q.g(fragment, "fragment");
        i iVar = new i(fragment);
        c cVar = f27803a;
        cVar.e(iVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.q(c0533cB, fragment.getClass(), iVar.getClass())) {
            cVar.c(c0533cB, iVar);
        }
    }

    public static final void l(Fragment violatingFragment, Fragment targetFragment, int i10) {
        q.g(violatingFragment, "violatingFragment");
        q.g(targetFragment, "targetFragment");
        j jVar = new j(violatingFragment, targetFragment, i10);
        c cVar = f27803a;
        cVar.e(jVar);
        C0533c c0533cB = cVar.b(violatingFragment);
        if (c0533cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.q(c0533cB, violatingFragment.getClass(), jVar.getClass())) {
            cVar.c(c0533cB, jVar);
        }
    }

    public static final void m(Fragment fragment, boolean z10) {
        q.g(fragment, "fragment");
        k kVar = new k(fragment, z10);
        c cVar = f27803a;
        cVar.e(kVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && cVar.q(c0533cB, fragment.getClass(), kVar.getClass())) {
            cVar.c(c0533cB, kVar);
        }
    }

    public static final void n(Fragment fragment, ViewGroup container) {
        q.g(fragment, "fragment");
        q.g(container, "container");
        n nVar = new n(fragment, container);
        c cVar = f27803a;
        cVar.e(nVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && cVar.q(c0533cB, fragment.getClass(), nVar.getClass())) {
            cVar.c(c0533cB, nVar);
        }
    }

    public static final void o(Fragment fragment, Fragment expectedParentFragment, int i10) {
        q.g(fragment, "fragment");
        q.g(expectedParentFragment, "expectedParentFragment");
        o oVar = new o(fragment, expectedParentFragment, i10);
        c cVar = f27803a;
        cVar.e(oVar);
        C0533c c0533cB = cVar.b(fragment);
        if (c0533cB.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && cVar.q(c0533cB, fragment.getClass(), oVar.getClass())) {
            cVar.c(c0533cB, oVar);
        }
    }

    private final void p(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerH = fragment.getParentFragmentManager().A0().h();
        if (q.b(handlerH.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerH.post(runnable);
        }
    }

    private final boolean q(C0533c c0533c, Class cls, Class cls2) {
        Set set = (Set) c0533c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (q.b(cls2.getSuperclass(), m.class) || !AbstractC2399p.V(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
