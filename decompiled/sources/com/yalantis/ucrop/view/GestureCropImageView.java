package com.yalantis.ucrop.view;

import Q9.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes2.dex */
public class GestureCropImageView extends com.yalantis.ucrop.view.a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ScaleGestureDetector f27208B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private h f27209C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private GestureDetector f27210D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f27211E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f27212F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f27213G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f27214H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f27215I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f27216Q;

    private class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.B(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            GestureCropImageView.this.m(-f10, -f11);
            return true;
        }
    }

    private class c extends h.b {
        private c() {
        }

        @Override // Q9.h.a
        public boolean a(h hVar) {
            GestureCropImageView.this.k(hVar.c(), GestureCropImageView.this.f27211E, GestureCropImageView.this.f27212F);
            return true;
        }
    }

    private class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.l(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f27211E, GestureCropImageView.this.f27212F);
            return true;
        }
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void I() {
        this.f27210D = new GestureDetector(getContext(), new b(), null, true);
        this.f27208B = new ScaleGestureDetector(getContext(), new d());
        this.f27209C = new h(new c());
    }

    public int getDoubleTapScaleSteps() {
        return this.f27216Q;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f27216Q));
    }

    @Override // com.yalantis.ucrop.view.b
    protected void i() {
        super.i();
        I();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & SetSpanOperation.SPAN_MAX_PRIORITY) == 0) {
            t();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f27211E = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f27212F = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        if (this.f27215I) {
            this.f27210D.onTouchEvent(motionEvent);
        }
        if (this.f27214H) {
            this.f27208B.onTouchEvent(motionEvent);
        }
        if (this.f27213G) {
            this.f27209C.d(motionEvent);
        }
        if ((motionEvent.getAction() & SetSpanOperation.SPAN_MAX_PRIORITY) == 1) {
            z();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i10) {
        this.f27216Q = i10;
    }

    public void setGestureEnabled(boolean z10) {
        this.f27215I = z10;
    }

    public void setRotateEnabled(boolean z10) {
        this.f27213G = z10;
    }

    public void setScaleEnabled(boolean z10) {
        this.f27214H = z10;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27213G = true;
        this.f27214H = true;
        this.f27215I = true;
        this.f27216Q = 5;
    }
}
