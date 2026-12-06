package com.facebook.react.views.switchview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.appcompat.widget.b0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactSwitch extends b0 {
    private boolean allowChange;
    private Integer trackColorForFalse;
    private Integer trackColorForTrue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactSwitch(Context context) {
        super(context);
        q.g(context, "context");
        this.allowChange = true;
    }

    private final ColorStateList createRippleDrawableColorStateList(int i10) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i10});
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        setBackground(new RippleDrawable(createRippleDrawableColorStateList(i10), new ColorDrawable(i10), null));
    }

    @Override // androidx.appcompat.widget.b0, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.allowChange || isChecked() == z10) {
            super.setChecked(isChecked());
            return;
        }
        this.allowChange = false;
        super.setChecked(z10);
        setTrackColor(z10);
    }

    public final void setColor(Drawable drawable, Integer num) {
        q.g(drawable, "drawable");
        if (num == null) {
            drawable.clearColorFilter();
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void setOn(boolean z10) {
        if (isChecked() != z10) {
            super.setChecked(z10);
            setTrackColor(z10);
        }
        this.allowChange = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        q.f(thumbDrawable, "getThumbDrawable(...)");
        setColor(thumbDrawable, num);
        if (num == null || !(super.getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateListCreateRippleDrawableColorStateList = createRippleDrawableColorStateList(num.intValue());
        Drawable background = super.getBackground();
        q.e(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        ((RippleDrawable) background).setColor(colorStateListCreateRippleDrawableColorStateList);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        q.f(trackDrawable, "getTrackDrawable(...)");
        setColor(trackDrawable, num);
    }

    public final void setTrackColorForFalse(Integer num) {
        if (q.b(num, this.trackColorForFalse)) {
            return;
        }
        this.trackColorForFalse = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.trackColorForFalse);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (q.b(num, this.trackColorForTrue)) {
            return;
        }
        this.trackColorForTrue = num;
        if (isChecked()) {
            setTrackColor(this.trackColorForTrue);
        }
    }

    private final void setTrackColor(boolean z10) {
        Integer num = this.trackColorForTrue;
        if (num == null && this.trackColorForFalse == null) {
            return;
        }
        if (!z10) {
            num = this.trackColorForFalse;
        }
        setTrackColor(num);
    }
}
