package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.ui.DefaultTimeBar;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class DefaultTimeBar extends View implements G {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f15154A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f15155B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f15156C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Rect f15157D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ValueAnimator f15158E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f15159F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f15160G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f15161H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f15162I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f15163Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f15164R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f15165S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f15166T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long[] f15167U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean[] f15168V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f15169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f15170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f15171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f15172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f15173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f15174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f15175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f15176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f15177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f15178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Drawable f15179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f15180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f15181m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f15182n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f15183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f15184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f15185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f15186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f15187s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f15188t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final StringBuilder f15189u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Formatter f15190v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f15191w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArraySet f15192x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Point f15193y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f15194z;

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ void c(DefaultTimeBar defaultTimeBar, ValueAnimator valueAnimator) {
        defaultTimeBar.getClass();
        defaultTimeBar.f15159F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        defaultTimeBar.invalidate(defaultTimeBar.f15169a);
    }

    private static int e(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private void f(Canvas canvas) {
        int i10;
        if (this.f15163Q <= 0) {
            return;
        }
        Rect rect = this.f15172d;
        int iP = N.p(rect.right, rect.left, this.f15170b.right);
        int iCenterY = this.f15172d.centerY();
        Drawable drawable = this.f15179k;
        if (drawable == null) {
            if (this.f15161H || isFocused()) {
                i10 = this.f15186r;
            } else {
                i10 = isEnabled() ? this.f15184p : this.f15185q;
            }
            canvas.drawCircle(iP, iCenterY, (int) ((i10 * this.f15159F) / 2.0f), this.f15178j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f15159F)) / 2;
        int intrinsicHeight = ((int) (this.f15179k.getIntrinsicHeight() * this.f15159F)) / 2;
        this.f15179k.setBounds(iP - intrinsicWidth, iCenterY - intrinsicHeight, iP + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f15179k.draw(canvas);
    }

    private void g(Canvas canvas) {
        int iHeight = this.f15170b.height();
        int iCenterY = this.f15170b.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.f15163Q <= 0) {
            Rect rect = this.f15170b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f15175g);
            return;
        }
        Rect rect2 = this.f15171c;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f15170b.left, i12), this.f15172d.right);
        int i13 = this.f15170b.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f15175g);
        }
        int iMax2 = Math.max(i11, this.f15172d.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f15174f);
        }
        if (this.f15172d.width() > 0) {
            Rect rect3 = this.f15172d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f15173e);
        }
        if (this.f15166T == 0) {
            return;
        }
        long[] jArr = (long[]) AbstractC2240a.e(this.f15167U);
        boolean[] zArr = (boolean[]) AbstractC2240a.e(this.f15168V);
        int i14 = this.f15183o / 2;
        for (int i15 = 0; i15 < this.f15166T; i15++) {
            int iWidth = ((int) ((((long) this.f15170b.width()) * N.q(jArr[i15], 0L, this.f15163Q)) / this.f15163Q)) - i14;
            Rect rect4 = this.f15170b;
            int iMin = rect4.left + Math.min(rect4.width() - this.f15183o, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f15183o, i10, zArr[i15] ? this.f15177i : this.f15176h);
        }
    }

    private long getPositionIncrement() {
        long j10 = this.f15155B;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.f15163Q;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.f15154A);
    }

    private String getProgressText() {
        return N.s0(this.f15189u, this.f15190v, this.f15164R);
    }

    private long getScrubberPosition() {
        if (this.f15170b.width() <= 0 || this.f15163Q == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f15172d.width()) * this.f15163Q) / ((long) this.f15170b.width());
    }

    private boolean j(float f10, float f11) {
        return this.f15169a.contains((int) f10, (int) f11);
    }

    private void k(float f10) {
        Rect rect = this.f15172d;
        Rect rect2 = this.f15170b;
        rect.right = N.p((int) f10, rect2.left, rect2.right);
    }

    private static int l(float f10, int i10) {
        return (int) (i10 / f10);
    }

    private Point m(MotionEvent motionEvent) {
        this.f15193y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f15193y;
    }

    private boolean n(long j10) {
        long j11 = this.f15163Q;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.f15161H ? this.f15162I : this.f15164R;
        long jQ = N.q(j12 + j10, 0L, j11);
        if (jQ == j12) {
            return false;
        }
        if (this.f15161H) {
            x(jQ);
        } else {
            t(jQ);
        }
        v();
        return true;
    }

    private boolean o(Drawable drawable) {
        return N.f33109a >= 23 && p(drawable, getLayoutDirection());
    }

    private static boolean p(Drawable drawable, int i10) {
        return N.f33109a >= 23 && drawable.setLayoutDirection(i10);
    }

    private void q(int i10, int i11) {
        Rect rect = this.f15157D;
        if (rect != null && rect.width() == i10 && this.f15157D.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.f15157D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void t(long j10) {
        this.f15162I = j10;
        this.f15161H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f15192x.iterator();
        while (it.hasNext()) {
            ((G.a) it.next()).k(this, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(boolean z10) {
        removeCallbacks(this.f15191w);
        this.f15161H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f15192x.iterator();
        while (it.hasNext()) {
            ((G.a) it.next()).G(this, this.f15162I, z10);
        }
    }

    private void v() {
        this.f15171c.set(this.f15170b);
        this.f15172d.set(this.f15170b);
        long j10 = this.f15161H ? this.f15162I : this.f15164R;
        if (this.f15163Q > 0) {
            int iWidth = (int) ((((long) this.f15170b.width()) * this.f15165S) / this.f15163Q);
            Rect rect = this.f15171c;
            Rect rect2 = this.f15170b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f15170b.width()) * j10) / this.f15163Q);
            Rect rect3 = this.f15172d;
            Rect rect4 = this.f15170b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f15171c;
            int i10 = this.f15170b.left;
            rect5.right = i10;
            this.f15172d.right = i10;
        }
        invalidate(this.f15169a);
    }

    private void w() {
        Drawable drawable = this.f15179k;
        if (drawable != null && drawable.isStateful() && this.f15179k.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void x(long j10) {
        if (this.f15162I == j10) {
            return;
        }
        this.f15162I = j10;
        Iterator it = this.f15192x.iterator();
        while (it.hasNext()) {
            ((G.a) it.next()).D(this, j10);
        }
    }

    @Override // androidx.media3.ui.G
    public void a(G.a aVar) {
        AbstractC2240a.e(aVar);
        this.f15192x.add(aVar);
    }

    @Override // androidx.media3.ui.G
    public void b(long[] jArr, boolean[] zArr, int i10) {
        AbstractC2240a.a(i10 == 0 || !(jArr == null || zArr == null));
        this.f15166T = i10;
        this.f15167U = jArr;
        this.f15168V = zArr;
        v();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        w();
    }

    @Override // androidx.media3.ui.G
    public long getPreferredUpdateDelay() {
        int iL = l(this.f15194z, this.f15170b.width());
        if (iL == 0) {
            return Long.MAX_VALUE;
        }
        long j10 = this.f15163Q;
        if (j10 == 0 || j10 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j10 / ((long) iL);
    }

    public void h(long j10) {
        if (this.f15158E.isStarted()) {
            this.f15158E.cancel();
        }
        this.f15158E.setFloatValues(this.f15159F, 0.0f);
        this.f15158E.setDuration(j10);
        this.f15158E.start();
    }

    public void i(boolean z10) {
        if (this.f15158E.isStarted()) {
            this.f15158E.cancel();
        }
        this.f15160G = z10;
        this.f15159F = 0.0f;
        invalidate(this.f15169a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f15179k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        g(canvas);
        f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.f15161H || z10) {
            return;
        }
        u(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f15163Q <= 0) {
            return;
        }
        if (N.f33109a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f15191w);
                            postDelayed(this.f15191w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f15191w);
                            postDelayed(this.f15191w, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f15161H) {
                            u(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f15161H) {
                u(false);
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.f15160G ? 0 : this.f15187s;
        if (this.f15182n == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f15181m;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f15180l;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f15181m) / 2;
            iMax = (i15 - this.f15180l) / 2;
        }
        this.f15169a.set(paddingLeft, paddingBottom, paddingRight, this.f15181m + paddingBottom);
        Rect rect = this.f15170b;
        Rect rect2 = this.f15169a;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f15180l + iMax);
        if (N.f33109a >= 29) {
            q(i14, i15);
        }
        v();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f15181m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f15181m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        w();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f15179k;
        if (drawable == null || !p(drawable, i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f15163Q > 0) {
            Point pointM = m(motionEvent);
            int i10 = pointM.x;
            int i11 = pointM.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f10 = i10;
                if (j(f10, i11)) {
                    k(f10);
                    t(getScrubberPosition());
                    v();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f15161H) {
                    u(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f15161H) {
                        u(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f15161H) {
                if (i11 < this.f15188t) {
                    int i12 = this.f15156C;
                    k(i12 + ((i10 - i12) / 3));
                } else {
                    this.f15156C = i10;
                    k(i10);
                }
                x(getScrubberPosition());
                v();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.f15163Q <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (n(-getPositionIncrement())) {
                u(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (n(getPositionIncrement())) {
                u(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void r() {
        if (this.f15158E.isStarted()) {
            this.f15158E.cancel();
        }
        this.f15160G = false;
        this.f15159F = 1.0f;
        invalidate(this.f15169a);
    }

    public void s(long j10) {
        if (this.f15158E.isStarted()) {
            this.f15158E.cancel();
        }
        this.f15160G = false;
        this.f15158E.setFloatValues(this.f15159F, 1.0f);
        this.f15158E.setDuration(j10);
        this.f15158E.start();
    }

    public void setAdMarkerColor(int i10) {
        this.f15176h.setColor(i10);
        invalidate(this.f15169a);
    }

    public void setBufferedColor(int i10) {
        this.f15174f.setColor(i10);
        invalidate(this.f15169a);
    }

    @Override // androidx.media3.ui.G
    public void setBufferedPosition(long j10) {
        if (this.f15165S == j10) {
            return;
        }
        this.f15165S = j10;
        v();
    }

    @Override // androidx.media3.ui.G
    public void setDuration(long j10) {
        if (this.f15163Q == j10) {
            return;
        }
        this.f15163Q = j10;
        if (this.f15161H && j10 == -9223372036854775807L) {
            u(true);
        }
        v();
    }

    @Override // android.view.View, androidx.media3.ui.G
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.f15161H || z10) {
            return;
        }
        u(true);
    }

    public void setKeyCountIncrement(int i10) {
        AbstractC2240a.a(i10 > 0);
        this.f15154A = i10;
        this.f15155B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j10) {
        AbstractC2240a.a(j10 > 0);
        this.f15154A = -1;
        this.f15155B = j10;
    }

    public void setPlayedAdMarkerColor(int i10) {
        this.f15177i.setColor(i10);
        invalidate(this.f15169a);
    }

    public void setPlayedColor(int i10) {
        this.f15173e.setColor(i10);
        invalidate(this.f15169a);
    }

    @Override // androidx.media3.ui.G
    public void setPosition(long j10) {
        if (this.f15164R == j10) {
            return;
        }
        this.f15164R = j10;
        setContentDescription(getProgressText());
        v();
    }

    public void setScrubberColor(int i10) {
        this.f15178j.setColor(i10);
        invalidate(this.f15169a);
    }

    public void setUnplayedColor(int i10) {
        this.f15175g.setColor(i10);
        invalidate(this.f15169a);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        this(context, attributeSet, i10, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f15169a = new Rect();
        this.f15170b = new Rect();
        this.f15171c = new Rect();
        this.f15172d = new Rect();
        Paint paint = new Paint();
        this.f15173e = paint;
        Paint paint2 = new Paint();
        this.f15174f = paint2;
        Paint paint3 = new Paint();
        this.f15175g = paint3;
        Paint paint4 = new Paint();
        this.f15176h = paint4;
        Paint paint5 = new Paint();
        this.f15177i = paint5;
        Paint paint6 = new Paint();
        this.f15178j = paint6;
        paint6.setAntiAlias(true);
        this.f15192x = new CopyOnWriteArraySet();
        this.f15193y = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f15194z = f10;
        this.f15188t = e(f10, -50);
        int iE = e(f10, 4);
        int iE2 = e(f10, 26);
        int iE3 = e(f10, 4);
        int iE4 = e(f10, 12);
        int iE5 = e(f10, 0);
        int iE6 = e(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C1.D.f1156e, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C1.D.f1178p);
                this.f15179k = drawable;
                if (drawable != null) {
                    o(drawable);
                    iE2 = Math.max(drawable.getMinimumHeight(), iE2);
                }
                this.f15180l = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1.D.f1164i, iE);
                this.f15181m = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1.D.f1182r, iE2);
                this.f15182n = typedArrayObtainStyledAttributes.getInt(C1.D.f1162h, 0);
                this.f15183o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1.D.f1160g, iE3);
                this.f15184p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1.D.f1180q, iE4);
                this.f15185q = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1.D.f1174n, iE5);
                this.f15186r = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1.D.f1176o, iE6);
                int i12 = typedArrayObtainStyledAttributes.getInt(C1.D.f1170l, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(C1.D.f1172m, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(C1.D.f1166j, -855638017);
                int i15 = typedArrayObtainStyledAttributes.getInt(C1.D.f1184s, 872415231);
                int i16 = typedArrayObtainStyledAttributes.getInt(C1.D.f1158f, -1291845888);
                int i17 = typedArrayObtainStyledAttributes.getInt(C1.D.f1168k, 872414976);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f15180l = iE;
            this.f15181m = iE2;
            this.f15182n = 0;
            this.f15183o = iE3;
            this.f15184p = iE4;
            this.f15185q = iE5;
            this.f15186r = iE6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f15179k = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f15189u = sb2;
        this.f15190v = new Formatter(sb2, Locale.getDefault());
        this.f15191w = new Runnable() { // from class: C1.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f1199a.u(false);
            }
        };
        Drawable drawable2 = this.f15179k;
        if (drawable2 != null) {
            this.f15187s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f15187s = (Math.max(this.f15185q, Math.max(this.f15184p, this.f15186r)) + 1) / 2;
        }
        this.f15159F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f15158E = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: C1.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.c(this.f1200a, valueAnimator2);
            }
        });
        this.f15163Q = -9223372036854775807L;
        this.f15155B = -9223372036854775807L;
        this.f15154A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
