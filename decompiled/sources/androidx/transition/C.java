package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final F f16074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property f16075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property f16076c;

    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C.b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            C.e(view, f10.floatValue());
        }
    }

    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f16074a = new O();
        } else {
            f16074a = new N();
        }
        f16075b = new a(Float.class, "translationAlpha");
        f16076c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f16074a.a(view);
    }

    static float b(View view) {
        return f16074a.b(view);
    }

    static void c(View view) {
        f16074a.c(view);
    }

    static void d(View view, int i10, int i11, int i12, int i13) {
        f16074a.d(view, i10, i11, i12, i13);
    }

    static void e(View view, float f10) {
        f16074a.e(view, f10);
    }

    static void f(View view, int i10) {
        f16074a.f(view, i10);
    }

    static void g(View view, Matrix matrix) {
        f16074a.g(view, matrix);
    }

    static void h(View view, Matrix matrix) {
        f16074a.h(view, matrix);
    }
}
