package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1083m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f11783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p029c0.a f11784b;

    C1083m(EditText editText) {
        this.f11783a = editText;
        this.f11784b = new p029c0.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f11784b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    boolean c() {
        return this.f11784b.b();
    }

    void d(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f11783a.getContext().obtainStyledAttributes(attributeSet, p098h.j.f29179g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(p098h.j.f29249u0) ? typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29249u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            f(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection e(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f11784b.c(inputConnection, editorInfo);
    }

    void f(boolean z10) {
        this.f11784b.d(z10);
    }
}
