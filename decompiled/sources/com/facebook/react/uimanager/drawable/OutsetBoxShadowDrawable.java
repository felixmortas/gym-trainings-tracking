package com.facebook.react.uimanager.drawable;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.FilterHelper;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class OutsetBoxShadowDrawable extends Drawable {
    private final float blurRadius;
    private BorderRadiusStyle borderRadius;
    private final Context context;
    private final float offsetX;
    private final float offsetY;
    private final int shadowColor;
    private final Paint shadowPaint;
    private final float spread;

    public /* synthetic */ OutsetBoxShadowDrawable(Context context, int i10, float f10, float f11, float f12, float f13, BorderRadiusStyle borderRadiusStyle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i10, f10, f11, f12, f13, (i11 & 64) != 0 ? null : borderRadiusStyle);
    }

    private final void drawShadowRect(Canvas canvas, RectF rectF) {
        canvas.clipOutRect(getBounds());
        canvas.drawRect(rectF, this.shadowPaint);
    }

    private final void drawShadowRoundRect(Canvas canvas, RectF rectF, float f10, ComputedBorderRadius computedBorderRadius) {
        RectF rectF2 = new RectF(getBounds());
        rectF2.inset(0.4f, 0.4f);
        Path path = new Path();
        float[] fArr = {computedBorderRadius.getTopLeft().getHorizontal(), computedBorderRadius.getTopLeft().getVertical(), computedBorderRadius.getTopRight().getHorizontal(), computedBorderRadius.getTopRight().getVertical(), computedBorderRadius.getBottomRight().getHorizontal(), computedBorderRadius.getBottomRight().getVertical(), computedBorderRadius.getBottomLeft().getHorizontal(), computedBorderRadius.getBottomLeft().getVertical()};
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, fArr, direction);
        canvas.clipOutPath(path);
        Path path2 = new Path();
        path2.addRoundRect(rectF, new float[]{BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getTopLeft().getHorizontal(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getTopLeft().getVertical(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getTopRight().getHorizontal(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getTopRight().getVertical(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getBottomRight().getHorizontal(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getBottomRight().getVertical(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getBottomLeft().getHorizontal(), f10), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadius.getBottomLeft().getVertical(), f10)}, direction);
        canvas.drawPath(path2, this.shadowPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ComputedBorderRadius computedBorderRadiusResolve;
        q.g(canvas, "canvas");
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        float fPxToDp = pixelUtil.pxToDp(getBounds().width());
        float fPxToDp2 = pixelUtil.pxToDp(getBounds().height());
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        ComputedBorderRadius computedBorderRadius = (borderRadiusStyle == null || (computedBorderRadiusResolve = borderRadiusStyle.resolve(getLayoutDirection(), this.context, fPxToDp, fPxToDp2)) == null) ? null : new ComputedBorderRadius(new CornerRadii(pixelUtil.dpToPx(computedBorderRadiusResolve.getTopLeft().getHorizontal()), pixelUtil.dpToPx(computedBorderRadiusResolve.getTopLeft().getVertical())), new CornerRadii(pixelUtil.dpToPx(computedBorderRadiusResolve.getTopRight().getHorizontal()), pixelUtil.dpToPx(computedBorderRadiusResolve.getTopRight().getVertical())), new CornerRadii(pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomLeft().getHorizontal()), pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomLeft().getVertical())), new CornerRadii(pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomRight().getHorizontal()), pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomRight().getVertical())));
        float fDpToPx = pixelUtil.dpToPx(this.spread);
        RectF rectF = new RectF(getBounds());
        float f10 = -fDpToPx;
        rectF.inset(f10, f10);
        rectF.offset(pixelUtil.dpToPx(this.offsetX), pixelUtil.dpToPx(this.offsetY));
        int iSave = canvas.save();
        if (computedBorderRadius == null || !computedBorderRadius.hasRoundedBorders()) {
            drawShadowRect(canvas, rectF);
        } else {
            drawShadowRoundRect(canvas, rectF, fDpToPx, computedBorderRadius);
        }
        canvas.restoreToCount(iSave);
    }

    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.shadowPaint.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.shadowPaint.setAlpha(Lb.a.d((i10 / 255.0f) * (Color.alpha(this.shadowColor) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    public final void setBorderRadius(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.shadowPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public OutsetBoxShadowDrawable(Context context, int i10, float f10, float f11, float f12, float f13, BorderRadiusStyle borderRadiusStyle) {
        q.g(context, "context");
        this.context = context;
        this.shadowColor = i10;
        this.offsetX = f10;
        this.offsetY = f11;
        this.blurRadius = f12;
        this.spread = f13;
        this.borderRadius = borderRadiusStyle;
        Paint paint = new Paint();
        paint.setColor(i10);
        if (f12 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(FilterHelper.INSTANCE.sigmaToRadius$ReactAndroid_release(f12 * 0.5f), BlurMaskFilter.Blur.NORMAL));
        }
        this.shadowPaint = paint;
    }
}
