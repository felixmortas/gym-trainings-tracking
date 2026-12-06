package D6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f1572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f1573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f1574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f1580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f1581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f1583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f1584m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1585n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f1586o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1587p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f1588q;

    class a extends B.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f1589a;

        a(f fVar) {
            this.f1589a = fVar;
        }

        @Override // B.h.e
        public void f(int i10) {
            d.this.f1587p = true;
            this.f1589a.a(i10);
        }

        @Override // B.h.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f1588q = Typeface.create(typeface, dVar.f1576e);
            d.this.f1587p = true;
            this.f1589a.b(d.this.f1588q, false);
        }
    }

    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f1592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f1593c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f1591a = context;
            this.f1592b = textPaint;
            this.f1593c = fVar;
        }

        @Override // D6.f
        public void a(int i10) {
            this.f1593c.a(i10);
        }

        @Override // D6.f
        public void b(Typeface typeface, boolean z10) {
            d.this.p(this.f1591a, this.f1592b, typeface);
            this.f1593c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, j.f34429l5);
        l(typedArrayObtainStyledAttributes.getDimension(j.f34437m5, 0.0f));
        k(c.a(context, typedArrayObtainStyledAttributes, j.f34461p5));
        this.f1572a = c.a(context, typedArrayObtainStyledAttributes, j.f34469q5);
        this.f1573b = c.a(context, typedArrayObtainStyledAttributes, j.f34477r5);
        this.f1576e = typedArrayObtainStyledAttributes.getInt(j.f34453o5, 0);
        this.f1577f = typedArrayObtainStyledAttributes.getInt(j.f34445n5, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, j.f34525x5, j.f34517w5);
        this.f1586o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f1575d = typedArrayObtainStyledAttributes.getString(iE);
        this.f1578g = typedArrayObtainStyledAttributes.getBoolean(j.f34533y5, false);
        this.f1574c = c.a(context, typedArrayObtainStyledAttributes, j.f34485s5);
        this.f1579h = typedArrayObtainStyledAttributes.getFloat(j.f34493t5, 0.0f);
        this.f1580i = typedArrayObtainStyledAttributes.getFloat(j.f34501u5, 0.0f);
        this.f1581j = typedArrayObtainStyledAttributes.getFloat(j.f34509v5, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, j.f34138C3);
        this.f1582k = typedArrayObtainStyledAttributes2.hasValue(j.f34146D3);
        this.f1583l = typedArrayObtainStyledAttributes2.getFloat(j.f34146D3, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f1588q == null && (str = this.f1575d) != null) {
            this.f1588q = Typeface.create(str, this.f1576e);
        }
        if (this.f1588q == null) {
            int i10 = this.f1577f;
            if (i10 == 1) {
                this.f1588q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f1588q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f1588q = Typeface.DEFAULT;
            } else {
                this.f1588q = Typeface.MONOSPACE;
            }
            this.f1588q = Typeface.create(this.f1588q, this.f1576e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f1586o;
        return (i10 != 0 ? B.h.c(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f1588q;
    }

    public Typeface f(Context context) {
        if (this.f1587p) {
            return this.f1588q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = B.h.h(context, this.f1586o);
                this.f1588q = typefaceH;
                if (typefaceH != null) {
                    this.f1588q = Typeface.create(typefaceH, this.f1576e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f1575d, e10);
            }
        }
        d();
        this.f1587p = true;
        return this.f1588q;
    }

    public void g(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f1586o;
        if (i10 == 0) {
            this.f1587p = true;
        }
        if (this.f1587p) {
            fVar.b(this.f1588q, true);
            return;
        }
        try {
            B.h.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f1587p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f1575d, e10);
            this.f1587p = true;
            fVar.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        g(context, new b(context, textPaint, fVar));
    }

    public ColorStateList i() {
        return this.f1584m;
    }

    public float j() {
        return this.f1585n;
    }

    public void k(ColorStateList colorStateList) {
        this.f1584m = colorStateList;
    }

    public void l(float f10) {
        this.f1585n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f1584m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f1581j;
        float f11 = this.f1579h;
        float f12 = this.f1580i;
        ColorStateList colorStateList2 = this.f1574c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            h(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = i.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f1576e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f1585n);
        if (this.f1582k) {
            textPaint.setLetterSpacing(this.f1583l);
        }
    }
}
