package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f16077a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f16078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f16079c;

    static class a {
        static float a(View view) {
            return view.getTransitionAlpha();
        }

        static void b(View view, float f10) {
            view.setTransitionAlpha(f10);
        }
    }

    F() {
    }

    public void a(View view) {
    }

    public float b(View view) {
        if (f16077a) {
            try {
                return a.a(view);
            } catch (NoSuchMethodError unused) {
                f16077a = false;
            }
        }
        return view.getAlpha();
    }

    public void c(View view) {
    }

    public abstract void d(View view, int i10, int i11, int i12, int i13);

    public void e(View view, float f10) {
        if (f16077a) {
            try {
                a.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f16077a = false;
            }
        }
        view.setAlpha(f10);
    }

    public void f(View view, int i10) {
        if (!f16079c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f16078b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f16079c = true;
        }
        Field field = f16078b;
        if (field != null) {
            try {
                f16078b.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void g(View view, Matrix matrix);

    public abstract void h(View view, Matrix matrix);
}
