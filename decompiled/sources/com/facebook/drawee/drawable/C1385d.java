package com.facebook.drawee.drawable;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.drawee.drawable.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1385d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19411a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19412b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorFilter f19413c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19414d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19415e = -1;

    public void a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i10 = this.f19411a;
        if (i10 != -1) {
            drawable.setAlpha(i10);
        }
        if (this.f19412b) {
            drawable.setColorFilter(this.f19413c);
        }
        int i11 = this.f19414d;
        if (i11 != -1) {
            drawable.setDither(i11 != 0);
        }
        int i12 = this.f19415e;
        if (i12 != -1) {
            drawable.setFilterBitmap(i12 != 0);
        }
    }

    public void b(int i10) {
        this.f19411a = i10;
    }

    public void c(ColorFilter colorFilter) {
        this.f19413c = colorFilter;
        this.f19412b = colorFilter != null;
    }

    public void d(boolean z10) {
        this.f19414d = z10 ? 1 : 0;
    }

    public void e(boolean z10) {
        this.f19415e = z10 ? 1 : 0;
    }
}
