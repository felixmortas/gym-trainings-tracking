package com.google.android.material.snackbar;

import B6.d;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import p210p6.c;
import p210p6.e;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f22664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f22665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeInterpolator f22666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22667d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22666c = d.g(context, p210p6.a.f33870I, p223q6.a.f34719b);
    }

    private static void a(View view, int i10, int i11) {
        if (AbstractC1099b0.U(view)) {
            AbstractC1099b0.C0(view, AbstractC1099b0.E(view), i10, AbstractC1099b0.D(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean b(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f22664a.getPaddingTop() == i11 && this.f22664a.getPaddingBottom() == i12) {
            return z10;
        }
        a(this.f22664a, i11, i12);
        return true;
    }

    public Button getActionView() {
        return this.f22665b;
    }

    public TextView getMessageView() {
        return this.f22664a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22664a = (TextView) findViewById(e.f33998R);
        this.f22665b = (Button) findViewById(e.f33997Q);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(c.f33949e);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(c.f33948d);
        Layout layout = this.f22664a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f22667d <= 0 || this.f22665b.getMeasuredWidth() <= this.f22667d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f22667d = i10;
    }
}
