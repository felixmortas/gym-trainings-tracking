package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static W f11614i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap f11616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p242s.k f11617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p242s.l f11618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap f11619d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f11620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f11622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f11613h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f11615j = new a(6);

    private static class a extends p242s.j {
        public a(int i10) {
            super(i10);
        }

        private static int j(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter k(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) d(Integer.valueOf(j(i10, mode)));
        }

        PorterDuffColorFilter l(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) e(Integer.valueOf(j(i10, mode)), porterDuffColorFilter);
        }
    }

    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface c {
        Drawable a(W w10, Context context, int i10);

        ColorStateList b(Context context, int i10);

        boolean c(Context context, int i10, Drawable drawable);

        PorterDuff.Mode d(int i10);

        boolean e(Context context, int i10, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            p242s.h hVar = (p242s.h) this.f11619d.get(context);
            if (hVar == null) {
                hVar = new p242s.h();
                this.f11619d.put(context, hVar);
            }
            hVar.h(j10, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i10, ColorStateList colorStateList) {
        if (this.f11616a == null) {
            this.f11616a = new WeakHashMap();
        }
        p242s.l lVar = (p242s.l) this.f11616a.get(context);
        if (lVar == null) {
            lVar = new p242s.l();
            this.f11616a.put(context, lVar);
        }
        lVar.a(i10, colorStateList);
    }

    private void c(Context context) {
        if (this.f11621f) {
            return;
        }
        this.f11621f = true;
        Drawable drawableI = i(context, p138k.b.f30634a);
        if (drawableI == null || !p(drawableI)) {
            this.f11621f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(Context context, int i10) {
        if (this.f11620e == null) {
            this.f11620e = new TypedValue();
        }
        TypedValue typedValue = this.f11620e;
        context.getResources().getValue(i10, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f11622g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i10);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized W g() {
        try {
            if (f11614i == null) {
                W w10 = new W();
                f11614i = w10;
                o(w10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11614i;
    }

    private synchronized Drawable h(Context context, long j10) {
        p242s.h hVar = (p242s.h) this.f11619d.get(context);
        if (hVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) hVar.e(j10);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            hVar.j(j10);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterK;
        a aVar = f11615j;
        porterDuffColorFilterK = aVar.k(i10, mode);
        if (porterDuffColorFilterK == null) {
            porterDuffColorFilterK = new PorterDuffColorFilter(i10, mode);
            aVar.l(i10, mode, porterDuffColorFilterK);
        }
        return porterDuffColorFilterK;
    }

    private ColorStateList m(Context context, int i10) {
        p242s.l lVar;
        WeakHashMap weakHashMap = this.f11616a;
        if (weakHashMap == null || (lVar = (p242s.l) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) lVar.f(i10);
    }

    private static void o(W w10) {
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.f) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i10) {
        int next;
        p242s.k kVar = this.f11617b;
        if (kVar == null || kVar.isEmpty()) {
            return null;
        }
        p242s.l lVar = this.f11618c;
        if (lVar != null) {
            String str = (String) lVar.f(i10);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f11617b.get(str) == null)) {
                return null;
            }
        } else {
            this.f11618c = new p242s.l();
        }
        if (this.f11620e == null) {
            this.f11620e = new TypedValue();
        }
        TypedValue typedValue = this.f11620e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f11618c.a(i10, name);
                b bVar = (b) this.f11617b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableH == null) {
            this.f11618c.a(i10, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i10);
        if (colorStateListL == null) {
            c cVar = this.f11622g;
            if ((cVar == null || !cVar.e(context, i10, drawable)) && !w(context, i10, drawable) && z10) {
                return null;
            }
            return drawable;
        }
        if (N.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableR = D.a.r(drawable);
        D.a.o(drawableR, colorStateListL);
        PorterDuff.Mode modeN = n(i10);
        if (modeN != null) {
            D.a.p(drawableR, modeN);
        }
        return drawableR;
    }

    static void v(Drawable drawable, e0 e0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (N.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = e0Var.f11720d;
        if (z10 || e0Var.f11719c) {
            drawable.setColorFilter(f(z10 ? e0Var.f11717a : null, e0Var.f11719c ? e0Var.f11718b : f11613h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i10) {
        return j(context, i10, false);
    }

    synchronized Drawable j(Context context, int i10, boolean z10) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i10);
            if (drawableQ == null) {
                drawableQ = e(context, i10);
            }
            if (drawableQ == null) {
                drawableQ = androidx.core.content.c.e(context, i10);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i10, z10, drawableQ);
            }
            if (drawableQ != null) {
                N.b(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i10) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i10);
        if (colorStateListM == null) {
            c cVar = this.f11622g;
            colorStateListM = cVar == null ? null : cVar.b(context, i10);
            if (colorStateListM != null) {
                b(context, i10, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i10) {
        c cVar = this.f11622g;
        if (cVar == null) {
            return null;
        }
        return cVar.d(i10);
    }

    public synchronized void r(Context context) {
        p242s.h hVar = (p242s.h) this.f11619d.get(context);
        if (hVar != null) {
            hVar.a();
        }
    }

    synchronized Drawable s(Context context, q0 q0Var, int i10) {
        try {
            Drawable drawableQ = q(context, i10);
            if (drawableQ == null) {
                drawableQ = q0Var.a(i10);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i10, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f11622g = cVar;
    }

    boolean w(Context context, int i10, Drawable drawable) {
        c cVar = this.f11622g;
        return cVar != null && cVar.c(context, i10, drawable);
    }
}
