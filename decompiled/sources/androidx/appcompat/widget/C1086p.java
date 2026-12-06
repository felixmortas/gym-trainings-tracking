package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: renamed from: androidx.appcompat.widget.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1086p extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1075e f11801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1087q f11802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11803c;

    public C1086p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28877z);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            c1075e.b();
        }
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            c1087q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            return c1075e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            return c1075e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            return c1087q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            return c1087q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f11802b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            c1075e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            c1075e.g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            c1087q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C1087q c1087q = this.f11802b;
        if (c1087q != null && drawable != null && !this.f11803c) {
            c1087q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C1087q c1087q2 = this.f11802b;
        if (c1087q2 != null) {
            c1087q2.c();
            if (this.f11803c) {
                return;
            }
            this.f11802b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f11803c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f11802b.i(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            c1087q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            c1075e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1075e c1075e = this.f11801a;
        if (c1075e != null) {
            c1075e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            c1087q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1087q c1087q = this.f11802b;
        if (c1087q != null) {
            c1087q.k(mode);
        }
    }

    public C1086p(Context context, AttributeSet attributeSet, int i10) {
        super(d0.b(context), attributeSet, i10);
        this.f11803c = false;
        c0.a(this, getContext());
        C1075e c1075e = new C1075e(this);
        this.f11801a = c1075e;
        c1075e.e(attributeSet, i10);
        C1087q c1087q = new C1087q(this);
        this.f11802b = c1087q;
        c1087q.g(attributeSet, i10);
    }
}
