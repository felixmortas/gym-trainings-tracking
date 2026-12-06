package com.facebook.react.uimanager.drawable;

import L.g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.DashPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.style.BackgroundImageLayer;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableReactNativeAPI
public class CSSBackgroundDrawable extends Drawable {
    private static final int ALL_BITS_SET = -1;
    private static final int ALL_BITS_UNSET = 0;
    private static final int DEFAULT_BORDER_ALPHA = 255;
    private static final int DEFAULT_BORDER_COLOR = -16777216;
    private static final int DEFAULT_BORDER_RGB = 0;
    private Path mBackgroundColorRenderPath;
    private Spacing mBorderAlpha;
    private Spacing mBorderRGB;
    private BorderStyle mBorderStyle;
    private Spacing mBorderWidth;
    private Path mCenterDrawPath;
    private final Context mContext;
    private PointF mInnerBottomLeftCorner;
    private PointF mInnerBottomRightCorner;
    private Path mInnerClipPathForBorderRadius;
    private RectF mInnerClipTempRectForBorderRadius;
    private PointF mInnerTopLeftCorner;
    private PointF mInnerTopRightCorner;
    private Path mOuterClipPathForBorderRadius;
    private RectF mOuterClipTempRectForBorderRadius;
    private Path mPathForBorder;
    private Path mPathForBorderRadiusOutline;
    private RectF mTempRectForBorderRadiusOutline;
    private RectF mTempRectForCenterDrawPath;
    private final Path mPathForSingleBorder = new Path();
    private boolean mNeedUpdatePathForBorderRadius = false;
    private final Paint mPaint = new Paint(1);
    private int mColor = 0;
    private List<BackgroundImageLayer> mBackgroundImageLayers = null;
    private int mAlpha = 255;
    private final float mGapBetweenPaths = 0.8f;
    private BorderRadiusStyle mBorderRadius = new BorderRadiusStyle();
    private ComputedBorderRadius mComputedBorderRadius = new ComputedBorderRadius();
    private int mLayoutDirectionOverride = -1;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CSSBackgroundDrawable$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$uimanager$style$BorderStyle;

