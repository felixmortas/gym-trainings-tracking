package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
abstract class F {
    public static /* synthetic */ boolean a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return !(obj instanceof p178n0.e);
    }

    public static void c(n0.a.b bVar) {
        bVar.b();
        if (bVar.e() instanceof Spanned) {
            if (!(bVar.e() instanceof Spannable)) {
                bVar.o(SpannableString.valueOf(bVar.e()));
            }
            e((Spannable) AbstractC2240a.e(bVar.e()), new K6.n() { // from class: androidx.media3.ui.D
                @Override // K6.n
                public final boolean apply(Object obj) {
                    return F.b(obj);
                }
            });
        }
        d(bVar);
    }

    public static void d(n0.a.b bVar) {
        bVar.q(-3.4028235E38f, androidx.customview.widget.a.INVALID_ID);
        if (bVar.e() instanceof Spanned) {
            if (!(bVar.e() instanceof Spannable)) {
                bVar.o(SpannableString.valueOf(bVar.e()));
            }
            e((Spannable) AbstractC2240a.e(bVar.e()), new K6.n() { // from class: androidx.media3.ui.E
                @Override // K6.n
                public final boolean apply(Object obj) {
                    return F.a(obj);
                }
            });
        }
    }

    private static void e(Spannable spannable, K6.n nVar) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (nVar.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float f(int i10, float f10, int i11, int i12) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 == 0) {
            f11 = i12;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i11;
        }
        return f10 * f11;
    }
}
