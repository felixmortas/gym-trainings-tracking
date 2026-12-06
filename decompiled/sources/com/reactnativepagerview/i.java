package com.reactnativepagerview;

import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f26345a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Choreographer.FrameCallback f26346b;

    private i() {
    }

    private final void f(final View view) {
        Choreographer.FrameCallback frameCallback = f26346b;
        if (frameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(frameCallback);
        }
        androidx.viewpager2.widget.f fVar = view instanceof androidx.viewpager2.widget.f ? (androidx.viewpager2.widget.f) view : null;
        RecyclerView.h adapter = fVar != null ? fVar.getAdapter() : null;
        j jVar = adapter instanceof j ? (j) adapter : null;
        if (jVar == null || jVar.e() == 0) {
            return;
        }
        f26346b = new Choreographer.FrameCallback() { // from class: com.reactnativepagerview.g
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                i.g(view, j10);
            }
        };
        Choreographer.getInstance().postFrameCallback(f26346b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(View view, long j10) {
        f26345a.l(view);
        f26346b = null;
    }

    private final void l(final View view) {
        view.post(new Runnable() { // from class: com.reactnativepagerview.f
            @Override // java.lang.Runnable
            public final void run() {
                i.m(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getHeight(), 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(b bVar) {
        bVar.setDidSetInitialIndex(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(int i10, androidx.viewpager2.widget.f fVar, View page, float f10) {
        q.g(page, "page");
        float f11 = i10 * f10;
        if (fVar.getOrientation() != 0) {
            page.setTranslationY(f11);
            return;
        }
        if (fVar.getLayoutDirection() == 1) {
            f11 = -f11;
        }
        page.setTranslationX(f11);
    }

    public final void e(b host, View view, int i10) throws ClassNotFoundException {
        Integer initialIndex;
        q.g(host, "host");
        if (view == null) {
            return;
        }
        androidx.viewpager2.widget.f fVarJ = j(host);
        j jVar = (j) fVarJ.getAdapter();
        if (jVar != null) {
            jVar.z(view, i10);
        }
        if (fVarJ.getCurrentItem() == i10) {
            l(fVarJ);
        }
        if (host.getDidSetInitialIndex() || (initialIndex = host.getInitialIndex()) == null || initialIndex.intValue() != i10) {
            return;
        }
        host.setDidSetInitialIndex(true);
        q(fVarJ, i10, false);
    }

    public final View h(b parent, int i10) {
        q.g(parent, "parent");
        j jVar = (j) j(parent).getAdapter();
        q.d(jVar);
        return jVar.A(i10);
    }

    public final int i(b parent) {
        q.g(parent, "parent");
        RecyclerView.h adapter = j(parent).getAdapter();
        if (adapter != null) {
            return adapter.e();
        }
        return 0;
    }

    public final androidx.viewpager2.widget.f j(b view) throws ClassNotFoundException {
        q.g(view, "view");
        if (!(view.getChildAt(0) instanceof androidx.viewpager2.widget.f)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = view.getChildAt(0);
        q.e(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        return (androidx.viewpager2.widget.f) childAt;
    }

    public final boolean k() {
        return true;
    }

    public final void n(b parent) throws ClassNotFoundException {
        q.g(parent, "parent");
        androidx.viewpager2.widget.f fVarJ = j(parent);
        fVarJ.setUserInputEnabled(false);
        j jVar = (j) fVarJ.getAdapter();
        if (jVar != null) {
            jVar.D();
        }
    }

    public final void o(b parent, View view) throws ClassNotFoundException {
        q.g(parent, "parent");
        q.g(view, "view");
        androidx.viewpager2.widget.f fVarJ = j(parent);
        j jVar = (j) fVarJ.getAdapter();
        if (jVar != null) {
            jVar.E(view);
        }
        l(fVarJ);
    }

    public final void p(b parent, int i10) throws ClassNotFoundException {
        q.g(parent, "parent");
        androidx.viewpager2.widget.f fVarJ = j(parent);
        j jVar = (j) fVarJ.getAdapter();
        View viewA = jVar != null ? jVar.A(i10) : null;
        if (viewA != null && viewA.getParent() != null) {
            ViewParent parent2 = viewA.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewA);
            }
        }
        if (jVar != null) {
            jVar.F(i10);
        }
        f(fVarJ);
    }

    public final void q(androidx.viewpager2.widget.f view, int i10, boolean z10) {
        q.g(view, "view");
        l(view);
        view.j(i10, z10);
    }

    public final void r(final b host, int i10) throws ClassNotFoundException {
        q.g(host, "host");
        androidx.viewpager2.widget.f fVarJ = j(host);
        if (host.getInitialIndex() == null) {
            host.setInitialIndex(Integer.valueOf(i10));
            fVarJ.post(new Runnable() { // from class: com.reactnativepagerview.h
                @Override // java.lang.Runnable
                public final void run() {
                    i.s(host);
                }
            });
        }
    }

    public final void t(b host, String value) throws ClassNotFoundException {
        q.g(host, "host");
        q.g(value, "value");
        androidx.viewpager2.widget.f fVarJ = j(host);
        if (q.b(value, "rtl")) {
            fVarJ.setLayoutDirection(1);
        } else {
            fVarJ.setLayoutDirection(0);
        }
    }

    public final void u(b host, int i10) {
        q.g(host, "host");
        j(host).setOffscreenPageLimit(i10);
    }

    public final void v(b host, String value) {
        q.g(host, "host");
        q.g(value, "value");
        j(host).setOrientation(q.b(value, "vertical") ? 1 : 0);
    }

    public final void w(b host, String value) {
        q.g(host, "host");
        q.g(value, "value");
        View childAt = j(host).getChildAt(0);
        if (q.b(value, ReactScrollViewHelper.OVER_SCROLL_NEVER)) {
            childAt.setOverScrollMode(2);
        } else if (q.b(value, ReactScrollViewHelper.OVER_SCROLL_ALWAYS)) {
            childAt.setOverScrollMode(0);
        } else {
            childAt.setOverScrollMode(1);
        }
    }

    public final void x(b host, int i10) throws ClassNotFoundException {
        q.g(host, "host");
        final androidx.viewpager2.widget.f fVarJ = j(host);
        final int pixelFromDIP = (int) PixelUtil.toPixelFromDIP(i10);
        fVarJ.setPageTransformer(new androidx.viewpager2.widget.f.k() { // from class: com.reactnativepagerview.e
            @Override // androidx.viewpager2.widget.f.k
            public final void a(View view, float f10) {
                i.y(pixelFromDIP, fVarJ, view, f10);
            }
        });
    }

    public final void z(b host, boolean z10) {
        q.g(host, "host");
        j(host).setUserInputEnabled(z10);
    }
}
