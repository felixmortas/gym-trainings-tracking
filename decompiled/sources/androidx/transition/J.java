package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class J extends F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f16080d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f16081e = true;

    static class a {
        static void a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    J() {
    }

    @Override // androidx.transition.F
    public void g(View view, Matrix matrix) {
        if (f16080d) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f16080d = false;
            }
        }
    }

    @Override // androidx.transition.F
    public void h(View view, Matrix matrix) {
        if (f16081e) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f16081e = false;
            }
        }
    }
}
