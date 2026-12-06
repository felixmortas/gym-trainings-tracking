package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class RectView extends RenderableView {
    private SVGLength mH;
    private SVGLength mRx;
    private SVGLength mRy;
    private SVGLength mW;
    private SVGLength mX;
    private SVGLength mY;

    public RectView(ReactContext reactContext) {
        super(reactContext);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        double dRelativeOnWidth;
        double dRelativeOnHeight;
        double d10;
        double d11;
        Path path = new Path();
        double dRelativeOnWidth2 = relativeOnWidth(this.mX);
        double dRelativeOnHeight2 = relativeOnHeight(this.mY);
        double dRelativeOnWidth3 = relativeOnWidth(this.mW);
        double dRelativeOnHeight3 = relativeOnHeight(this.mH);
        SVGLength sVGLength = this.mRx;
        if (sVGLength == null && this.mRy == null) {
            path.addRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), Path.Direction.CW);
            path.close();
        } else {
            if (sVGLength == null) {
                dRelativeOnWidth = relativeOnHeight(this.mRy);
            } else {
                if (this.mRy == null) {
                    dRelativeOnWidth = relativeOnWidth(sVGLength);
                } else {
                    dRelativeOnWidth = relativeOnWidth(sVGLength);
                    dRelativeOnHeight = relativeOnHeight(this.mRy);
                }
                d10 = dRelativeOnWidth3 / 2.0d;
                if (dRelativeOnWidth > d10) {
                    dRelativeOnWidth = d10;
                }
                d11 = dRelativeOnHeight3 / 2.0d;
                if (dRelativeOnHeight > d11) {
                    dRelativeOnHeight = d11;
                }
                path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
            }
            dRelativeOnHeight = dRelativeOnWidth;
            d10 = dRelativeOnWidth3 / 2.0d;
            if (dRelativeOnWidth > d10) {
                dRelativeOnWidth = d10;
            }
            d11 = dRelativeOnHeight3 / 2.0d;
            if (dRelativeOnHeight > d11) {
                dRelativeOnHeight = d11;
            }
            path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
        }
        ArrayList<PathElement> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new PathElement(ElementType.kCGPathElementMoveToPoint, new Point[]{new Point(dRelativeOnWidth2, dRelativeOnHeight2)}));
        ArrayList<PathElement> arrayList2 = this.elements;
        ElementType elementType = ElementType.kCGPathElementAddLineToPoint;
        double d12 = dRelativeOnWidth3 + dRelativeOnWidth2;
        arrayList2.add(new PathElement(elementType, new Point[]{new Point(d12, dRelativeOnHeight2)}));
        double d13 = dRelativeOnHeight2 + dRelativeOnHeight3;
        this.elements.add(new PathElement(elementType, new Point[]{new Point(d12, d13)}));
        this.elements.add(new PathElement(elementType, new Point[]{new Point(dRelativeOnWidth2, d13)}));
        this.elements.add(new PathElement(elementType, new Point[]{new Point(dRelativeOnWidth2, dRelativeOnHeight2)}));
        return path;
    }

    public void setHeight(Dynamic dynamic) {
        this.mH = SVGLength.from(dynamic);
        invalidate();
    }

    public void setRx(Dynamic dynamic) {
        this.mRx = SVGLength.from(dynamic);
        invalidate();
    }

    public void setRy(Dynamic dynamic) {
        this.mRy = SVGLength.from(dynamic);
        invalidate();
    }

    public void setWidth(Dynamic dynamic) {
        this.mW = SVGLength.from(dynamic);
        invalidate();
    }

    public void setX(Dynamic dynamic) {
        this.mX = SVGLength.from(dynamic);
        invalidate();
    }

    public void setY(Dynamic dynamic) {
        this.mY = SVGLength.from(dynamic);
        invalidate();
    }
}
