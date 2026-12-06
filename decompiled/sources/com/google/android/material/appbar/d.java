package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes2.dex */
abstract class d extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f21906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f21907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f21912j;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f21913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f21914b;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f21913a = coordinatorLayout;
            this.f21914b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f21914b == null || (overScroller = d.this.f21907e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                d.this.N(this.f21913a, this.f21914b);
                return;
            }
            d dVar = d.this;
            dVar.P(this.f21913a, this.f21914b, dVar.f21907e.getCurrY());
            AbstractC1099b0.f0(this.f21914b, this);
        }
    }

    public d() {
        this.f21909g = -1;
        this.f21911i = -1;
    }

    private void I() {
        if (this.f21912j == null) {
            this.f21912j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f21912j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f21912j.computeCurrentVelocity(1000);
                J(coordinatorLayout, view, -L(view), 0, this.f21912j.getYVelocity(this.f21909g));
                z10 = true;
            }
            this.f21908f = false;
            this.f21909g = -1;
            velocityTracker = this.f21912j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f21912j = null;
            }
            velocityTracker2 = this.f21912j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f21908f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f21909g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f21910h - y10;
            this.f21910h = y10;
            O(coordinatorLayout, view, i10, K(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f21909g = motionEvent.getPointerId(i11);
                this.f21910h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f21912j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f21908f || z10;
        z10 = false;
        this.f21908f = false;
        this.f21909g = -1;
        velocityTracker = this.f21912j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21912j = null;
        }
        velocityTracker2 = this.f21912j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f21908f) {
        }
    }

    abstract boolean H(View view);

    final boolean J(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, float f10) {
        Runnable runnable = this.f21906d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f21906d = null;
        }
        if (this.f21907e == null) {
            this.f21907e = new OverScroller(view.getContext());
        }
        this.f21907e.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f21907e.computeScrollOffset()) {
            N(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f21906d = aVar;
        AbstractC1099b0.f0(view, aVar);
        return true;
    }

    abstract int K(View view);

    abstract int L(View view);

    abstract int M();

    abstract void N(CoordinatorLayout coordinatorLayout, View view);

    final int O(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        return Q(coordinatorLayout, view, M() - i10, i11, i12);
    }

    int P(CoordinatorLayout coordinatorLayout, View view, int i10) {
        return Q(coordinatorLayout, view, i10, androidx.customview.widget.a.INVALID_ID, ViewDefaults.NUMBER_OF_LINES);
    }

    abstract int Q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f21911i < 0) {
            this.f21911i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f21908f) {
            int i10 = this.f21909g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f21910h) > this.f21911i) {
                this.f21910h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f21909g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = H(view) && coordinatorLayout.w(view, x10, y11);
            this.f21908f = z10;
            if (z10) {
                this.f21910h = y11;
                this.f21909g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f21907e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f21907e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f21912j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21909g = -1;
        this.f21911i = -1;
    }
}
