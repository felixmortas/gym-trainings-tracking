package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.appcompat.app.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1068a {
    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z10);

    public abstract int j();

    public abstract Context k();

    public boolean l() {
        return false;
    }

    public void m(Configuration configuration) {
    }

    void n() {
    }

    public abstract boolean o(int i10, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z10);

    public abstract void s(boolean z10);

    public abstract void t(boolean z10);

    public abstract void u(Drawable drawable);

    public abstract void v(boolean z10);

    public abstract void w(CharSequence charSequence);

    public abstract void x(CharSequence charSequence);

    public androidx.appcompat.view.b y(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0218a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10773a;

        public C0218a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10773a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p098h.j.f29243t);
            this.f10773a = typedArrayObtainStyledAttributes.getInt(p098h.j.f29248u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0218a(int i10, int i11) {
            super(i10, i11);
            this.f10773a = 8388627;
        }

        public C0218a(C0218a c0218a) {
            super((ViewGroup.MarginLayoutParams) c0218a);
            this.f10773a = 0;
            this.f10773a = c0218a.f10773a;
        }

        public C0218a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f10773a = 0;
        }
    }
}
