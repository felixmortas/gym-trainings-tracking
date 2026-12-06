package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1734b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f22296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f22297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f22298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f22299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final G6.k f22301f;

    private C1734b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, G6.k kVar, Rect rect) {
        L.g.d(rect.left);
        L.g.d(rect.top);
        L.g.d(rect.right);
        L.g.d(rect.bottom);
        this.f22296a = rect;
        this.f22297b = colorStateList2;
        this.f22298c = colorStateList;
        this.f22299d = colorStateList3;
        this.f22300e = i10;
        this.f22301f = kVar;
    }

    static C1734b a(Context context, int i10) {
        L.g.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, p210p6.j.f34297W2);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(p210p6.j.f34305X2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p210p6.j.f34321Z2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p210p6.j.f34313Y2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p210p6.j.f34330a3, 0));
        ColorStateList colorStateListA = D6.c.a(context, typedArrayObtainStyledAttributes, p210p6.j.f34339b3);
        ColorStateList colorStateListA2 = D6.c.a(context, typedArrayObtainStyledAttributes, p210p6.j.f34384g3);
        ColorStateList colorStateListA3 = D6.c.a(context, typedArrayObtainStyledAttributes, p210p6.j.f34366e3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p210p6.j.f34375f3, 0);
        G6.k kVarM = G6.k.b(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34348c3, 0), typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34357d3, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new C1734b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    int b() {
        return this.f22296a.bottom;
    }

    int c() {
        return this.f22296a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        G6.g gVar = new G6.g();
        G6.g gVar2 = new G6.g();
        gVar.setShapeAppearanceModel(this.f22301f);
        gVar2.setShapeAppearanceModel(this.f22301f);
        if (colorStateList == null) {
            colorStateList = this.f22298c;
        }
        gVar.V(colorStateList);
        gVar.a0(this.f22300e, this.f22299d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f22297b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f22297b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f22296a;
        AbstractC1099b0.r0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
