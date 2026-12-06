package androidx.transition;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class N extends L {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f16083g = true;

    static class a {
        static void a(View view, int i10) {
            view.setTransitionVisibility(i10);
        }
    }

    N() {
    }

    @Override // androidx.transition.F
    public void f(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i10);
        } else if (f16083g) {
            try {
                a.a(view, i10);
            } catch (NoSuchMethodError unused) {
                f16083g = false;
            }
        }
    }
}
