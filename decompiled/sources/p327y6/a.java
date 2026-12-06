package p327y6;

import C.c;
import D6.b;
import android.content.Context;
import android.graphics.Color;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f38908f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f38909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f38913e;

    public a(Context context) {
        this(b.b(context, p210p6.a.f33902p, false), p301w6.a.b(context, p210p6.a.f33901o, 0), p301w6.a.b(context, p210p6.a.f33900n, 0), p301w6.a.b(context, p210p6.a.f33898l, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i10) {
        return c.k(i10, SetSpanOperation.SPAN_MAX_PRIORITY) == this.f38912d;
    }

    public float a(float f10) {
        float f11 = this.f38913e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float fA = a(f10);
        int iAlpha = Color.alpha(i10);
        int iJ = p301w6.a.j(c.k(i10, SetSpanOperation.SPAN_MAX_PRIORITY), this.f38910b, fA);
        if (fA > 0.0f && (i11 = this.f38911c) != 0) {
            iJ = p301w6.a.i(iJ, c.k(i11, f38908f));
        }
        return c.k(iJ, iAlpha);
    }

    public int c(int i10, float f10) {
        return (this.f38909a && e(i10)) ? b(i10, f10) : i10;
    }

    public boolean d() {
        return this.f38909a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f38909a = z10;
        this.f38910b = i10;
        this.f38911c = i11;
        this.f38912d = i12;
        this.f38913e = f10;
    }
}
