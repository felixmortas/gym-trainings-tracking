package com.yalantis.ucrop.view;

import M9.e;
import M9.h;
import N9.c;
import N9.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class UCropView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GestureCropImageView f27248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OverlayView f27249b;

    class a implements c {
        a() {
        }

        @Override // N9.c
        public void a(float f10) {
            UCropView.this.f27249b.setTargetAspectRatio(f10);
        }
    }

    class b implements d {
        b() {
        }

        @Override // N9.d
        public void a(RectF rectF) {
            UCropView.this.f27248a.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c() {
        this.f27248a.setCropBoundsChangeListener(new a());
        this.f27249b.setOverlayViewChangeListener(new b());
    }

    public GestureCropImageView getCropImageView() {
        return this.f27248a;
    }

    public OverlayView getOverlayView() {
        return this.f27249b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(e.f4844d, (ViewGroup) this, true);
        this.f27248a = (GestureCropImageView) findViewById(M9.d.f4816b);
        OverlayView overlayView = (OverlayView) findViewById(M9.d.f4839y);
        this.f27249b = overlayView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f4854e);
        overlayView.g(typedArrayObtainStyledAttributes);
        this.f27248a.y(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        c();
    }
}
