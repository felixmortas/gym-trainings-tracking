package S3;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.drawee.drawable.InterfaceC1384c;
import com.facebook.drawee.drawable.g;
import com.facebook.drawee.drawable.i;
import com.facebook.drawee.drawable.j;
import com.facebook.drawee.drawable.k;
import com.facebook.drawee.drawable.l;
import com.facebook.drawee.drawable.n;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Drawable f6957a = new ColorDrawable(0);

    private static Drawable a(Drawable drawable, e eVar, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            j jVar = new j(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), eVar.i());
            b(jVar, eVar);
            return jVar;
        }
        if (drawable instanceof NinePatchDrawable) {
            n nVar = new n((NinePatchDrawable) drawable);
            b(nVar, eVar);
            return nVar;
        }
        if (!(drawable instanceof ColorDrawable)) {
            p298w3.a.K("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        k kVarG = k.g((ColorDrawable) drawable);
        b(kVarG, eVar);
        return kVarG;
    }

    static void b(i iVar, e eVar) {
        iVar.a(eVar.j());
        iVar.h(eVar.d());
        iVar.setBorder(eVar.b(), eVar.c());
        iVar.b(eVar.g());
        iVar.f(eVar.l());
        iVar.e(eVar.h());
        iVar.d(eVar.i());
    }

    static InterfaceC1384c c(InterfaceC1384c interfaceC1384c) {
        while (true) {
            Object drawable = interfaceC1384c.getDrawable();
            if (drawable == interfaceC1384c || !(drawable instanceof InterfaceC1384c)) {
                break;
            }
            interfaceC1384c = (InterfaceC1384c) drawable;
        }
        return interfaceC1384c;
    }

    static Drawable d(Drawable drawable, e eVar, Resources resources) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && eVar != null && eVar.k() == e.a.BITMAP_ONLY) {
                if (!(drawable instanceof g)) {
                    return a(drawable, eVar, resources);
                }
                InterfaceC1384c interfaceC1384cC = c((g) drawable);
                interfaceC1384cC.setDrawable(a(interfaceC1384cC.setDrawable(f6957a), eVar, resources));
                return drawable;
            }
            return drawable;
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    static Drawable e(Drawable drawable, e eVar) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && eVar != null && eVar.k() == e.a.OVERLAY_COLOR) {
                l lVar = new l(drawable);
                b(lVar, eVar);
                lVar.j(eVar.f());
                return lVar;
            }
            return drawable;
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    static Drawable f(Drawable drawable, q qVar) {
        return g(drawable, qVar, null);
    }

    static Drawable g(Drawable drawable, q qVar, PointF pointF) {
        if (p221q4.b.d()) {
            p221q4.b.a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || qVar == null) {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            return drawable;
        }
        o oVar = new o(drawable, qVar);
        if (pointF != null) {
            oVar.m(pointF);
        }
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
        return oVar;
    }

    static void h(i iVar) {
        iVar.a(false);
        iVar.c(0.0f);
        iVar.setBorder(0, 0.0f);
        iVar.b(0.0f);
        iVar.f(false);
        iVar.e(false);
        iVar.d(j.n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void i(InterfaceC1384c interfaceC1384c, e eVar, Resources resources) {
        InterfaceC1384c interfaceC1384cC = c(interfaceC1384c);
        Drawable drawable = interfaceC1384cC.getDrawable();
        if (eVar == null || eVar.k() != e.a.BITMAP_ONLY) {
            if (drawable instanceof i) {
                h((i) drawable);
            }
        } else if (drawable instanceof i) {
            b((i) drawable, eVar);
        } else if (drawable != 0) {
            interfaceC1384cC.setDrawable(f6957a);
            interfaceC1384cC.setDrawable(a(drawable, eVar, resources));
        }
    }

    static void j(InterfaceC1384c interfaceC1384c, e eVar) {
        Drawable drawable = interfaceC1384c.getDrawable();
        if (eVar == null || eVar.k() != e.a.OVERLAY_COLOR) {
            if (drawable instanceof l) {
                Drawable drawable2 = f6957a;
                interfaceC1384c.setDrawable(((l) drawable).setCurrent(drawable2));
                drawable2.setCallback(null);
                return;
            }
            return;
        }
        if (!(drawable instanceof l)) {
            interfaceC1384c.setDrawable(e(interfaceC1384c.setDrawable(f6957a), eVar));
            return;
        }
        l lVar = (l) drawable;
        b(lVar, eVar);
        lVar.j(eVar.f());
    }

    static o k(InterfaceC1384c interfaceC1384c, q qVar) {
        Drawable drawableF = f(interfaceC1384c.setDrawable(f6957a), qVar);
        interfaceC1384c.setDrawable(drawableF);
        p285v3.k.h(drawableF, "Parent has no child drawable!");
        return (o) drawableF;
    }
}
