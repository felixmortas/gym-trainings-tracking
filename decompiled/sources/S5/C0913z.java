package S5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;

/* JADX INFO: renamed from: S5.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0913z extends Button {
    public C0913z(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    private static final int b(int i10, int i11, int i12, int i13) {
        if (i10 == 0) {
            return i11;
        }
        if (i10 == 1) {
            return i12;
        }
        if (i10 == 2) {
            return i13;
        }
        throw new IllegalStateException("Unknown color scheme: " + i10);
    }

    public final void a(Resources resources, int i10, int i11) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i12 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i12);
        setMinWidth(i12);
        int i13 = N5.b.f5149b;
        int i14 = N5.b.f5150c;
        int iB = b(i11, i13, i14, i14);
        int i15 = N5.b.f5151d;
        int i16 = N5.b.f5152e;
        int iB2 = b(i11, i15, i16, i16);
        if (i10 == 0 || i10 == 1) {
            iB = iB2;
        } else if (i10 != 2) {
            throw new IllegalStateException("Unknown button size: " + i10);
        }
        Drawable drawableR = D.a.r(resources.getDrawable(iB));
        D.a.o(drawableR, resources.getColorStateList(N5.a.f5147c));
        D.a.p(drawableR, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableR);
        int i17 = N5.a.f5145a;
        int i18 = N5.a.f5146b;
        setTextColor((ColorStateList) AbstractC0905q.l(resources.getColorStateList(b(i11, i17, i18, i18))));
        if (i10 == 0) {
            setText(resources.getString(N5.c.f5168p));
        } else if (i10 == 1) {
            setText(resources.getString(N5.c.f5169q));
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Unknown button size: " + i10);
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (X5.g.c(getContext())) {
            setGravity(19);
        }
    }
}
