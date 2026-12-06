package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f11730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f11731c;

    private g0(Context context, TypedArray typedArray) {
        this.f11729a = context;
        this.f11730b = typedArray;
    }

    public static g0 t(Context context, int i10, int[] iArr) {
        return new g0(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static g0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new g0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static g0 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new g0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f11730b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f11730b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f11730b.hasValue(i10) || (resourceId = this.f11730b.getResourceId(i10, 0)) == 0 || (colorStateListA = p112i.a.a(this.f11729a, resourceId)) == null) ? this.f11730b.getColorStateList(i10) : colorStateListA;
    }

    public float d(int i10, float f10) {
        return this.f11730b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f11730b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f11730b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f11730b.hasValue(i10) || (resourceId = this.f11730b.getResourceId(i10, 0)) == 0) ? this.f11730b.getDrawable(i10) : p112i.a.b(this.f11729a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f11730b.hasValue(i10) || (resourceId = this.f11730b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return C1081k.b().d(this.f11729a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f11730b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, B.h.e eVar) {
        int resourceId = this.f11730b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f11731c == null) {
            this.f11731c = new TypedValue();
        }
        return B.h.i(this.f11729a, resourceId, this.f11731c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f11730b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f11730b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f11730b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f11730b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f11730b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f11730b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f11730b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f11730b;
    }

    public boolean s(int i10) {
        return this.f11730b.hasValue(i10);
    }

    public void w() {
        this.f11730b.recycle();
    }
}
