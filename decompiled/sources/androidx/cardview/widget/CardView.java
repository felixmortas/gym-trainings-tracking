package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f11996h = {R.attr.colorBackground};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f11997i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f12002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Rect f12003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f12004g;

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f12005a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(Drawable drawable) {
            this.f12005a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public boolean b() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public Drawable c() {
            return this.f12005a;
        }

        @Override // androidx.cardview.widget.b
        public void d(int i10, int i11, int i12, int i13) {
            CardView.this.f12003f.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.f12002e;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        @Override // androidx.cardview.widget.b
        public boolean e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public View f() {
            return CardView.this;
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        f11997i = aVar;
        aVar.k();
    }

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return f11997i.e(this.f12004g);
    }

    public float getCardElevation() {
        return f11997i.i(this.f12004g);
    }

    public int getContentPaddingBottom() {
        return this.f12002e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f12002e.left;
    }

    public int getContentPaddingRight() {
        return this.f12002e.right;
    }

    public int getContentPaddingTop() {
        return this.f12002e.top;
    }

    public float getMaxCardElevation() {
        return f11997i.d(this.f12004g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f11999b;
    }

    public float getRadius() {
        return f11997i.b(this.f12004g);
    }

    public boolean getUseCompatPadding() {
        return this.f11998a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        c cVar = f11997i;
        if (cVar instanceof androidx.cardview.widget.a) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cVar.l(this.f12004g)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cVar.f(this.f12004g)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        f11997i.m(this.f12004g, ColorStateList.valueOf(i10));
    }

    public void setCardElevation(float f10) {
        f11997i.c(this.f12004g, f10);
    }

    public void setMaxCardElevation(float f10) {
        f11997i.n(this.f12004g, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f12001d = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f12000c = i10;
        super.setMinimumWidth(i10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f11999b) {
            this.f11999b = z10;
            f11997i.g(this.f12004g);
        }
    }

    public void setRadius(float f10) {
        f11997i.a(this.f12004g, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f11998a != z10) {
            this.f11998a = z10;
            f11997i.j(this.f12004g);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p229r.a.f34870a);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f11997i.m(this.f12004g, colorStateList);
    }

    public CardView(Context context, AttributeSet attributeSet, int i10) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f12002e = rect;
        this.f12003f = new Rect();
        a aVar = new a();
        this.f12004g = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p229r.d.f34874a, i10, p229r.c.f34873a);
        if (typedArrayObtainStyledAttributes.hasValue(p229r.d.f34877d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(p229r.d.f34877d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f11996h);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(p229r.b.f34872b);
            } else {
                color = getResources().getColor(p229r.b.f34871a);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(p229r.d.f34878e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(p229r.d.f34879f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(p229r.d.f34880g, 0.0f);
        this.f11998a = typedArrayObtainStyledAttributes.getBoolean(p229r.d.f34882i, false);
        this.f11999b = typedArrayObtainStyledAttributes.getBoolean(p229r.d.f34881h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34883j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34885l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34887n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34886m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34884k, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f12000c = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34875b, 0);
        this.f12001d = typedArrayObtainStyledAttributes.getDimensionPixelSize(p229r.d.f34876c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f11997i.h(aVar, context, colorStateList, dimension, dimension2, f10);
    }
}
