package com.reactnativepagerview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.facebook.react.uimanager.events.NativeGestureUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f26331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f26334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f26335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26336f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        q.g(context, "context");
        this.f26333c = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private final boolean a(int i10, float f10) {
        int i11 = -((int) Math.signum(f10));
        if (i10 == 0) {
            View child = getChild();
            if (child != null) {
                return child.canScrollHorizontally(i11);
            }
            return false;
        }
        if (i10 != 1) {
            throw new IllegalArgumentException();
        }
        View child2 = getChild();
        if (child2 != null) {
            return child2.canScrollVertically(i11);
        }
        return false;
    }

    private final void b(MotionEvent motionEvent) {
        androidx.viewpager2.widget.f parentViewPager = getParentViewPager();
        Integer numValueOf = parentViewPager != null ? Integer.valueOf(parentViewPager.getOrientation()) : null;
        if (motionEvent.getAction() == 0) {
            this.f26334d = motionEvent.getX();
            this.f26335e = motionEvent.getY();
            if (numValueOf != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 2) {
            float x10 = motionEvent.getX() - this.f26334d;
            float y10 = motionEvent.getY() - this.f26335e;
            boolean z10 = numValueOf != null && numValueOf.intValue() == 0;
            float fAbs = Math.abs(x10) * (z10 ? 0.5f : 1.0f);
            float fAbs2 = Math.abs(y10) * (z10 ? 1.0f : 0.5f);
            int i10 = this.f26333c;
            if (fAbs > i10 || fAbs2 > i10) {
                NativeGestureUtil.notifyNativeGestureStarted(this, motionEvent);
                this.f26336f = true;
                if (numValueOf == null) {
                    return;
                }
                if (z10 == (fAbs2 > fAbs)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    return;
                }
                int iIntValue = numValueOf.intValue();
                if (!z10) {
                    x10 = y10;
                }
                if (a(iIntValue, x10)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x000d, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.viewpager2.widget.f getParentViewPager() {
        /*
            r3 = this;
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.View
            r2 = 0
            if (r1 == 0) goto Lc
            android.view.View r0 = (android.view.View) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L1e
            boolean r1 = r0 instanceof androidx.viewpager2.widget.f
            if (r1 != 0) goto L1e
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto Lc
            android.view.View r0 = (android.view.View) r0
            goto Ld
        L1e:
            boolean r1 = r0 instanceof androidx.viewpager2.widget.f
            if (r1 == 0) goto L25
            androidx.viewpager2.widget.f r0 = (androidx.viewpager2.widget.f) r0
            return r0
        L25:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativepagerview.b.getParentViewPager():androidx.viewpager2.widget.f");
    }

    public final boolean getDidSetInitialIndex() {
        return this.f26332b;
    }

    public final Integer getInitialIndex() {
        return this.f26331a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e10) {
        q.g(e10, "e");
        b(e10);
        return super.onInterceptTouchEvent(e10);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e10) {
        q.g(e10, "e");
        if (e10.getActionMasked() == 1 && this.f26336f) {
            NativeGestureUtil.notifyNativeGestureEnded(this, e10);
            this.f26336f = false;
        }
        return super.onTouchEvent(e10);
    }

    public final void setDidSetInitialIndex(boolean z10) {
        this.f26332b = z10;
    }

    public final void setInitialIndex(Integer num) {
        this.f26331a = num;
    }
}
