package com.google.android.material.timepicker;

import M.A;
import android.content.Context;
import android.view.View;
import androidx.core.view.C1096a;

/* JADX INFO: loaded from: classes2.dex */
abstract class a extends C1096a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A.a f22955a;

    public a(Context context, int i10) {
        this.f22955a = new A.a(16, context.getString(i10));
    }

    @Override // androidx.core.view.C1096a
    public void onInitializeAccessibilityNodeInfo(View view, A a10) {
        super.onInitializeAccessibilityNodeInfo(view, a10);
        a10.b(this.f22955a);
    }
}
