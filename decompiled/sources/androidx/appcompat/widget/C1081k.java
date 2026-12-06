package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1081k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f11751b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C1081k f11752c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private W f11753a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.k$a */
    class a implements W.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f11754a = {p098h.e.f28917R, p098h.e.f28915P, p098h.e.f28919a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f11755b = {p098h.e.f28933o, p098h.e.f28901B, p098h.e.f28938t, p098h.e.f28934p, p098h.e.f28935q, p098h.e.f28937s, p098h.e.f28936r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f11756c = {p098h.e.f28914O, p098h.e.f28916Q, p098h.e.f28929k, p098h.e.f28910K, p098h.e.f28911L, p098h.e.f28912M, p098h.e.f28913N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f11757d = {p098h.e.f28941w, p098h.e.f28927i, p098h.e.f28940v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f11758e = {p098h.e.f28909J, p098h.e.f28918S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f11759f = {p098h.e.f28921c, p098h.e.f28925g, p098h.e.f28922d, p098h.e.f28926h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int iC = c0.c(context, p098h.a.f28871t);
            return new ColorStateList(new int[][]{c0.f11694b, c0.f11697e, c0.f11695c, c0.f11701i}, new int[]{c0.b(context, p098h.a.f28869r), C.c.g(iC, i10), C.c.g(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, c0.c(context, p098h.a.f28868q));
        }

        private ColorStateList j(Context context) {
            return h(context, c0.c(context, p098h.a.f28869r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = c0.e(context, p098h.a.f28873v);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = c0.f11694b;
                iArr2[0] = c0.b(context, p098h.a.f28873v);
                iArr[1] = c0.f11698f;
                iArr2[1] = c0.c(context, p098h.a.f28870s);
                iArr[2] = c0.f11701i;
                iArr2[2] = c0.c(context, p098h.a.f28873v);
            } else {
                int[] iArr3 = c0.f11694b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = c0.f11698f;
                iArr2[1] = c0.c(context, p098h.a.f28870s);
                iArr[2] = c0.f11701i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(W w10, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableI = w10.i(context, p098h.e.f28905F);
            Drawable drawableI2 = w10.i(context, p098h.e.f28906G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (N.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C1081k.f11751b;
            }
            drawable.setColorFilter(C1081k.e(i10, mode));
        }

        @Override // androidx.appcompat.widget.W.c
        public Drawable a(W w10, Context context, int i10) {
            if (i10 == p098h.e.f28928j) {
                return new LayerDrawable(new Drawable[]{w10.i(context, p098h.e.f28927i), w10.i(context, p098h.e.f28929k)});
            }
            if (i10 == p098h.e.f28943y) {
                return l(w10, context, p098h.d.f28893g);
            }
            if (i10 == p098h.e.f28942x) {
                return l(w10, context, p098h.d.f28894h);
            }
            if (i10 == p098h.e.f28944z) {
                return l(w10, context, p098h.d.f28895i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.W.c
        public ColorStateList b(Context context, int i10) {
            if (i10 == p098h.e.f28931m) {
                return p112i.a.a(context, p098h.c.f28883e);
            }
            if (i10 == p098h.e.f28908I) {
                return p112i.a.a(context, p098h.c.f28886h);
            }
            if (i10 == p098h.e.f28907H) {
                return k(context);
            }
            if (i10 == p098h.e.f28924f) {
                return j(context);
            }
            if (i10 == p098h.e.f28920b) {
                return g(context);
            }
            if (i10 == p098h.e.f28923e) {
                return i(context);
            }
            if (i10 == p098h.e.f28903D || i10 == p098h.e.f28904E) {
                return p112i.a.a(context, p098h.c.f28885g);
            }
            if (f(this.f11755b, i10)) {
                return c0.e(context, p098h.a.f28872u);
            }
            if (f(this.f11758e, i10)) {
                return p112i.a.a(context, p098h.c.f28882d);
            }
            if (f(this.f11759f, i10)) {
                return p112i.a.a(context, p098h.c.f28881c);
            }
            if (i10 == p098h.e.f28900A) {
                return p112i.a.a(context, p098h.c.f28884f);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0056  */
        /* JADX WARN: Code duplicated, block: B:28:0x0067  */
        /* JADX WARN: Code duplicated, block: B:30:0x006b A[RETURN] */
        @Override // androidx.appcompat.widget.W.c
        public boolean c(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            PorterDuff.Mode mode = C1081k.f11751b;
            if (!f(this.f11754a, i10)) {
                if (f(this.f11756c, i10)) {
                    i11 = p098h.a.f28870s;
                } else {
                    if (f(this.f11757d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == p098h.e.f28939u) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != p098h.e.f28930l) {
                            i11 = 0;
                            z10 = false;
                            iRound = -1;
                        }
                        z10 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                if (N.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(C1081k.e(c0.c(context, i11), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                return true;
            }
            i11 = p098h.a.f28872u;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            if (N.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(C1081k.e(c0.c(context, i11), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.W.c
        public PorterDuff.Mode d(int i10) {
            if (i10 == p098h.e.f28907H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.W.c
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == p098h.e.f28902C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), c0.c(context, p098h.a.f28872u), C1081k.f11751b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, p098h.a.f28872u), C1081k.f11751b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), c0.c(context, p098h.a.f28870s), C1081k.f11751b);
                return true;
            }
            if (i10 != p098h.e.f28943y && i10 != p098h.e.f28942x && i10 != p098h.e.f28944z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), c0.b(context, p098h.a.f28872u), C1081k.f11751b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, p098h.a.f28870s), C1081k.f11751b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), c0.c(context, p098h.a.f28870s), C1081k.f11751b);
            return true;
        }
    }

    public static synchronized C1081k b() {
        try {
            if (f11752c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11752c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return W.k(i10, mode);
    }

    public static synchronized void h() {
        if (f11752c == null) {
            C1081k c1081k = new C1081k();
            f11752c = c1081k;
            c1081k.f11753a = W.g();
            f11752c.f11753a.t(new a());
        }
    }

    static void i(Drawable drawable, e0 e0Var, int[] iArr) {
        W.v(drawable, e0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f11753a.i(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f11753a.j(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f11753a.l(context, i10);
    }

    public synchronized void g(Context context) {
        this.f11753a.r(context);
    }
}
