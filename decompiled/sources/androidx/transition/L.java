package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class L extends J {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f16082f = true;

    static class a {
        static void a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    L() {
    }

    @Override // androidx.transition.F
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f16082f) {
            try {
                a.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f16082f = false;
            }
        }
    }
}
