package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.drawee.drawable.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1387f extends AbstractC1382a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Drawable[] f19417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f19418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f19419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f19420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f19421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f19422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f19423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int[] f19424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int[] f19425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f19426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean[] f19427s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f19428t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private W3.m f19429u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f19430v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f19431w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f19432x;

    public C1387f(Drawable[] drawableArr, boolean z10, int i10) {
        super(drawableArr);
        this.f19432x = true;
        p285v3.k.j(drawableArr.length >= 1, "At least one layer required!");
        this.f19417i = drawableArr;
        this.f19424p = new int[drawableArr.length];
        this.f19425q = new int[drawableArr.length];
        this.f19426r = SetSpanOperation.SPAN_MAX_PRIORITY;
        this.f19427s = new boolean[drawableArr.length];
        this.f19428t = 0;
        this.f19418j = z10;
        this.f19419k = z10 ? 255 : 0;
        this.f19420l = i10;
        q();
    }

    private void g(Canvas canvas, Drawable drawable, int i10) {
        if (drawable == null || i10 <= 0) {
            return;
        }
        this.f19428t++;
        if (this.f19432x) {
            drawable.mutate();
        }
        drawable.setAlpha(i10);
        this.f19428t--;
        drawable.draw(canvas);
    }

    private void n() {
        if (this.f19430v) {
            this.f19430v = false;
            W3.m mVar = this.f19429u;
            if (mVar != null) {
                mVar.c();
            }
        }
    }

    private void o() {
        int i10;
        if (!this.f19430v && (i10 = this.f19420l) >= 0) {
            boolean[] zArr = this.f19427s;
            if (i10 < zArr.length && zArr[i10]) {
                this.f19430v = true;
                W3.m mVar = this.f19429u;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    private void p() {
        if (this.f19431w && this.f19421m == 2 && this.f19427s[this.f19420l]) {
            W3.m mVar = this.f19429u;
            if (mVar != null) {
                mVar.b();
            }
            this.f19431w = false;
        }
    }

    private void q() {
        this.f19421m = 2;
        Arrays.fill(this.f19424p, this.f19419k);
        this.f19424p[0] = 255;
        Arrays.fill(this.f19425q, this.f19419k);
        this.f19425q[0] = 255;
        Arrays.fill(this.f19427s, this.f19418j);
        this.f19427s[0] = true;
    }

    private boolean s(float f10) {
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f19417i.length; i10++) {
            boolean z11 = this.f19427s[i10];
            int i11 = z11 ? 1 : -1;
            int[] iArr = this.f19425q;
            int i12 = (int) (this.f19424p[i10] + (i11 * SetSpanOperation.SPAN_MAX_PRIORITY * f10));
            iArr[i10] = i12;
            if (i12 < 0) {
                iArr[i10] = 0;
            }
            if (iArr[i10] > 255) {
                iArr[i10] = 255;
            }
            if (z11 && iArr[i10] < 255) {
                z10 = false;
            }
            if (!z11 && iArr[i10] > 0) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[LOOP:0: B:25:0x0052->B:27:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[EDGE_INSN: B:33:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0052->B:27:0x0057], SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean zS;
        Drawable[] drawableArr;
        int i10 = this.f19421m;
        int i11 = 0;
        boolean z10 = true;
        if (i10 != 0) {
            if (i10 == 1) {
                p285v3.k.i(this.f19422n > 0);
                zS = s((m() - this.f19423o) / this.f19422n);
                this.f19421m = zS ? 2 : 1;
            }
            while (true) {
                drawableArr = this.f19417i;
                if (i11 < drawableArr.length) {
                    break;
                }
                g(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f19425q[i11] * this.f19426r)) / 255.0d));
                i11++;
            }
            if (z10) {
                invalidateSelf();
            } else {
                n();
                p();
            }
        }
        System.arraycopy(this.f19425q, 0, this.f19424p, 0, this.f19417i.length);
        this.f19423o = m();
        zS = s(this.f19422n == 0 ? 1.0f : 0.0f);
        o();
        this.f19421m = zS ? 2 : 1;
        z10 = zS;
        while (true) {
            drawableArr = this.f19417i;
            if (i11 < drawableArr.length) {
                break;
                break;
            } else {
                g(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f19425q[i11] * this.f19426r)) / 255.0d));
                i11++;
            }
        }
        if (z10) {
            invalidateSelf();
        } else {
            n();
            p();
        }
    }

    public void f() {
        this.f19428t++;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19426r;
    }

    public void h() {
        this.f19428t--;
        invalidateSelf();
    }

    public void i() {
        this.f19421m = 0;
        Arrays.fill(this.f19427s, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f19428t == 0) {
            super.invalidateSelf();
        }
    }

    public void j(int i10) {
        this.f19421m = 0;
        this.f19427s[i10] = true;
        invalidateSelf();
    }

    public void k(int i10) {
        this.f19421m = 0;
        this.f19427s[i10] = false;
        invalidateSelf();
    }

    public void l() {
        this.f19421m = 2;
        for (int i10 = 0; i10 < this.f19417i.length; i10++) {
            this.f19425q[i10] = this.f19427s[i10] ? SetSpanOperation.SPAN_MAX_PRIORITY : 0;
        }
        invalidateSelf();
    }

    protected long m() {
        return SystemClock.uptimeMillis();
    }

    public void r(int i10) {
        this.f19422n = i10;
        if (this.f19421m == 1) {
            this.f19421m = 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f19426r != i10) {
            this.f19426r = i10;
            invalidateSelf();
        }
    }
}
