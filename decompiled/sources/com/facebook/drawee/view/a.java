package com.facebook.drawee.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.facebook.drawee.view.a$a, reason: collision with other inner class name */
    public static class C0350a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19538b;
    }

    private static boolean a(int i10) {
        return i10 == 0 || i10 == -2;
    }

    public static void b(C0350a c0350a, float f10, ViewGroup.LayoutParams layoutParams, int i10, int i11) {
        if (f10 <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0350a.f19538b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0350a.f19537a) - i10) / f10) + i11), c0350a.f19538b), 1073741824);
        } else if (a(layoutParams.width)) {
            c0350a.f19537a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0350a.f19538b) - i11) * f10) + i10), c0350a.f19537a), 1073741824);
        }
    }
}
