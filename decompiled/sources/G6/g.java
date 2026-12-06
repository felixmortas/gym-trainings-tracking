package G6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.BitSet;

/* JADX INFO: loaded from: classes2.dex */
public class g extends Drawable implements n {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f3057x = "g";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Paint f3058y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f3059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m.g[] f3060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.g[] f3061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BitSet f3062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f3064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f3065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Path f3066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f3067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f3068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Region f3069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Region f3070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f3071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Paint f3072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f3073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final F6.a f3074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l.b f3075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l f3076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PorterDuffColorFilter f3077s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PorterDuffColorFilter f3078t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3079u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f3080v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3081w;

    class a implements l.b {
        a() {
        }

        @Override // G6.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f3062d.set(i10 + 4, mVar.e());
            g.this.f3061c[i10] = mVar.f(matrix);
        }

        @Override // G6.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f3062d.set(i10, mVar.e());
            g.this.f3060b[i10] = mVar.f(matrix);
        }
    }

    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3083a;

        b(float f10) {
            this.f3083a = f10;
        }

        @Override // G6.k.c
        public G6.c a(G6.c cVar) {
            return cVar instanceof i ? cVar : new G6.b(this.f3083a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        f3058y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    private float C() {
        if (K()) {
            return this.f3073o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean I() {
        c cVar = this.f3059a;
        int i10 = cVar.f3101q;
        if (i10 == 1 || cVar.f3102r <= 0) {
            return false;
        }
        return i10 == 2 || S();
    }

    private boolean J() {
        Paint.Style style = this.f3059a.f3106v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean K() {
        Paint.Style style = this.f3059a.f3106v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f3073o.getStrokeWidth() > 0.0f;
    }

    private void M() {
        super.invalidateSelf();
    }

    private void P(Canvas canvas) {
        if (I()) {
            canvas.save();
            R(canvas);
            if (!this.f3081w) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f3080v.width() - getBounds().width());
            int iHeight = (int) (this.f3080v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f3080v.width()) + (this.f3059a.f3102r * 2) + iWidth, ((int) this.f3080v.height()) + (this.f3059a.f3102r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f3059a.f3102r) - iWidth;
            float f11 = (getBounds().top - this.f3059a.f3102r) - iHeight;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int Q(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void R(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private boolean d0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f3059a.f3088d == null || color2 == (colorForState2 = this.f3059a.f3088d.getColorForState(iArr, (color2 = this.f3072n.getColor())))) {
            z10 = false;
        } else {
            this.f3072n.setColor(colorForState2);
            z10 = true;
        }
        if (this.f3059a.f3089e == null || color == (colorForState = this.f3059a.f3089e.getColorForState(iArr, (color = this.f3073o.getColor())))) {
            return z10;
        }
        this.f3073o.setColor(colorForState);
        return true;
    }

    private boolean e0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f3077s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f3078t;
        c cVar = this.f3059a;
        this.f3077s = k(cVar.f3091g, cVar.f3092h, this.f3072n, true);
        c cVar2 = this.f3059a;
        this.f3078t = k(cVar2.f3090f, cVar2.f3092h, this.f3073o, false);
        c cVar3 = this.f3059a;
        if (cVar3.f3105u) {
            this.f3074p.d(cVar3.f3091g.getColorForState(getState(), 0));
        }
        return (L.c.a(porterDuffColorFilter, this.f3077s) && L.c.a(porterDuffColorFilter2, this.f3078t)) ? false : true;
    }

    private PorterDuffColorFilter f(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iL = l(color);
        this.f3079u = iL;
        if (iL != color) {
            return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void f0() {
        float fH = H();
        this.f3059a.f3102r = (int) Math.ceil(0.75f * fH);
        this.f3059a.f3103s = (int) Math.ceil(fH * 0.25f);
        e0();
        M();
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f3059a.f3094j != 1.0f) {
            this.f3064f.reset();
            Matrix matrix = this.f3064f;
            float f10 = this.f3059a.f3094j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f3064f);
        }
        path.computeBounds(this.f3080v, true);
    }

    private void i() {
        k kVarY = B().y(new b(-C()));
        this.f3071m = kVarY;
        this.f3076r.e(kVarY, this.f3059a.f3095k, t(), this.f3066h);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f3079u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    public static g m(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(p301w6.a.c(context, p210p6.a.f33898l, g.class.getSimpleName()));
        }
        g gVar = new g();
        gVar.L(context);
        gVar.V(colorStateList);
        gVar.U(f10);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f3062d.cardinality() > 0) {
            Log.w(f3057x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f3059a.f3103s != 0) {
            canvas.drawPath(this.f3065g, this.f3074p.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f3060b[i10].a(this.f3074p, this.f3059a.f3102r, canvas);
            this.f3061c[i10].a(this.f3074p, this.f3059a.f3102r, canvas);
        }
        if (this.f3081w) {
            int iZ = z();
            int iA = A();
            canvas.translate(-iZ, -iA);
            canvas.drawPath(this.f3065g, f3058y);
            canvas.translate(iZ, iA);
        }
    }

    private void o(Canvas canvas) {
        p(canvas, this.f3072n, this.f3065g, this.f3059a.f3085a, s());
    }

    private void p(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f3059a.f3095k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private RectF t() {
        this.f3068j.set(s());
        float fC = C();
        this.f3068j.inset(fC, fC);
        return this.f3068j;
    }

    public int A() {
        c cVar = this.f3059a;
        return (int) (((double) cVar.f3103s) * Math.cos(Math.toRadians(cVar.f3104t)));
    }

    public k B() {
        return this.f3059a.f3085a;
    }

    public ColorStateList D() {
        return this.f3059a.f3091g;
    }

    public float E() {
        return this.f3059a.f3085a.r().a(s());
    }

    public float F() {
        return this.f3059a.f3085a.t().a(s());
    }

    public float G() {
        return this.f3059a.f3100p;
    }

    public float H() {
        return u() + G();
    }

    public void L(Context context) {
        this.f3059a.f3086b = new p327y6.a(context);
        f0();
    }

    public boolean N() {
        p327y6.a aVar = this.f3059a.f3086b;
        return aVar != null && aVar.d();
    }

    public boolean O() {
        return this.f3059a.f3085a.u(s());
    }

    public boolean S() {
        return (O() || this.f3065g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void T(G6.c cVar) {
        setShapeAppearanceModel(this.f3059a.f3085a.x(cVar));
    }

    public void U(float f10) {
        c cVar = this.f3059a;
        if (cVar.f3099o != f10) {
            cVar.f3099o = f10;
            f0();
        }
    }

    public void V(ColorStateList colorStateList) {
        c cVar = this.f3059a;
        if (cVar.f3088d != colorStateList) {
            cVar.f3088d = colorStateList;
            onStateChange(getState());
        }
    }

    public void W(float f10) {
        c cVar = this.f3059a;
        if (cVar.f3095k != f10) {
            cVar.f3095k = f10;
            this.f3063e = true;
            invalidateSelf();
        }
    }

    public void X(int i10, int i11, int i12, int i13) {
        c cVar = this.f3059a;
        if (cVar.f3093i == null) {
            cVar.f3093i = new Rect();
        }
        this.f3059a.f3093i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void Y(float f10) {
        c cVar = this.f3059a;
        if (cVar.f3098n != f10) {
            cVar.f3098n = f10;
            f0();
        }
    }

    public void Z(float f10, int i10) {
        c0(f10);
        b0(ColorStateList.valueOf(i10));
    }

    public void a0(float f10, ColorStateList colorStateList) {
        c0(f10);
        b0(colorStateList);
    }

    public void b0(ColorStateList colorStateList) {
        c cVar = this.f3059a;
        if (cVar.f3089e != colorStateList) {
            cVar.f3089e = colorStateList;
            onStateChange(getState());
        }
    }

    public void c0(float f10) {
        this.f3059a.f3096l = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f3072n.setColorFilter(this.f3077s);
        int alpha = this.f3072n.getAlpha();
        this.f3072n.setAlpha(Q(alpha, this.f3059a.f3097m));
        this.f3073o.setColorFilter(this.f3078t);
        this.f3073o.setStrokeWidth(this.f3059a.f3096l);
        int alpha2 = this.f3073o.getAlpha();
        this.f3073o.setAlpha(Q(alpha2, this.f3059a.f3097m));
        if (this.f3063e) {
            i();
            g(s(), this.f3065g);
            this.f3063e = false;
        }
        P(canvas);
        if (J()) {
            o(canvas);
        }
        if (K()) {
            r(canvas);
        }
        this.f3072n.setAlpha(alpha);
        this.f3073o.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3059a.f3097m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3059a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f3059a.f3101q == 2) {
            return;
        }
        if (O()) {
            outline.setRoundRect(getBounds(), E() * this.f3059a.f3095k);
        } else {
            g(s(), this.f3065g);
            com.google.android.material.drawable.d.i(outline, this.f3065g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f3059a.f3093i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f3069k.set(getBounds());
        g(s(), this.f3065g);
        this.f3070l.setPath(this.f3065g, this.f3069k);
        this.f3069k.op(this.f3070l, Region.Op.DIFFERENCE);
        return this.f3069k;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.f3076r;
        c cVar = this.f3059a;
        lVar.d(cVar.f3085a, cVar.f3095k, rectF, this.f3075q, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f3063e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f3059a.f3091g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f3059a.f3090f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f3059a.f3089e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f3059a.f3088d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    protected int l(int i10) {
        float fH = H() + x();
        p327y6.a aVar = this.f3059a.f3086b;
        return aVar != null ? aVar.c(i10, fH) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f3059a = new c(this.f3059a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f3063e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10 = d0(iArr) || e0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    protected void q(Canvas canvas, Paint paint, Path path, RectF rectF) {
        p(canvas, paint, path, this.f3059a.f3085a, rectF);
    }

    protected void r(Canvas canvas) {
        p(canvas, this.f3073o, this.f3066h, this.f3071m, t());
    }

    protected RectF s() {
        this.f3067i.set(getBounds());
        return this.f3067i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f3059a;
        if (cVar.f3097m != i10) {
            cVar.f3097m = i10;
            M();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3059a.f3087c = colorFilter;
        M();
    }

    @Override // G6.n
    public void setShapeAppearanceModel(k kVar) {
        this.f3059a.f3085a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3059a.f3091g = colorStateList;
        e0();
        M();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f3059a;
        if (cVar.f3092h != mode) {
            cVar.f3092h = mode;
            e0();
            M();
        }
    }

    public float u() {
        return this.f3059a.f3099o;
    }

    public ColorStateList v() {
        return this.f3059a.f3088d;
    }

    public float w() {
        return this.f3059a.f3095k;
    }

    public float x() {
        return this.f3059a.f3098n;
    }

    public int y() {
        return this.f3079u;
    }

    public int z() {
        c cVar = this.f3059a;
        return (int) (((double) cVar.f3103s) * Math.sin(Math.toRadians(cVar.f3104t)));
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    protected g(c cVar) {
        l lVar;
        this.f3060b = new m.g[4];
        this.f3061c = new m.g[4];
        this.f3062d = new BitSet(8);
        this.f3064f = new Matrix();
        this.f3065g = new Path();
        this.f3066h = new Path();
        this.f3067i = new RectF();
        this.f3068j = new RectF();
        this.f3069k = new Region();
        this.f3070l = new Region();
        Paint paint = new Paint(1);
        this.f3072n = paint;
        Paint paint2 = new Paint(1);
        this.f3073o = paint2;
        this.f3074p = new F6.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f3076r = lVar;
        this.f3080v = new RectF();
        this.f3081w = true;
        this.f3059a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        e0();
        d0(getState());
        this.f3075q = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f3085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p327y6.a f3086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorFilter f3087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorStateList f3088d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f3089e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f3090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f3091g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f3092h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Rect f3093i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f3094j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f3095k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f3096l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f3097m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f3098n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f3099o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f3100p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f3101q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f3102r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f3103s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f3104t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f3105u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Paint.Style f3106v;

        public c(k kVar, p327y6.a aVar) {
            this.f3088d = null;
            this.f3089e = null;
            this.f3090f = null;
            this.f3091g = null;
            this.f3092h = PorterDuff.Mode.SRC_IN;
            this.f3093i = null;
            this.f3094j = 1.0f;
            this.f3095k = 1.0f;
            this.f3097m = SetSpanOperation.SPAN_MAX_PRIORITY;
            this.f3098n = 0.0f;
            this.f3099o = 0.0f;
            this.f3100p = 0.0f;
            this.f3101q = 0;
            this.f3102r = 0;
            this.f3103s = 0;
            this.f3104t = 0;
            this.f3105u = false;
            this.f3106v = Paint.Style.FILL_AND_STROKE;
            this.f3085a = kVar;
            this.f3086b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f3063e = true;
            return gVar;
        }

        public c(c cVar) {
            this.f3088d = null;
            this.f3089e = null;
            this.f3090f = null;
            this.f3091g = null;
            this.f3092h = PorterDuff.Mode.SRC_IN;
            this.f3093i = null;
            this.f3094j = 1.0f;
            this.f3095k = 1.0f;
            this.f3097m = SetSpanOperation.SPAN_MAX_PRIORITY;
            this.f3098n = 0.0f;
            this.f3099o = 0.0f;
            this.f3100p = 0.0f;
            this.f3101q = 0;
            this.f3102r = 0;
            this.f3103s = 0;
            this.f3104t = 0;
            this.f3105u = false;
            this.f3106v = Paint.Style.FILL_AND_STROKE;
            this.f3085a = cVar.f3085a;
            this.f3086b = cVar.f3086b;
            this.f3096l = cVar.f3096l;
            this.f3087c = cVar.f3087c;
            this.f3088d = cVar.f3088d;
            this.f3089e = cVar.f3089e;
            this.f3092h = cVar.f3092h;
            this.f3091g = cVar.f3091g;
            this.f3097m = cVar.f3097m;
            this.f3094j = cVar.f3094j;
            this.f3103s = cVar.f3103s;
            this.f3101q = cVar.f3101q;
            this.f3105u = cVar.f3105u;
            this.f3095k = cVar.f3095k;
            this.f3098n = cVar.f3098n;
            this.f3099o = cVar.f3099o;
            this.f3100p = cVar.f3100p;
            this.f3102r = cVar.f3102r;
            this.f3104t = cVar.f3104t;
            this.f3090f = cVar.f3090f;
            this.f3106v = cVar.f3106v;
            if (cVar.f3093i != null) {
                this.f3093i = new Rect(cVar.f3093i);
            }
        }
    }
}
