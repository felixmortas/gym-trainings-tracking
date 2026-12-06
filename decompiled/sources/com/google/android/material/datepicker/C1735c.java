package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1735c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C1734b f22302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C1734b f22303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C1734b f22304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final C1734b f22305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final C1734b f22306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C1734b f22307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C1734b f22308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f22309h;

    C1735c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(D6.b.d(context, p210p6.a.f33908v, p.class.getCanonicalName()), p210p6.j.f34217M2);
        this.f22302a = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34249Q2, 0));
        this.f22308g = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34233O2, 0));
        this.f22303b = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34241P2, 0));
        this.f22304c = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34257R2, 0));
        ColorStateList colorStateListA = D6.c.a(context, typedArrayObtainStyledAttributes, p210p6.j.f34265S2);
        this.f22305d = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34281U2, 0));
        this.f22306e = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34273T2, 0));
        this.f22307f = C1734b.a(context, typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34289V2, 0));
        Paint paint = new Paint();
        this.f22309h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