        static {
            int[] iArr = new int[BorderStyle.values().length];
            $SwitchMap$com$facebook$react$uimanager$style$BorderStyle = iArr;
            try {
                iArr[BorderStyle.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$facebook$react$uimanager$style$BorderStyle[BorderStyle.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$facebook$react$uimanager$style$BorderStyle[BorderStyle.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public CSSBackgroundDrawable(Context context) {
        this.mContext = context;
    }

    private static int colorFromAlphaAndRGBComponents(float f10, float f11) {
        return ((((int) f10) << 24) & DEFAULT_BORDER_COLOR) | (((int) f11) & 16777215);
    }

    private void drawQuadrilateral(Canvas canvas, int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (i10 == 0) {
            return;
        }
        if (this.mPathForBorder == null) {
            this.mPathForBorder = new Path();
        }
        this.mPaint.setColor(i10);
        this.mPathForBorder.reset();
        this.mPathForBorder.moveTo(f10, f11);
        this.mPathForBorder.lineTo(f12, f13);
        this.mPathForBorder.lineTo(f14, f15);
        this.mPathForBorder.lineTo(f16, f17);
        this.mPathForBorder.lineTo(f10, f11);
        canvas.drawPath(this.mPathForBorder, this.mPaint);
    }

    private void drawRectangularBackgroundWithBorders(Canvas canvas) {
        int i10;
        CSSBackgroundDrawable cSSBackgroundDrawable;
        this.mPaint.setStyle(Paint.Style.FILL);
        int iMultiplyColorAlpha = multiplyColorAlpha(this.mColor, this.mAlpha);
        if (Color.alpha(iMultiplyColorAlpha) != 0) {
            this.mPaint.setColor(iMultiplyColorAlpha);
            canvas.drawRect(getBounds(), this.mPaint);
        }
        List<BackgroundImageLayer> list = this.mBackgroundImageLayers;
        if (list != null && !list.isEmpty()) {
            this.mPaint.setShader(getBackgroundImageShader());
            canvas.drawRect(getBounds(), this.mPaint);
            this.mPaint.setShader(null);
        }
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        int iRound = Math.round(directionAwareBorderInsets.left);
        int iRound2 = Math.round(directionAwareBorderInsets.top);
        int iRound3 = Math.round(directionAwareBorderInsets.right);
        int iRound4 = Math.round(directionAwareBorderInsets.bottom);
        if (iRound > 0 || iRound3 > 0 || iRound2 > 0 || iRound4 > 0) {
            Rect bounds = getBounds();
            int borderColor = getBorderColor(0);
            int borderColor2 = getBorderColor(1);
            int borderColor3 = getBorderColor(2);
            int borderColor4 = getBorderColor(3);
            int borderColor5 = getBorderColor(9);
            int borderColor6 = getBorderColor(11);
            int borderColor7 = getBorderColor(10);
            if (isBorderColorDefined(9)) {
                borderColor2 = borderColor5;
                borderColor4 = borderColor2;
            }
            if (isBorderColorDefined(10)) {
                borderColor4 = borderColor7;
            }
            if (isBorderColorDefined(11)) {
                borderColor2 = borderColor6;
            }
            boolean z10 = getLayoutDirection() == 1;
            int borderColor8 = getBorderColor(4);
            int borderColor9 = getBorderColor(5);
            if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                if (isBorderColorDefined(4)) {
                    borderColor = borderColor8;
                }
                if (isBorderColorDefined(5)) {
                    borderColor3 = borderColor9;
                }
                int i11 = z10 ? borderColor3 : borderColor;
                if (z10) {
                    borderColor3 = borderColor;
                }
                i10 = iRound;
                borderColor = i11;
            } else {
                int i12 = z10 ? borderColor9 : borderColor8;
                if (!z10) {
                    borderColor8 = borderColor9;
                }
                boolean zIsBorderColorDefined = isBorderColorDefined(4);
                i10 = iRound;
                boolean zIsBorderColorDefined2 = isBorderColorDefined(5);
                boolean z11 = z10 ? zIsBorderColorDefined2 : zIsBorderColorDefined;
                if (!z10) {
                    zIsBorderColorDefined = zIsBorderColorDefined2;
                }
                if (z11) {
                    borderColor = i12;
                }
                if (zIsBorderColorDefined) {
                    borderColor3 = borderColor8;
                }
            }
            int i13 = bounds.left;
            int i14 = bounds.top;
            int iFastBorderCompatibleColorOrZero = fastBorderCompatibleColorOrZero(i10, iRound2, iRound3, iRound4, borderColor, borderColor2, borderColor3, borderColor4);
            int i15 = borderColor2;
            int i16 = borderColor3;
            int i17 = borderColor4;
            if (iFastBorderCompatibleColorOrZero == 0) {
                this.mPaint.setAntiAlias(false);
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                if (i10 > 0) {
                    float f10 = i13;
                    float f11 = i13 + i10;
                    int i18 = i14 + iHeight;
                    drawQuadrilateral(canvas, borderColor, f10, i14, f11, i14 + iRound2, f11, i18 - iRound4, f10, i18);
                }
                if (iRound2 > 0) {
                    float f12 = i14;
                    float f13 = i14 + iRound2;
                    int i19 = i13 + iWidth;
                    drawQuadrilateral(canvas, i15, i13, f12, i13 + i10, f13, i19 - iRound3, f13, i19, f12);
                }
                if (iRound3 > 0) {
                    int i20 = i13 + iWidth;
                    float f14 = i20;
                    int i21 = i14 + iHeight;
                    float f15 = i20 - iRound3;
                    drawQuadrilateral(canvas, i16, f14, i14, f14, i21, f15, i21 - iRound4, f15, i14 + iRound2);
                }
                if (iRound4 > 0) {
                    int i22 = i14 + iHeight;
                    float f16 = i22;
                    int i23 = iWidth + i13;
                    float f17 = i22 - iRound4;
                    cSSBackgroundDrawable = this;
                    cSSBackgroundDrawable.drawQuadrilateral(canvas, i17, i13, f16, i23, f16, i23 - iRound3, f17, i13 + i10, f17);
                } else {
                    cSSBackgroundDrawable = this;
                }
                cSSBackgroundDrawable.mPaint.setAntiAlias(true);
                return;
            }
            if (Color.alpha(iFastBorderCompatibleColorOrZero) != 0) {
                int i24 = bounds.right;
                int i25 = bounds.bottom;
                this.mPaint.setColor(iFastBorderCompatibleColorOrZero);
                this.mPaint.setStyle(Paint.Style.STROKE);
                if (i10 > 0) {
                    this.mPathForSingleBorder.reset();
                    int iRound5 = Math.round(directionAwareBorderInsets.left);
                    updatePathEffect(iRound5);
                    this.mPaint.setStrokeWidth(iRound5);
                    float f18 = (iRound5 / 2) + i13;
                    this.mPathForSingleBorder.moveTo(f18, i14);
                    this.mPathForSingleBorder.lineTo(f18, i25);
                    canvas.drawPath(this.mPathForSingleBorder, this.mPaint);
                }
                if (iRound2 > 0) {
                    this.mPathForSingleBorder.reset();
                    int iRound6 = Math.round(directionAwareBorderInsets.top);
                    updatePathEffect(iRound6);
                    this.mPaint.setStrokeWidth(iRound6);
                    float f19 = (iRound6 / 2) + i14;
                    this.mPathForSingleBorder.moveTo(i13, f19);
                    this.mPathForSingleBorder.lineTo(i24, f19);
                    canvas.drawPath(this.mPathForSingleBorder, this.mPaint);
                }
                if (iRound3 > 0) {
                    this.mPathForSingleBorder.reset();
                    int iRound7 = Math.round(directionAwareBorderInsets.right);
                    updatePathEffect(iRound7);
                    this.mPaint.setStrokeWidth(iRound7);
                    float f20 = i24 - (iRound7 / 2);
                    this.mPathForSingleBorder.moveTo(f20, i14);
                    this.mPathForSingleBorder.lineTo(f20, i25);
                    canvas.drawPath(this.mPathForSingleBorder, this.mPaint);
                }
                if (iRound4 > 0) {
                    this.mPathForSingleBorder.reset();
                    int iRound8 = Math.round(directionAwareBorderInsets.bottom);
                    updatePathEffect(iRound8);
                    this.mPaint.setStrokeWidth(iRound8);
                    float f21 = i25 - (iRound8 / 2);
                    this.mPathForSingleBorder.moveTo(i13, f21);
                    this.mPathForSingleBorder.lineTo(i24, f21);
                    canvas.drawPath(this.mPathForSingleBorder, this.mPaint);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:85:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x021f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0242  */
    /* JADX WARN: Code duplicated, block: B:94:0x0265  */
    private void drawRoundedBackgroundWithBorders(Canvas canvas) {
        int i10;
        int i11;
        float f10;
        float f11;
        float f12;
        float f13;
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        PointF pointF4;
        float f14;
        float f15;
        PointF pointF5;
        PointF pointF6;
        PointF pointF7;
        updatePath();
        canvas.save();
        canvas.clipPath((Path) g.g(this.mOuterClipPathForBorderRadius), Region.Op.INTERSECT);
        int i12 = this.mColor;
        int iK = C.c.k(i12, (Color.alpha(i12) * this.mAlpha) >> 8);
        if (Color.alpha(iK) != 0) {
            this.mPaint.setColor(iK);
            this.mPaint.setStyle(Paint.Style.FILL);
            canvas.drawPath((Path) g.g(this.mBackgroundColorRenderPath), this.mPaint);
        }
        List<BackgroundImageLayer> list = this.mBackgroundImageLayers;
        if (list != null && !list.isEmpty()) {
            this.mPaint.setShader(getBackgroundImageShader());
            this.mPaint.setStyle(Paint.Style.FILL);
            canvas.drawPath((Path) g.g(this.mBackgroundColorRenderPath), this.mPaint);
            this.mPaint.setShader(null);
        }
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        int borderColor = getBorderColor(0);
        int borderColor2 = getBorderColor(1);
        int borderColor3 = getBorderColor(2);
        int borderColor4 = getBorderColor(3);
        int borderColor5 = getBorderColor(9);
        int borderColor6 = getBorderColor(11);
        int borderColor7 = getBorderColor(10);
        if (isBorderColorDefined(9)) {
            borderColor2 = borderColor5;
            borderColor4 = borderColor2;
        }
        if (!isBorderColorDefined(10)) {
            borderColor7 = borderColor4;
        }
        if (!isBorderColorDefined(11)) {
            borderColor6 = borderColor2;
        }
        if (directionAwareBorderInsets.top > 0.0f || directionAwareBorderInsets.bottom > 0.0f || directionAwareBorderInsets.left > 0.0f || directionAwareBorderInsets.right > 0.0f) {
            float fullBorderWidth = getFullBorderWidth();
            int borderColor8 = getBorderColor(8);
            if (directionAwareBorderInsets.top != fullBorderWidth || directionAwareBorderInsets.bottom != fullBorderWidth || directionAwareBorderInsets.left != fullBorderWidth || directionAwareBorderInsets.right != fullBorderWidth || borderColor != borderColor8 || borderColor6 != borderColor8 || borderColor3 != borderColor8 || borderColor7 != borderColor8) {
                this.mPaint.setStyle(Paint.Style.FILL);
                canvas.clipPath((Path) g.g(this.mInnerClipPathForBorderRadius), Region.Op.DIFFERENCE);
                boolean z10 = getLayoutDirection() == 1;
                int borderColor9 = getBorderColor(4);
                int borderColor10 = getBorderColor(5);
                if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                    if (isBorderColorDefined(4)) {
                        borderColor = borderColor9;
                    }
                    if (isBorderColorDefined(5)) {
                        borderColor3 = borderColor10;
                    }
                    int i13 = z10 ? borderColor3 : borderColor;
                    if (z10) {
                        borderColor3 = borderColor;
                    }
                    i10 = i13;
                } else {
                    int i14 = z10 ? borderColor10 : borderColor9;
                    if (!z10) {
                        borderColor9 = borderColor10;
                    }
                    boolean zIsBorderColorDefined = isBorderColorDefined(4);
                    boolean zIsBorderColorDefined2 = isBorderColorDefined(5);
                    boolean z11 = z10 ? zIsBorderColorDefined2 : zIsBorderColorDefined;
                    if (!z10) {
                        zIsBorderColorDefined = zIsBorderColorDefined2;
                    }
                    if (z11) {
                        borderColor = i14;
                    }
                    i10 = borderColor;
                    if (zIsBorderColorDefined) {
                        i11 = borderColor9;
                    }
                    RectF rectF = (RectF) g.g(this.mOuterClipTempRectForBorderRadius);
                    f10 = rectF.left;
                    f11 = rectF.right;
                    f12 = rectF.top;
                    f13 = rectF.bottom;
                    pointF = (PointF) g.g(this.mInnerTopLeftCorner);
                    pointF2 = (PointF) g.g(this.mInnerTopRightCorner);
                    pointF3 = (PointF) g.g(this.mInnerBottomLeftCorner);
                    pointF4 = (PointF) g.g(this.mInnerBottomRightCorner);
                    if (directionAwareBorderInsets.left > 0.0f) {
                        f14 = f13;
                        pointF5 = pointF;
                        pointF6 = pointF3;
                        pointF7 = pointF4;
                        drawQuadrilateral(canvas, i10, f10, f12 - 0.8f, pointF.x, pointF.y - 0.8f, pointF3.x, pointF3.y + 0.8f, f10, f13 + 0.8f);
                        f15 = f10;
                    } else {
                        f14 = f13;
                        f15 = f10;
                        pointF5 = pointF;
                        pointF6 = pointF3;
                        pointF7 = pointF4;
                    }
                    if (directionAwareBorderInsets.top > 0.0f) {
                        drawQuadrilateral(canvas, borderColor6, f15 - 0.8f, f12, pointF5.x - 0.8f, pointF5.y, pointF2.x + 0.8f, pointF2.y, f11 + 0.8f, f12);
                    }
                    if (directionAwareBorderInsets.right > 0.0f) {
                        drawQuadrilateral(canvas, i11, f11, f12 - 0.8f, pointF2.x, pointF2.y - 0.8f, pointF7.x, pointF7.y + 0.8f, f11, f14 + 0.8f);
                    }
                    if (directionAwareBorderInsets.bottom > 0.0f) {
                        drawQuadrilateral(canvas, borderColor7, f15 - 0.8f, f14, pointF6.x - 0.8f, pointF6.y, pointF7.x + 0.8f, pointF7.y, f11 + 0.8f, f14);
                    }
                }
                i11 = borderColor3;
                RectF rectF2 = (RectF) g.g(this.mOuterClipTempRectForBorderRadius);
                f10 = rectF2.left;
                f11 = rectF2.right;
                f12 = rectF2.top;
                f13 = rectF2.bottom;
                pointF = (PointF) g.g(this.mInnerTopLeftCorner);
                pointF2 = (PointF) g.g(this.mInnerTopRightCorner);
                pointF3 = (PointF) g.g(this.mInnerBottomLeftCorner);
                pointF4 = (PointF) g.g(this.mInnerBottomRightCorner);
                if (directionAwareBorderInsets.left > 0.0f) {
                    f14 = f13;
                    pointF5 = pointF;
                    pointF6 = pointF3;
                    pointF7 = pointF4;
                    drawQuadrilateral(canvas, i10, f10, f12 - 0.8f, pointF.x, pointF.y - 0.8f, pointF3.x, pointF3.y + 0.8f, f10, f13 + 0.8f);
                    f15 = f10;
                } else {
                    f14 = f13;
                    f15 = f10;
                    pointF5 = pointF;
                    pointF6 = pointF3;
                    pointF7 = pointF4;
                }
                if (directionAwareBorderInsets.top > 0.0f) {
                    drawQuadrilateral(canvas, borderColor6, f15 - 0.8f, f12, pointF5.x - 0.8f, pointF5.y, pointF2.x + 0.8f, pointF2.y, f11 + 0.8f, f12);
                }
                if (directionAwareBorderInsets.right > 0.0f) {
                    drawQuadrilateral(canvas, i11, f11, f12 - 0.8f, pointF2.x, pointF2.y - 0.8f, pointF7.x, pointF7.y + 0.8f, f11, f14 + 0.8f);
                }
                if (directionAwareBorderInsets.bottom > 0.0f) {
                    drawQuadrilateral(canvas, borderColor7, f15 - 0.8f, f14, pointF6.x - 0.8f, pointF6.y, pointF7.x + 0.8f, pointF7.y, f11 + 0.8f, f14);
                }
            } else if (fullBorderWidth > 0.0f) {
                this.mPaint.setColor(multiplyColorAlpha(borderColor8, this.mAlpha));
                this.mPaint.setStyle(Paint.Style.STROKE);
                this.mPaint.setStrokeWidth(fullBorderWidth);
                canvas.drawPath((Path) g.g(this.mCenterDrawPath), this.mPaint);
            }
        }
        canvas.restore();
    }

    private static int fastBorderCompatibleColorOrZero(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = (i13 > 0 ? i17 : -1) & (i10 > 0 ? i14 : -1) & (i11 > 0 ? i15 : -1) & (i12 > 0 ? i16 : -1);
        if (i10 <= 0) {
            i14 = 0;
        }
        if (i11 <= 0) {
            i15 = 0;
        }
        int i19 = i14 | i15;
        if (i12 <= 0) {
            i16 = 0;
        }
        int i20 = i19 | i16;
        if (i13 <= 0) {
            i17 = 0;
        }
        if (i18 == (i20 | i17)) {
            return i18;
        }
        return 0;
    }

    private Shader getBackgroundImageShader() {
        List<BackgroundImageLayer> list = this.mBackgroundImageLayers;
        Shader composeShader = null;
        if (list == null) {
            return null;
        }
        Iterator<BackgroundImageLayer> it = list.iterator();
        while (it.hasNext()) {
            Shader shader = it.next().getShader(getBounds());
            if (shader != null) {
                composeShader = composeShader == null ? shader : new ComposeShader(shader, composeShader, PorterDuff.Mode.SRC_OVER);
            }
        }
        return composeShader;
    }

    private static void getEllipseIntersectionWithLine(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, PointF pointF) {
        double d18 = (d10 + d12) / 2.0d;
        double d19 = (d11 + d13) / 2.0d;
        double d20 = d14 - d18;
        double d21 = d15 - d19;
        double dAbs = Math.abs(d12 - d10) / 2.0d;
        double dAbs2 = Math.abs(d13 - d11) / 2.0d;
        double d22 = ((d17 - d19) - d21) / ((d16 - d18) - d20);
        double d23 = d21 - (d20 * d22);
        double d24 = dAbs2 * dAbs2;
        double d25 = dAbs * dAbs;
        double d26 = d24 + (d25 * d22 * d22);
        double d27 = dAbs * 2.0d * dAbs * d23 * d22;
        double d28 = (-(d25 * ((d23 * d23) - d24))) / d26;
        double d29 = d26 * 2.0d;
        double dSqrt = ((-d27) / d29) - Math.sqrt(d28 + Math.pow(d27 / d29, 2.0d));
        double d30 = (d22 * dSqrt) + d23;
        double d31 = dSqrt + d18;
        double d32 = d30 + d19;
        if (Double.isNaN(d31) || Double.isNaN(d32)) {
            return;
        }
        pointF.x = (float) d31;
        pointF.y = (float) d32;
    }

    private static PathEffect getPathEffect(BorderStyle borderStyle, float f10) {
        int i10 = AnonymousClass1.$SwitchMap$com$facebook$react$uimanager$style$BorderStyle[borderStyle.ordinal()];
        if (i10 == 2) {
            float f11 = f10 * 3.0f;
            return new DashPathEffect(new float[]{f11, f11, f11, f11}, 0.0f);
        }
        if (i10 != 3) {
            return null;
        }
        return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
    }

    private boolean isBorderColorDefined(int i10) {
        Spacing spacing = this.mBorderRGB;
        float f10 = spacing != null ? spacing.get(i10) : Float.NaN;
        Spacing spacing2 = this.mBorderAlpha;
        return (Float.isNaN(f10) || Float.isNaN(spacing2 != null ? spacing2.get(i10) : Float.NaN)) ? false : true;
    }

    private static int multiplyColorAlpha(int i10, int i11) {
        if (i11 == 255) {
            return i10;
        }
        if (i11 == 0) {
            return i10 & 16777215;
        }
        return (i10 & 16777215) | ((((i10 >>> 24) * (i11 + (i11 >> 7))) >> 8) << 24);
    }

    private void setBorderAlpha(int i10, float f10) {
        if (this.mBorderAlpha == null) {
            this.mBorderAlpha = new Spacing(255.0f);
        }
        if (FloatUtil.floatsEqual(this.mBorderAlpha.getRaw(i10), f10)) {
            return;
        }
        this.mBorderAlpha.set(i10, f10);
        invalidateSelf();
    }

    private void setBorderRGB(int i10, float f10) {
        if (this.mBorderRGB == null) {
            this.mBorderRGB = new Spacing(0.0f);
        }
        if (FloatUtil.floatsEqual(this.mBorderRGB.getRaw(i10), f10)) {
            return;
        }
        this.mBorderRGB.set(i10, f10);
        invalidateSelf();
    }

    private void updatePath() {
        float f10;
        if (this.mNeedUpdatePathForBorderRadius) {
            this.mNeedUpdatePathForBorderRadius = false;
            if (this.mInnerClipPathForBorderRadius == null) {
                this.mInnerClipPathForBorderRadius = new Path();
            }
            if (this.mBackgroundColorRenderPath == null) {
                this.mBackgroundColorRenderPath = new Path();
            }
            if (this.mOuterClipPathForBorderRadius == null) {
                this.mOuterClipPathForBorderRadius = new Path();
            }
            if (this.mPathForBorderRadiusOutline == null) {
                this.mPathForBorderRadiusOutline = new Path();
            }
            if (this.mCenterDrawPath == null) {
                this.mCenterDrawPath = new Path();
            }
            if (this.mInnerClipTempRectForBorderRadius == null) {
                this.mInnerClipTempRectForBorderRadius = new RectF();
            }
            if (this.mOuterClipTempRectForBorderRadius == null) {
                this.mOuterClipTempRectForBorderRadius = new RectF();
            }
            if (this.mTempRectForBorderRadiusOutline == null) {
                this.mTempRectForBorderRadiusOutline = new RectF();
            }
            if (this.mTempRectForCenterDrawPath == null) {
                this.mTempRectForCenterDrawPath = new RectF();
            }
            this.mInnerClipPathForBorderRadius.reset();
            this.mBackgroundColorRenderPath.reset();
            this.mOuterClipPathForBorderRadius.reset();
            this.mPathForBorderRadiusOutline.reset();
            this.mCenterDrawPath.reset();
            this.mInnerClipTempRectForBorderRadius.set(getBounds());
            this.mOuterClipTempRectForBorderRadius.set(getBounds());
            this.mTempRectForBorderRadiusOutline.set(getBounds());
            this.mTempRectForCenterDrawPath.set(getBounds());
            RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
            int borderColor = getBorderColor(0);
            int borderColor2 = getBorderColor(1);
            int borderColor3 = getBorderColor(2);
            int borderColor4 = getBorderColor(3);
            int borderColor5 = getBorderColor(8);
            int borderColor6 = getBorderColor(9);
            int borderColor7 = getBorderColor(11);
            int borderColor8 = getBorderColor(10);
            if (isBorderColorDefined(9)) {
                borderColor2 = borderColor6;
                borderColor4 = borderColor2;
            }
            if (!isBorderColorDefined(10)) {
                borderColor8 = borderColor4;
            }
            if (!isBorderColorDefined(11)) {
                borderColor7 = borderColor2;
            }
            if (Color.alpha(borderColor) == 0 || Color.alpha(borderColor7) == 0 || Color.alpha(borderColor3) == 0 || Color.alpha(borderColor8) == 0 || Color.alpha(borderColor5) == 0) {
                f10 = 0.0f;
            } else {
                RectF rectF = this.mInnerClipTempRectForBorderRadius;
                rectF.top += directionAwareBorderInsets.top;
                rectF.bottom -= directionAwareBorderInsets.bottom;
                rectF.left += directionAwareBorderInsets.left;
                rectF.right -= directionAwareBorderInsets.right;
                f10 = 0.8f;
            }
            RectF rectF2 = this.mTempRectForCenterDrawPath;
            rectF2.top += directionAwareBorderInsets.top * 0.5f;
            rectF2.bottom -= directionAwareBorderInsets.bottom * 0.5f;
            rectF2.left += directionAwareBorderInsets.left * 0.5f;
            rectF2.right -= directionAwareBorderInsets.right * 0.5f;
            ComputedBorderRadius computedBorderRadiusResolve = this.mBorderRadius.resolve(getLayoutDirection(), this.mContext, PixelUtil.toDIPFromPixel(this.mOuterClipTempRectForBorderRadius.width()), PixelUtil.toDIPFromPixel(this.mOuterClipTempRectForBorderRadius.height()));
            this.mComputedBorderRadius = computedBorderRadiusResolve;
            CornerRadii pixelFromDIP = computedBorderRadiusResolve.getTopLeft().toPixelFromDIP();
            CornerRadii pixelFromDIP2 = this.mComputedBorderRadius.getTopRight().toPixelFromDIP();
            CornerRadii pixelFromDIP3 = this.mComputedBorderRadius.getBottomLeft().toPixelFromDIP();
            CornerRadii pixelFromDIP4 = this.mComputedBorderRadius.getBottomRight().toPixelFromDIP();
            float innerBorderRadius = getInnerBorderRadius(pixelFromDIP.getHorizontal(), directionAwareBorderInsets.left);
            float innerBorderRadius2 = getInnerBorderRadius(pixelFromDIP.getVertical(), directionAwareBorderInsets.top);
            float innerBorderRadius3 = getInnerBorderRadius(pixelFromDIP2.getHorizontal(), directionAwareBorderInsets.right);
            float innerBorderRadius4 = getInnerBorderRadius(pixelFromDIP2.getVertical(), directionAwareBorderInsets.top);
            float innerBorderRadius5 = getInnerBorderRadius(pixelFromDIP4.getHorizontal(), directionAwareBorderInsets.right);
            float innerBorderRadius6 = getInnerBorderRadius(pixelFromDIP4.getVertical(), directionAwareBorderInsets.bottom);
            float innerBorderRadius7 = getInnerBorderRadius(pixelFromDIP3.getHorizontal(), directionAwareBorderInsets.left);
            float innerBorderRadius8 = getInnerBorderRadius(pixelFromDIP3.getVertical(), directionAwareBorderInsets.bottom);
            Path path = this.mInnerClipPathForBorderRadius;
            float f11 = f10;
            RectF rectF3 = this.mInnerClipTempRectForBorderRadius;
            float[] fArr = {innerBorderRadius, innerBorderRadius2, innerBorderRadius3, innerBorderRadius4, innerBorderRadius5, innerBorderRadius6, innerBorderRadius7, innerBorderRadius8};
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF3, fArr, direction);
            Path path2 = this.mBackgroundColorRenderPath;
            RectF rectF4 = this.mInnerClipTempRectForBorderRadius;
            path2.addRoundRect(rectF4.left - f11, rectF4.top - f11, rectF4.right + f11, rectF4.bottom + f11, new float[]{innerBorderRadius, innerBorderRadius2, innerBorderRadius3, innerBorderRadius4, innerBorderRadius5, innerBorderRadius6, innerBorderRadius7, innerBorderRadius8}, direction);
            this.mOuterClipPathForBorderRadius.addRoundRect(this.mOuterClipTempRectForBorderRadius, new float[]{pixelFromDIP.getHorizontal(), pixelFromDIP.getVertical(), pixelFromDIP2.getHorizontal(), pixelFromDIP2.getVertical(), pixelFromDIP4.getHorizontal(), pixelFromDIP4.getVertical(), pixelFromDIP3.getHorizontal(), pixelFromDIP3.getVertical()}, direction);
            Spacing spacing = this.mBorderWidth;
            float f12 = spacing != null ? spacing.get(8) / 2.0f : 0.0f;
            this.mPathForBorderRadiusOutline.addRoundRect(this.mTempRectForBorderRadiusOutline, new float[]{pixelFromDIP.getHorizontal() + f12, pixelFromDIP.getVertical() + f12, pixelFromDIP2.getHorizontal() + f12, pixelFromDIP2.getVertical() + f12, pixelFromDIP4.getHorizontal() + f12, pixelFromDIP4.getVertical() + f12, pixelFromDIP3.getHorizontal() + f12, pixelFromDIP3.getVertical() + f12}, direction);
            this.mCenterDrawPath.addRoundRect(this.mTempRectForCenterDrawPath, new float[]{pixelFromDIP.getHorizontal() - (directionAwareBorderInsets.left * 0.5f), pixelFromDIP.getVertical() - (directionAwareBorderInsets.top * 0.5f), pixelFromDIP2.getHorizontal() - (directionAwareBorderInsets.right * 0.5f), pixelFromDIP2.getVertical() - (directionAwareBorderInsets.top * 0.5f), pixelFromDIP4.getHorizontal() - (directionAwareBorderInsets.right * 0.5f), pixelFromDIP4.getVertical() - (directionAwareBorderInsets.bottom * 0.5f), pixelFromDIP3.getHorizontal() - (directionAwareBorderInsets.left * 0.5f), pixelFromDIP3.getVertical() - (directionAwareBorderInsets.bottom * 0.5f)}, direction);
            if (this.mInnerTopLeftCorner == null) {
                this.mInnerTopLeftCorner = new PointF();
            }
            PointF pointF = this.mInnerTopLeftCorner;
            RectF rectF5 = this.mInnerClipTempRectForBorderRadius;
            float f13 = rectF5.left;
            pointF.x = f13;
            float f14 = rectF5.top;
            pointF.y = f14;
            RectF rectF6 = this.mOuterClipTempRectForBorderRadius;
            getEllipseIntersectionWithLine(f13, f14, (innerBorderRadius * 2.0f) + f13, (innerBorderRadius2 * 2.0f) + f14, rectF6.left, rectF6.top, f13, f14, pointF);
            if (this.mInnerBottomLeftCorner == null) {
                this.mInnerBottomLeftCorner = new PointF();
            }
            PointF pointF2 = this.mInnerBottomLeftCorner;
            RectF rectF7 = this.mInnerClipTempRectForBorderRadius;
            float f15 = rectF7.left;
            pointF2.x = f15;
            float f16 = rectF7.bottom;
            pointF2.y = f16;
            RectF rectF8 = this.mOuterClipTempRectForBorderRadius;
            getEllipseIntersectionWithLine(f15, f16 - (innerBorderRadius8 * 2.0f), (innerBorderRadius7 * 2.0f) + f15, f16, rectF8.left, rectF8.bottom, f15, f16, pointF2);
            if (this.mInnerTopRightCorner == null) {
                this.mInnerTopRightCorner = new PointF();
            }
            PointF pointF3 = this.mInnerTopRightCorner;
            RectF rectF9 = this.mInnerClipTempRectForBorderRadius;
            float f17 = rectF9.right;
            pointF3.x = f17;
            float f18 = rectF9.top;
            pointF3.y = f18;
            RectF rectF10 = this.mOuterClipTempRectForBorderRadius;
            getEllipseIntersectionWithLine(f17 - (innerBorderRadius3 * 2.0f), f18, f17, (innerBorderRadius4 * 2.0f) + f18, rectF10.right, rectF10.top, f17, f18, pointF3);
            if (this.mInnerBottomRightCorner == null) {
                this.mInnerBottomRightCorner = new PointF();
            }
            PointF pointF4 = this.mInnerBottomRightCorner;
            RectF rectF11 = this.mInnerClipTempRectForBorderRadius;
            float f19 = rectF11.right;
            pointF4.x = f19;
            float f20 = rectF11.bottom;
            pointF4.y = f20;
            RectF rectF12 = this.mOuterClipTempRectForBorderRadius;
            getEllipseIntersectionWithLine(f19 - (innerBorderRadius5 * 2.0f), f20 - (innerBorderRadius6 * 2.0f), f19, f20, rectF12.right, rectF12.bottom, f19, f20, pointF4);
        }
    }

    private void updatePathEffect() {
        BorderStyle borderStyle = this.mBorderStyle;
        this.mPaint.setPathEffect(borderStyle != null ? getPathEffect(borderStyle, getFullBorderWidth()) : null);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        updatePathEffect();
        if (hasRoundedBorders()) {
            drawRoundedBackgroundWithBorders(canvas);
        } else {
            drawRectangularBackgroundWithBorders(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    public Path getBorderBoxPath() {
        if (!hasRoundedBorders()) {
            return null;
        }
        updatePath();
        return new Path((Path) g.g(this.mOuterClipPathForBorderRadius));
    }

    public RectF getBorderBoxRect() {
        return new RectF(getBounds());
    }

    public int getBorderColor(int i10) {
        Spacing spacing = this.mBorderRGB;
        float f10 = spacing != null ? spacing.get(i10) : 0.0f;
        Spacing spacing2 = this.mBorderAlpha;
        return colorFromAlphaAndRGBComponents(spacing2 != null ? spacing2.get(i10) : 255.0f, f10);
    }

    public BorderRadiusStyle getBorderRadius() {
        return this.mBorderRadius;
    }

    public BorderStyle getBorderStyle() {
        return this.mBorderStyle;
    }

    public Float getBorderWidth(int i10) {
        Spacing spacing = this.mBorderWidth;
        if (spacing == null) {
            return null;
        }
        float raw = spacing.getRaw(i10);
        if (Float.isNaN(raw)) {
            return null;
        }
        return Float.valueOf(raw);
    }

    public float getBorderWidthOrDefaultTo(float f10, int i10) {
        Float borderWidth = getBorderWidth(i10);
        return borderWidth == null ? f10 : borderWidth.floatValue();
    }

    @VisibleForTesting
    public int getColor() {
        return this.mColor;
    }

    public RectF getDirectionAwareBorderInsets() {
        float borderWidthOrDefaultTo = getBorderWidthOrDefaultTo(0.0f, 8);
        float borderWidthOrDefaultTo2 = getBorderWidthOrDefaultTo(borderWidthOrDefaultTo, 1);
        float borderWidthOrDefaultTo3 = getBorderWidthOrDefaultTo(borderWidthOrDefaultTo, 3);
        float borderWidthOrDefaultTo4 = getBorderWidthOrDefaultTo(borderWidthOrDefaultTo, 0);
        float borderWidthOrDefaultTo5 = getBorderWidthOrDefaultTo(borderWidthOrDefaultTo, 2);
        if (this.mBorderWidth != null) {
            boolean z10 = getLayoutDirection() == 1;
            float raw = this.mBorderWidth.getRaw(4);
            float raw2 = this.mBorderWidth.getRaw(5);
            if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                if (!Float.isNaN(raw)) {
                    borderWidthOrDefaultTo4 = raw;
                }
                if (!Float.isNaN(raw2)) {
                    borderWidthOrDefaultTo5 = raw2;
                }
                float f10 = z10 ? borderWidthOrDefaultTo5 : borderWidthOrDefaultTo4;
                if (z10) {
                    borderWidthOrDefaultTo5 = borderWidthOrDefaultTo4;
                }
                borderWidthOrDefaultTo4 = f10;
            } else {
                float f11 = z10 ? raw2 : raw;
                if (!z10) {
                    raw = raw2;
                }
                if (!Float.isNaN(f11)) {
                    borderWidthOrDefaultTo4 = f11;
                }
                if (!Float.isNaN(raw)) {
                    borderWidthOrDefaultTo5 = raw;
                }
            }
        }
        return new RectF(borderWidthOrDefaultTo4, borderWidthOrDefaultTo2, borderWidthOrDefaultTo5, borderWidthOrDefaultTo3);
    }

    public float getFullBorderWidth() {
        Spacing spacing = this.mBorderWidth;
        if (spacing == null || Float.isNaN(spacing.getRaw(8))) {
            return 0.0f;
        }
        return this.mBorderWidth.getRaw(8);
    }

    public float getInnerBorderRadius(float f10, float f11) {
        return Math.max(f10 - f11, 0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"WrongConstant"})
    public int getLayoutDirection() {
        int i10 = this.mLayoutDirectionOverride;
        return i10 == -1 ? super.getLayoutDirection() : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int iAlpha = (Color.alpha(this.mColor) * this.mAlpha) >> 8;
        if (iAlpha != 0) {
            return iAlpha != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (!hasRoundedBorders()) {
            outline.setRect(getBounds());
        } else {
            updatePath();
            outline.setConvexPath((Path) g.g(this.mPathForBorderRadiusOutline));
        }
    }

    public Path getPaddingBoxPath() {
        if (!hasRoundedBorders()) {
            return null;
        }
        updatePath();
        return new Path((Path) g.g(this.mInnerClipPathForBorderRadius));
    }

    public RectF getPaddingBoxRect() {
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        return directionAwareBorderInsets == null ? new RectF(0.0f, 0.0f, getBounds().width(), getBounds().height()) : new RectF(directionAwareBorderInsets.left, directionAwareBorderInsets.top, getBounds().width() - directionAwareBorderInsets.right, getBounds().height() - directionAwareBorderInsets.bottom);
    }

    public boolean hasRoundedBorders() {
        return this.mBorderRadius.hasRoundedBorders();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mNeedUpdatePathForBorderRadius = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.mAlpha) {
            this.mAlpha = i10;
            invalidateSelf();
        }
    }

    public void setBackgroundImage(List<BackgroundImageLayer> list) {
        this.mBackgroundImageLayers = list;
        invalidateSelf();
    }

    public void setBorderColor(int i10, Integer num) {
        float fIntValue = num == null ? Float.NaN : num.intValue() & 16777215;
        float fIntValue2 = num != null ? num.intValue() >>> 24 : Float.NaN;
        setBorderRGB(i10, fIntValue);
        setBorderAlpha(i10, fIntValue2);
        this.mNeedUpdatePathForBorderRadius = true;
    }

    public void setBorderRadius(BorderRadiusProp borderRadiusProp, LengthPercentage lengthPercentage) {
        if (Objects.equals(lengthPercentage, this.mBorderRadius.get(borderRadiusProp))) {
            return;
        }
        this.mBorderRadius.set(borderRadiusProp, lengthPercentage);
        this.mNeedUpdatePathForBorderRadius = true;
        invalidateSelf();
    }

    public void setBorderStyle(String str) {
        setBorderStyle(str == null ? null : BorderStyle.valueOf(str.toUpperCase(Locale.US)));
    }

    public void setBorderWidth(int i10, float f10) {
        if (this.mBorderWidth == null) {
            this.mBorderWidth = new Spacing();
        }
        if (FloatUtil.floatsEqual(this.mBorderWidth.getRaw(i10), f10)) {
            return;
        }
        this.mBorderWidth.set(i10, f10);
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) {
            this.mNeedUpdatePathForBorderRadius = true;
        }
        invalidateSelf();
    }

    public void setColor(int i10) {
        this.mColor = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Deprecated
    public void setLayoutDirectionOverride(int i10) {
        if (this.mLayoutDirectionOverride != i10) {
            this.mLayoutDirectionOverride = i10;
        }
    }

    @Deprecated(forRemoval = true, since = "0.75.0")
    public void setRadius(float f10) {
        Float fValueOf = Float.isNaN(f10) ? null : Float.valueOf(f10);
        if (fValueOf == null) {
            setBorderRadius(BorderRadiusProp.BORDER_RADIUS, null);
        } else {
            setBorderRadius(BorderRadiusProp.BORDER_RADIUS, new LengthPercentage(fValueOf.floatValue(), LengthPercentageType.POINT));
        }
    }

    private void updatePathEffect(int i10) {
        BorderStyle borderStyle = this.mBorderStyle;
        this.mPaint.setPathEffect(borderStyle != null ? getPathEffect(borderStyle, i10) : null);
    }

    public void setBorderStyle(BorderStyle borderStyle) {
        if (this.mBorderStyle != borderStyle) {
            this.mBorderStyle = borderStyle;
            this.mNeedUpdatePathForBorderRadius = true;
            invalidateSelf();
        }
    }

    public void setBorderRadius(BorderRadiusStyle borderRadiusStyle) {
        this.mBorderRadius = borderRadiusStyle;
    }

    @Deprecated(forRemoval = true, since = "0.75.0")
    public void setRadius(float f10, int i10) {
        Float fValueOf = Float.isNaN(f10) ? null : Float.valueOf(f10);
        if (fValueOf == null) {
            this.mBorderRadius.set(BorderRadiusProp.values()[i10], null);
            invalidateSelf();
        } else {
            setBorderRadius(BorderRadiusProp.values()[i10], new LengthPercentage(fValueOf.floatValue(), LengthPercentageType.POINT));
        }
    }
}
