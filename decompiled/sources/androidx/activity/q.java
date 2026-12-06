package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.C1213q;
import androidx.lifecycle.InterfaceC1211o;
import androidx.lifecycle.P;

/* JADX INFO: loaded from: classes.dex */
public class q extends Dialog implements InterfaceC1211o, H, I1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1213q f10616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I1.c f10617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OnBackPressedDispatcher f10618c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, int i10) {
        super(context, i10);
        kotlin.jvm.internal.q.g(context, "context");
        this.f10617b = I1.c.f3584d.a(this);
        this.f10618c = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.p
            @Override // java.lang.Runnable
            public final void run() {
                q.d(this.f10615a);
            }
        });
    }

    private final C1213q b() {
        C1213q c1213q = this.f10616a;
        if (c1213q != null) {
            return c1213q;
        }
        C1213q c1213q2 = new C1213q(this);
        this.f10616a = c1213q2;
        return c1213q2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(q qVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.q.g(view, "view");
        c();
        super.addContentView(view, layoutParams);
    }

    public void c() {
        Window window = getWindow();
        kotlin.jvm.internal.q.d(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.q.f(decorView, "window!!.decorView");
        P.a(decorView, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.q.d(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.q.f(decorView2, "window!!.decorView");
        L.a(decorView2, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.q.d(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.q.f(decorView3, "window!!.decorView");
        I1.e.a(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC1211o
    public AbstractC1203g getLifecycle() {
        return b();
    }

    @Override // androidx.activity.H
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.f10618c;
    }

    @Override // I1.d
    public androidx.savedstate.a getSavedStateRegistry() {
        return this.f10617b.b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f10618c.k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f10618c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.q.f(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.n(onBackInvokedDispatcher);
        }
        this.f10617b.d(bundle);
        b().i(AbstractC1203g.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.q.f(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f10617b.e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        b().i(AbstractC1203g.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        b().i(AbstractC1203g.a.ON_DESTROY);
        this.f10616a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        c();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.q.g(view, "view");
        c();
        super.setContentView(view, layoutParams);
    }
}
