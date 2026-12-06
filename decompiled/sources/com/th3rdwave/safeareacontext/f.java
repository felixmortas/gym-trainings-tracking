package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Jb.n f27118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f27119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f27120c;

    public f(Context context) {
        super(context);
    }

    private final void b() {
        a aVarE;
        Jb.n nVar = this.f27118a;
        if (nVar == null || (aVarE = h.e(this)) == null) {
            return;
        }
        View rootView = getRootView();
        kotlin.jvm.internal.q.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        c cVarA = h.a((ViewGroup) rootView, this);
        if (cVarA == null) {
            return;
        }
        if (kotlin.jvm.internal.q.b(this.f27119b, aVarE) && kotlin.jvm.internal.q.b(this.f27120c, cVarA)) {
            return;
        }
        nVar.invoke(this, aVarE, cVarA);
        this.f27119b = aVarE;
        this.f27120c = cVarA;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        return true;
    }

    public final void setOnInsetsChangeHandler(Jb.n nVar) {
        this.f27118a = nVar;
        b();
    }
}
