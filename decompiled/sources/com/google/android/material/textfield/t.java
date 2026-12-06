package com.google.android.material.textfield;

import M.AbstractC0811c;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes2.dex */
abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f22843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final s f22844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f22845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final CheckableImageButton f22846d;

    t(s sVar) {
        this.f22843a = sVar.f22813a;
        this.f22844b = sVar;
        this.f22845c = sVar.getContext();
        this.f22846d = sVar.r();
    }

    void a(Editable editable) {
    }

    void b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    int c() {
        return 0;
    }

    int d() {
        return 0;
    }

    View.OnFocusChangeListener e() {
        return null;
    }

    View.OnClickListener f() {
        return null;
    }

    View.OnFocusChangeListener g() {
        return null;
    }

    AbstractC0811c.a h() {
        return null;
    }

    boolean i(int i10) {
        return true;
    }

    boolean j() {
        return false;
    }

    boolean k() {
        return false;
    }

    boolean l() {
        return false;
    }

    boolean m() {
        return false;
    }

    void n(EditText editText) {
    }

    void p(View view, AccessibilityEvent accessibilityEvent) {
    }

    void q(boolean z10) {
    }

    final void r() {
        this.f22844b.L(false);
    }

    void s() {
    }

    boolean t() {
        return false;
    }

    void u() {
    }

    void o(View view, M.A a10) {
    }
}
