package androidx.vectordrawable.graphics.drawable;

import B.k;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.SentryLockReason;
import io.sentry.protocol.ViewHierarchyNode;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f extends androidx.vectordrawable.graphics.drawable.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f16282k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f16283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuffColorFilter f16284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorFilter f16285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable.ConstantState f16288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f16289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Matrix f16290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Rect f16291j;

    private static class b extends AbstractC0286f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f16318b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f16317a = C.f.d(string2);
            }
            this.f16319c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.AbstractC0286f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.h(xmlPullParser, "pathData")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f16255d);
                f(typedArrayI, xmlPullParser);
                typedArrayI.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f16339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f16340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f16341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f16342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f16343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f16344g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f16345h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f16346i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f16347j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f16348k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f16349l;

        public h(h hVar) {
            this.f16340c = null;
            this.f16341d = f.f16282k;
            if (hVar != null) {
                this.f16338a = hVar.f16338a;
                g gVar = new g(hVar.f16339b);
                this.f16339b = gVar;
                if (hVar.f16339b.f16326e != null) {
                    gVar.f16326e = new Paint(hVar.f16339b.f16326e);
                }
                if (hVar.f16339b.f16325d != null) {
                    this.f16339b.f16325d = new Paint(hVar.f16339b.f16325d);
                }
                this.f16340c = hVar.f16340c;
                this.f16341d = hVar.f16341d;
                this.f16342e = hVar.f16342e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f16343f.getWidth() && i11 == this.f16343f.getHeight();
        }

        public boolean b() {
            return !this.f16348k && this.f16344g == this.f16340c && this.f16345h == this.f16341d && this.f16347j == this.f16342e && this.f16346i == this.f16339b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f16343f == null || !a(i10, i11)) {
                this.f16343f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f16348k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f16343f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f16349l == null) {
                Paint paint = new Paint();
                this.f16349l = paint;
                paint.setFilterBitmap(true);
            }
            this.f16349l.setAlpha(this.f16339b.getRootAlpha());
            this.f16349l.setColorFilter(colorFilter);
            return this.f16349l;
        }

        public boolean f() {
            return this.f16339b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f16339b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f16338a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f16339b.g(iArr);
            this.f16348k |= zG;
            return zG;
        }

        public void i() {
            this.f16344g = this.f16340c;
            this.f16345h = this.f16341d;
            this.f16346i = this.f16339b.getRootAlpha();
            this.f16347j = this.f16342e;
            this.f16348k = false;
        }

        public void j(int i10, int i11) {
            this.f16343f.eraseColor(0);
            this.f16339b.b(new Canvas(this.f16343f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }

        public h() {
            this.f16340c = null;
            this.f16341d = f.f16282k;
            this.f16339b = new g();
        }
    }

    f() {
        this.f16287f = true;
        this.f16289h = new float[9];
        this.f16290i = new Matrix();
        this.f16291j = new Rect();
        this.f16283b = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static f b(Resources resources, int i10, Resources.Theme theme) {
        f fVar = new f();
        fVar.f16281a = B.h.f(resources, i10, theme);
        fVar.f16288g = new i(fVar.f16281a.getConstantState());
        return fVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f16283b;
        g gVar = hVar.f16339b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f16329h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f16305b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f16337p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f16338a = cVar.f16320d | hVar.f16338a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f16305b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f16337p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f16338a = bVar.f16320d | hVar.f16338a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f16305b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f16337p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f16338a = dVar2.f16314k | hVar.f16338a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean e() {
        return isAutoMirrored() && D.a.f(this) == 1;
    }

    private static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case SentryLockReason.ANY /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f16283b;
        g gVar = hVar.f16339b;
        hVar.f16341d = f(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f16340c = colorStateListC;
        }
        hVar.f16342e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f16342e);
        gVar.f16332k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f16332k);
        float f10 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f16333l);
        gVar.f16333l = f10;
        if (gVar.f16332k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f16330i = typedArray.getDimension(3, gVar.f16330i);
        float dimension = typedArray.getDimension(2, gVar.f16331j);
        gVar.f16331j = dimension;
        if (gVar.f16330i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.f(typedArray, xmlPullParser, ViewHierarchyNode.JsonKeys.ALPHA, 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f16335n = string;
            gVar.f16337p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    Object c(String str) {
        return this.f16283b.f16339b.f16337p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f16281a;
        if (drawable == null) {
            return false;
        }
        D.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f16291j);
        if (this.f16291j.width() <= 0 || this.f16291j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f16285d;
        if (colorFilter == null) {
            colorFilter = this.f16284c;
        }
        canvas.getMatrix(this.f16290i);
        this.f16290i.getValues(this.f16289h);
        float fAbs = Math.abs(this.f16289h[0]);
        float fAbs2 = Math.abs(this.f16289h[4]);
        float fAbs3 = Math.abs(this.f16289h[1]);
        float fAbs4 = Math.abs(this.f16289h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f16291j.width() * fAbs);
        int iHeight = (int) (this.f16291j.height() * fAbs2);
        int iMin = Math.min(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE, iWidth);
        int iMin2 = Math.min(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f16291j;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f16291j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f16291j.offsetTo(0, 0);
        this.f16283b.c(iMin, iMin2);
        if (!this.f16287f) {
            this.f16283b.j(iMin, iMin2);
        } else if (!this.f16283b.b()) {
            this.f16283b.j(iMin, iMin2);
            this.f16283b.i();
        }
        this.f16283b.d(canvas, colorFilter, this.f16291j);
        canvas.restoreToCount(iSave);
    }

    void g(boolean z10) {
        this.f16287f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f16281a;
        return drawable != null ? D.a.d(drawable) : this.f16283b.f16339b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f16281a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f16283b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f16281a;
        return drawable != null ? D.a.e(drawable) : this.f16285d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f16281a != null) {
            return new i(this.f16281a.getConstantState());
        }
        this.f16283b.f16338a = getChangingConfigurations();
        return this.f16283b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f16281a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f16283b.f16339b.f16331j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f16281a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f16283b.f16339b.f16330i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f16281a;
        return drawable != null ? D.a.h(drawable) : this.f16283b.f16342e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f16283b;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f16283b.f16340c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f16286e && super.mutate() == this) {
            this.f16283b = new h(this.f16283b);
            this.f16286e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f16283b;
        ColorStateList colorStateList = hVar.f16340c;
        if (colorStateList == null || (mode = hVar.f16341d) == null) {
            z10 = false;
        } else {
            this.f16284c = i(this.f16284c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f16283b.f16339b.getRootAlpha() != i10) {
            this.f16283b.f16339b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            D.a.j(drawable, z10);
        } else {
            this.f16283b.f16342e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            D.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            D.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f16283b;
        if (hVar.f16340c != colorStateList) {
            hVar.f16340c = colorStateList;
            this.f16284c = i(this.f16284c, colorStateList, hVar.f16341d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            D.a.p(drawable, mode);
            return;
        }
        h hVar = this.f16283b;
        if (hVar.f16341d != mode) {
            hVar.f16341d = mode;
            this.f16284c = i(this.f16284c, hVar.f16340c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f16281a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f16350a;

        public i(Drawable.ConstantState constantState) {
            this.f16350a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f16350a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f16350a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f16281a = (VectorDrawable) this.f16350a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f16281a = (VectorDrawable) this.f16350a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f16281a = (VectorDrawable) this.f16350a.newDrawable(resources, theme);
            return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f16285d = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$f, reason: collision with other inner class name */
    private static abstract class AbstractC0286f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected C.f.b[] f16317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f16318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f16320d;

        public AbstractC0286f() {
            super();
            this.f16317a = null;
            this.f16319c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            C.f.b[] bVarArr = this.f16317a;
            if (bVarArr != null) {
                C.f.b.h(bVarArr, path);
            }
        }

        public C.f.b[] getPathData() {
            return this.f16317a;
        }

        public String getPathName() {
            return this.f16318b;
        }

        public void setPathData(C.f.b[] bVarArr) {
            if (C.f.b(this.f16317a, bVarArr)) {
                C.f.k(this.f16317a, bVarArr);
            } else {
                this.f16317a = C.f.f(bVarArr);
            }
        }

        public AbstractC0286f(AbstractC0286f abstractC0286f) {
            super();
            this.f16317a = null;
            this.f16319c = 0;
            this.f16318b = abstractC0286f.f16318b;
            this.f16320d = abstractC0286f.f16320d;
            this.f16317a = C.f.f(abstractC0286f.f16317a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f16281a;
        if (drawable != null) {
            D.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f16283b;
        hVar.f16339b = new g();
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f16252a);
        h(typedArrayI, xmlPullParser, theme);
        typedArrayI.recycle();
        hVar.f16338a = getChangingConfigurations();
        hVar.f16348k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f16284c = i(this.f16284c, hVar.f16340c, hVar.f16341d);
    }

    f(h hVar) {
        this.f16287f = true;
        this.f16289h = new float[9];
        this.f16290i = new Matrix();
        this.f16291j = new Rect();
        this.f16283b = hVar;
        this.f16284c = i(this.f16284c, hVar.f16340c, hVar.f16341d);
    }

    private static class c extends AbstractC0286f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f16292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        B.d f16293f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f16294g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        B.d f16295h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f16296i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f16297j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f16298k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f16299l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f16300m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f16301n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f16302o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f16303p;

        c() {
            this.f16294g = 0.0f;
            this.f16296i = 1.0f;
            this.f16297j = 1.0f;
            this.f16298k = 0.0f;
            this.f16299l = 1.0f;
            this.f16300m = 0.0f;
            this.f16301n = Paint.Cap.BUTT;
            this.f16302o = Paint.Join.MITER;
            this.f16303p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f16292e = null;
            if (k.h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f16318b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f16317a = C.f.d(string2);
                }
                this.f16295h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f16297j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f16297j);
                this.f16301n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f16301n);
                this.f16302o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f16302o);
                this.f16303p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f16303p);
                this.f16293f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f16296i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f16296i);
                this.f16294g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f16294g);
                this.f16299l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f16299l);
                this.f16300m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f16300m);
                this.f16298k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f16298k);
                this.f16319c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f16319c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            return this.f16295h.i() || this.f16293f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            return this.f16293f.j(iArr) | this.f16295h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f16254c);
            h(typedArrayI, xmlPullParser, theme);
            typedArrayI.recycle();
        }

        float getFillAlpha() {
            return this.f16297j;
        }

        int getFillColor() {
            return this.f16295h.e();
        }

        float getStrokeAlpha() {
            return this.f16296i;
        }

        int getStrokeColor() {
            return this.f16293f.e();
        }

        float getStrokeWidth() {
            return this.f16294g;
        }

        float getTrimPathEnd() {
            return this.f16299l;
        }

        float getTrimPathOffset() {
            return this.f16300m;
        }

        float getTrimPathStart() {
            return this.f16298k;
        }

        void setFillAlpha(float f10) {
            this.f16297j = f10;
        }

        void setFillColor(int i10) {
            this.f16295h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f16296i = f10;
        }

        void setStrokeColor(int i10) {
            this.f16293f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f16294g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f16299l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f16300m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f16298k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f16294g = 0.0f;
            this.f16296i = 1.0f;
            this.f16297j = 1.0f;
            this.f16298k = 0.0f;
            this.f16299l = 1.0f;
            this.f16300m = 0.0f;
            this.f16301n = Paint.Cap.BUTT;
            this.f16302o = Paint.Join.MITER;
            this.f16303p = 4.0f;
            this.f16292e = cVar.f16292e;
            this.f16293f = cVar.f16293f;
            this.f16294g = cVar.f16294g;
            this.f16296i = cVar.f16296i;
            this.f16295h = cVar.f16295h;
            this.f16319c = cVar.f16319c;
            this.f16297j = cVar.f16297j;
            this.f16298k = cVar.f16298k;
            this.f16299l = cVar.f16299l;
            this.f16300m = cVar.f16300m;
            this.f16301n = cVar.f16301n;
            this.f16302o = cVar.f16302o;
            this.f16303p = cVar.f16303p;
        }
    }

    private static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f16321q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f16322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f16323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f16324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f16325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f16326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f16327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16328g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f16329h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f16330i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f16331j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f16332k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f16333l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f16334m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f16335n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f16336o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final p242s.a f16337p;

        public g() {
            this.f16324c = new Matrix();
            this.f16330i = 0.0f;
            this.f16331j = 0.0f;
            this.f16332k = 0.0f;
            this.f16333l = 0.0f;
            this.f16334m = SetSpanOperation.SPAN_MAX_PRIORITY;
            this.f16335n = null;
            this.f16336o = null;
            this.f16337p = new p242s.a();
            this.f16329h = new d();
            this.f16322a = new Path();
            this.f16323b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f16304a.set(matrix);
            dVar2.f16304a.preConcat(dVar2.f16313j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f16305b.size()) {
                e eVar = (e) dVar2.f16305b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f16304a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof AbstractC0286f) {
                    d(dVar2, (AbstractC0286f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, AbstractC0286f abstractC0286f, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f16332k;
            float f11 = i11 / this.f16333l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f16304a;
            this.f16324c.set(matrix);
            this.f16324c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            abstractC0286f.d(this.f16322a);
            Path path = this.f16322a;
            this.f16323b.reset();
            if (abstractC0286f.c()) {
                this.f16323b.setFillType(abstractC0286f.f16319c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f16323b.addPath(path, this.f16324c);
                canvas.clipPath(this.f16323b);
                return;
            }
            c cVar = (c) abstractC0286f;
            float f12 = cVar.f16298k;
            if (f12 != 0.0f || cVar.f16299l != 1.0f) {
                float f13 = cVar.f16300m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f16299l + f13) % 1.0f;
                if (this.f16327f == null) {
                    this.f16327f = new PathMeasure();
                }
                this.f16327f.setPath(this.f16322a, false);
                float length = this.f16327f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f16327f.getSegment(f16, length, path, true);
                    this.f16327f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f16327f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f16323b.addPath(path, this.f16324c);
            if (cVar.f16295h.l()) {
                B.d dVar2 = cVar.f16295h;
                if (this.f16326e == null) {
                    Paint paint = new Paint(1);
                    this.f16326e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f16326e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f16324c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f16297j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(SetSpanOperation.SPAN_MAX_PRIORITY);
                    paint2.setColor(f.a(dVar2.e(), cVar.f16297j));
                }
                paint2.setColorFilter(colorFilter);
                this.f16323b.setFillType(cVar.f16319c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f16323b, paint2);
            }
            if (cVar.f16293f.l()) {
                B.d dVar3 = cVar.f16293f;
                if (this.f16325d == null) {
                    Paint paint3 = new Paint(1);
                    this.f16325d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f16325d;
                Paint.Join join = cVar.f16302o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f16301n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f16303p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f16324c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f16296i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(SetSpanOperation.SPAN_MAX_PRIORITY);
                    paint4.setColor(f.a(dVar3.e(), cVar.f16296i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f16294g * fMin * fE);
                canvas.drawPath(this.f16323b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f16329h, f16321q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f16336o == null) {
                this.f16336o = Boolean.valueOf(this.f16329h.a());
            }
            return this.f16336o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f16329h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f16334m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f16334m = i10;
        }

        public g(g gVar) {
            this.f16324c = new Matrix();
            this.f16330i = 0.0f;
            this.f16331j = 0.0f;
            this.f16332k = 0.0f;
            this.f16333l = 0.0f;
            this.f16334m = SetSpanOperation.SPAN_MAX_PRIORITY;
            this.f16335n = null;
            this.f16336o = null;
            p242s.a aVar = new p242s.a();
            this.f16337p = aVar;
            this.f16329h = new d(gVar.f16329h, aVar);
            this.f16322a = new Path(gVar.f16322a);
            this.f16323b = new Path(gVar.f16323b);
            this.f16330i = gVar.f16330i;
            this.f16331j = gVar.f16331j;
            this.f16332k = gVar.f16332k;
            this.f16333l = gVar.f16333l;
            this.f16328g = gVar.f16328g;
            this.f16334m = gVar.f16334m;
            this.f16335n = gVar.f16335n;
            String str = gVar.f16335n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f16336o = gVar.f16336o;
        }
    }

    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f16304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f16305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f16306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f16307d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f16308e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f16309f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f16310g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f16311h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f16312i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f16313j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f16314k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f16315l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f16316m;

        public d(d dVar, p242s.a aVar) {
            AbstractC0286f bVar;
            super();
            this.f16304a = new Matrix();
            this.f16305b = new ArrayList();
            this.f16306c = 0.0f;
            this.f16307d = 0.0f;
            this.f16308e = 0.0f;
            this.f16309f = 1.0f;
            this.f16310g = 1.0f;
            this.f16311h = 0.0f;
            this.f16312i = 0.0f;
            Matrix matrix = new Matrix();
            this.f16313j = matrix;
            this.f16316m = null;
            this.f16306c = dVar.f16306c;
            this.f16307d = dVar.f16307d;
            this.f16308e = dVar.f16308e;
            this.f16309f = dVar.f16309f;
            this.f16310g = dVar.f16310g;
            this.f16311h = dVar.f16311h;
            this.f16312i = dVar.f16312i;
            this.f16315l = dVar.f16315l;
            String str = dVar.f16316m;
            this.f16316m = str;
            this.f16314k = dVar.f16314k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f16313j);
            ArrayList arrayList = dVar.f16305b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f16305b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f16305b.add(bVar);
                    Object obj2 = bVar.f16318b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f16313j.reset();
            this.f16313j.postTranslate(-this.f16307d, -this.f16308e);
            this.f16313j.postScale(this.f16309f, this.f16310g);
            this.f16313j.postRotate(this.f16306c, 0.0f, 0.0f);
            this.f16313j.postTranslate(this.f16311h + this.f16307d, this.f16312i + this.f16308e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f16315l = null;
            this.f16306c = k.f(typedArray, xmlPullParser, ViewProps.ROTATION, 5, this.f16306c);
            this.f16307d = typedArray.getFloat(1, this.f16307d);
            this.f16308e = typedArray.getFloat(2, this.f16308e);
            this.f16309f = k.f(typedArray, xmlPullParser, ViewProps.SCALE_X, 3, this.f16309f);
            this.f16310g = k.f(typedArray, xmlPullParser, ViewProps.SCALE_Y, 4, this.f16310g);
            this.f16311h = k.f(typedArray, xmlPullParser, ViewProps.TRANSLATE_X, 6, this.f16311h);
            this.f16312i = k.f(typedArray, xmlPullParser, ViewProps.TRANSLATE_Y, 7, this.f16312i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f16316m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f16305b.size(); i10++) {
                if (((e) this.f16305b.get(i10)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f16305b.size(); i10++) {
                zB |= ((e) this.f16305b.get(i10)).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f16253b);
            e(typedArrayI, xmlPullParser);
            typedArrayI.recycle();
        }

        public String getGroupName() {
            return this.f16316m;
        }

        public Matrix getLocalMatrix() {
            return this.f16313j;
        }

        public float getPivotX() {
            return this.f16307d;
        }

        public float getPivotY() {
            return this.f16308e;
        }

        public float getRotation() {
            return this.f16306c;
        }

        public float getScaleX() {
            return this.f16309f;
        }

        public float getScaleY() {
            return this.f16310g;
        }

        public float getTranslateX() {
            return this.f16311h;
        }

        public float getTranslateY() {
            return this.f16312i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f16307d) {
                this.f16307d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f16308e) {
                this.f16308e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f16306c) {
                this.f16306c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f16309f) {
                this.f16309f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f16310g) {
                this.f16310g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f16311h) {
                this.f16311h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f16312i) {
                this.f16312i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f16304a = new Matrix();
            this.f16305b = new ArrayList();
            this.f16306c = 0.0f;
            this.f16307d = 0.0f;
            this.f16308e = 0.0f;
            this.f16309f = 1.0f;
            this.f16310g = 1.0f;
            this.f16311h = 0.0f;
            this.f16312i = 0.0f;
            this.f16313j = new Matrix();
            this.f16316m = null;
        }
    }
}
