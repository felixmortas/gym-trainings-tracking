package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: loaded from: classes2.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f21923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21928f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21929g = true;

    public g(View view) {
        this.f21923a = view;
    }

    void a() {
        View view = this.f21923a;
        AbstractC1099b0.Y(view, this.f21926d - (view.getTop() - this.f21924b));
        View view2 = this.f21923a;
        AbstractC1099b0.X(view2, this.f21927e - (view2.getLeft() - this.f21925c));
    }

    public int b() {
        return this.f21926d;
    }

    void c() {
        this.f21924b = this.f21923a.getTop();
        this.f21925c = this.f21923a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f21929g || this.f21927e == i10) {
            return false;
        }
        this.f21927e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f21928f || this.f21926d == i10) {
            return false;
        }
        this.f21926d = i10;
        a();
        return true;
    }
}
