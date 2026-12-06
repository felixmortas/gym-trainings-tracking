package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class L implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f12900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f12901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f12902c;

    private L(View view, Runnable runnable) {
        this.f12900a = view;
        this.f12901b = view.getViewTreeObserver();
        this.f12902c = runnable;
    }

    public static L a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        L l10 = new L(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(l10);
        view.addOnAttachStateChangeListener(l10);
        return l10;
    }

    public void b() {
        if (this.f12901b.isAlive()) {
            this.f12901b.removeOnPreDrawListener(this);
        } else {
            this.f12900a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f12900a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f12902c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f12901b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
