package com.yalantis.ucrop.view.widget;

import M9.a;
import M9.b;
import M9.h;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.C;
import androidx.core.content.c;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class AspectRatioTextView extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f27297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f27298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f27299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f27301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f27302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f27303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f27304h;

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void f(int i10) {
        Paint paint = this.f27299c;
        if (paint != null) {
            paint.setColor(i10);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{0}}, new int[]{i10, c.c(getContext(), a.f4797j)}));
    }

    private void h(TypedArray typedArray) {
        setGravity(1);
        this.f27302f = typedArray.getString(h.f4851b);
        this.f27303g = typedArray.getFloat(h.f4852c, 0.0f);
        float f10 = typedArray.getFloat(h.f4853d, 0.0f);
        this.f27304h = f10;
        float f11 = this.f27303g;
        if (f11 == 0.0f || f10 == 0.0f) {
            this.f27301e = 0.0f;
        } else {
            this.f27301e = f11 / f10;
        }
        this.f27300d = getContext().getResources().getDimensionPixelSize(b.f4808i);
        Paint paint = new Paint(1);
        this.f27299c = paint;
        paint.setStyle(Paint.Style.FILL);
        i();
        f(getResources().getColor(a.f4798k));
        typedArray.recycle();
    }

    private void i() {
        if (TextUtils.isEmpty(this.f27302f)) {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f27303g), Integer.valueOf((int) this.f27304h)));
        } else {
            setText(this.f27302f);
        }
    }

    private void j() {
        if (this.f27301e != 0.0f) {
            float f10 = this.f27303g;
            float f11 = this.f27304h;
            this.f27303g = f11;
            this.f27304h = f10;
            this.f27301e = f11 / f10;
        }
    }

    public float g(boolean z10) {
        if (z10) {
            j();
            i();
        }
        return this.f27301e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f27298b);
            Rect rect = this.f27298b;
            float f10 = (rect.right - rect.left) / 2.0f;
            float f11 = rect.bottom - (rect.top / 2.0f);
            int i10 = this.f27300d;
            canvas.drawCircle(f10, f11 - (i10 * 1.5f), i10 / 2.0f, this.f27299c);
        }
    }

    public void setActiveColor(int i10) {
        f(i10);
        invalidate();
    }

    public void setAspectRatio(O9.a aVar) {
        this.f27302f = aVar.d();
        this.f27303g = aVar.j();
        float fO = aVar.o();
        this.f27304h = fO;
        float f10 = this.f27303g;
        if (f10 == 0.0f || fO == 0.0f) {
            this.f27301e = 0.0f;
        } else {
            this.f27301e = f10 / fO;
        }
        i();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27297a = 1.5f;
        this.f27298b = new Rect();
        h(context.obtainStyledAttributes(attributeSet, h.f4850a));
    }
}
