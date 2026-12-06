package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class SymbolView extends GroupView {
    private String mAlign;
    private int mMeetOrSlice;
    private float mMinX;
    private float mMinY;
    private float mVbHeight;
    private float mVbWidth;

    public SymbolView(ReactContext reactContext) {
        super(reactContext);
    }

    @Override // com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f10) {
        saveDefinition();
    }

    void drawSymbol(Canvas canvas, Paint paint, float f10, float f11, float f12) {
        if (this.mAlign != null) {
            float f13 = this.mMinX;
            float f14 = this.mScale;
            float f15 = this.mMinY;
            canvas.concat(ViewBox.getTransform(new RectF(f13 * f14, f15 * f14, (f13 + this.mVbWidth) * f14, (f15 + this.mVbHeight) * f14), new RectF(0.0f, 0.0f, f11, f12), this.mAlign, this.mMeetOrSlice));
            super.draw(canvas, paint, f10);
        }
    }

    public void setAlign(String str) {
        this.mAlign = str;
        invalidate();
    }

    public void setMeetOrSlice(int i10) {
        this.mMeetOrSlice = i10;
        invalidate();
    }

    public void setMinX(float f10) {
        this.mMinX = f10;
        invalidate();
    }

    public void setMinY(float f10) {
        this.mMinY = f10;
        invalidate();
    }

    public void setVbHeight(float f10) {
        this.mVbHeight = f10;
        invalidate();
    }

    public void setVbWidth(float f10) {
        this.mVbWidth = f10;
        invalidate();
    }
}
