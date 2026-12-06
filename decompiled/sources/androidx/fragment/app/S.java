package androidx.fragment.app;

import android.view.View;
import androidx.transition.C1257e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f13821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U f13822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U f13823c;

    static {
        S s10 = new S();
        f13821a = s10;
        f13822b = new T();
        f13823c = s10.b();
    }

    private S() {
    }

    public static final void a(Fragment inFragment, Fragment outFragment, boolean z10, p242s.a sharedElements, boolean z11) {
        kotlin.jvm.internal.q.g(inFragment, "inFragment");
        kotlin.jvm.internal.q.g(outFragment, "outFragment");
        kotlin.jvm.internal.q.g(sharedElements, "sharedElements");
        if (z10) {
            outFragment.getEnterTransitionCallback();
        } else {
            inFragment.getEnterTransitionCallback();
        }
    }

    private final U b() {
        try {
            kotlin.jvm.internal.q.e(C1257e.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (U) C1257e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(p242s.a aVar, p242s.a namedViews) {
        kotlin.jvm.internal.q.g(aVar, "<this>");
        kotlin.jvm.internal.q.g(namedViews, "namedViews");
        int size = aVar.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!namedViews.containsKey((String) aVar.j(size))) {
                aVar.h(size);
            }
        }
    }

    public static final void d(List views, int i10) {
        kotlin.jvm.internal.q.g(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }
}
