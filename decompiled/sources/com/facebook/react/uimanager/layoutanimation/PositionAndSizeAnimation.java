package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes2.dex */
class PositionAndSizeAnimation extends Animation implements LayoutHandlingAnimation {
    private int mDeltaHeight;
    private int mDeltaWidth;
    private float mDeltaX;
    private float mDeltaY;
    private int mStartHeight;
    private int mStartWidth;
    private float mStartX;
    private float mStartY;
    private final View mView;

    public PositionAndSizeAnimation(View view, int i10, int i11, int i12, int i13) {
        this.mView = view;
        calculateAnimation(i10, i11, i12, i13);
    }

    private void calculateAnimation(int i10, int i11, int i12, int i13) {
        this.mStartX = this.mView.getX() - this.mView.getTranslationX();
        this.mStartY = this.mView.getY() - this.mView.getTranslationY();
        this.mStartWidth = this.mView.getWidth();
        int height = this.mView.getHeight();
        this.mStartHeight = height;
        this.mDeltaX = i10 - this.mStartX;
        this.mDeltaY = i11 - this.mStartY;
        this.mDeltaWidth = i12 - this.mStartWidth;
        this.mDeltaHeight = i13 - height;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        float f11 = this.mStartX + (this.mDeltaX * f10);
        float f12 = this.mStartY + (this.mDeltaY * f10);
        this.mView.layout(Math.round(f11), Math.round(f12), Math.round(f11 + this.mStartWidth + (this.mDeltaWidth * f10)), Math.round(f12 + this.mStartHeight + (this.mDeltaHeight * f10)));
    }

    @Override // com.facebook.react.uimanager.layoutanimation.LayoutHandlingAnimation
    public void onLayoutUpdate(int i10, int i11, int i12, int i13) {
        calculateAnimation(i10, i11, i12, i13);
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
