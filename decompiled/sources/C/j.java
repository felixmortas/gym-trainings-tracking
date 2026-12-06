package C;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p242s.j f910b;

    public static class a extends J.k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private B.h.e f911a;

        public a(B.h.e eVar) {
            this.f911a = eVar;
        }

        @Override // J.k.c
        public void a(int i10) {
            B.h.e eVar = this.f911a;
            if (eVar != null) {
                eVar.f(i10);
            }
        }

        @Override // J.k.c
        public void b(Typeface typeface) {
            B.h.e eVar = this.f911a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        O1.a.c("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f909a = new o();
        } else if (i10 >= 28) {
            f909a = new n();
        } else if (i10 >= 26) {
            f909a = new m();
        } else if (l.k()) {
            f909a = new l();
        } else {
            f909a = new k();
        }
        f910b = new p242s.j(16);
        O1.a.f();
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, J.k.b[] bVarArr, int i10) {
        O1.a.c("TypefaceCompat.createFromFontInfo");
        try {
            return f909a.b(context, cancellationSignal, bVarArr, i10);
        } finally {
            O1.a.f();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        O1.a.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f909a.c(context, cancellationSignal, list, i10);
        } finally {
            O1.a.f();
        }
    }

    public static Typeface d(Context context, B.e.b bVar, Resources resources, int i10, String str, int i11, int i12, B.h.e eVar, Handler handler, boolean z10) {
        Typeface typefaceA;
        if (bVar instanceof B.e.C0014e) {
            B.e.C0014e c0014e = (B.e.C0014e) bVar;
            Typeface typefaceH = h(c0014e.d());
            if (typefaceH != null) {
                if (eVar != null) {
                    eVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = J.k.c(context, c0014e.a() != null ? i.a(new Object[]{c0014e.c(), c0014e.a()}) : i.a(new Object[]{c0014e.c()}), i12, !z10 ? eVar != null : c0014e.b() != 0, z10 ? c0014e.e() : -1, B.h.e.e(handler), new a(eVar));
        } else {
            typefaceA = f909a.a(context, (B.e.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f910b.e(f(resources, i10, str, i11, i12), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceE = f909a.e(context, resources, i10, str, i12);
        if (typefaceE != null) {
            f910b.e(f(resources, i10, str, i11, i12), typefaceE);
        }
        return typefaceE;
    }

    private static String f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface g(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) f910b.d(f(resources, i10, str, i11, i12));
    }

    private static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
