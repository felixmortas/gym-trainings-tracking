package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: androidx.appcompat.widget.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1084n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f11786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p029c0.f f11787b;

    C1084n(TextView textView) {
        this.f11786a = textView;
        this.f11787b = new p029c0.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f11787b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f11787b.b();
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f11786a.getContext().obtainStyledAttributes(attributeSet, p098h.j.f29179g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(p098h.j.f29249u0) ? typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29249u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f11787b.c(z10);
    }

    void e(boolean z10) {
        this.f11787b.d(z10);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f11787b.e(transformationMethod);
    }
}
