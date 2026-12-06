package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC1127p0;
import androidx.core.view.m1;

/* JADX INFO: loaded from: classes.dex */
class y extends v {
    @Override // androidx.activity.t, androidx.activity.B
    public void b(J statusBarStyle, J navigationBarStyle, Window window, View view, boolean z10, boolean z11) {
        kotlin.jvm.internal.q.g(statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.q.g(navigationBarStyle, "navigationBarStyle");
        kotlin.jvm.internal.q.g(window, "window");
        kotlin.jvm.internal.q.g(view, "view");
        AbstractC1127p0.b(window, false);
        window.setStatusBarColor(statusBarStyle.f(z10));
        window.setNavigationBarColor(navigationBarStyle.f(z11));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(navigationBarStyle.d() == 0);
        m1 m1Var = new m1(window, view);
        m1Var.e(!z10);
        m1Var.d(true ^ z11);
    }
}
