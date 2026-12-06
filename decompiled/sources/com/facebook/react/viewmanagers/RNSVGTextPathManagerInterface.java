package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: loaded from: classes2.dex */
public interface RNSVGTextPathManagerInterface<T extends View> {
    void setAlignmentBaseline(T t10, String str);

    void setBaselineShift(T t10, Dynamic dynamic);

    void setClipPath(T t10, String str);

    void setClipRule(T t10, int i10);

    void setColor(T t10, Integer num);

    void setDisplay(T t10, String str);

    void setDx(T t10, Dynamic dynamic);

    void setDy(T t10, Dynamic dynamic);

    void setFill(T t10, Dynamic dynamic);

    void setFillOpacity(T t10, float f10);

    void setFillRule(T t10, int i10);

    void setFilter(T t10, String str);

    void setFont(T t10, Dynamic dynamic);

    void setFontSize(T t10, Dynamic dynamic);

    void setFontWeight(T t10, Dynamic dynamic);

    void setHref(T t10, String str);

    void setInlineSize(T t10, Dynamic dynamic);

    void setLengthAdjust(T t10, String str);

    void setMarkerEnd(T t10, String str);

    void setMarkerMid(T t10, String str);

    void setMarkerStart(T t10, String str);

    void setMask(T t10, String str);

    void setMatrix(T t10, ReadableArray readableArray);

    void setMethod(T t10, String str);

    void setMidLine(T t10, String str);

    void setName(T t10, String str);

    void setOpacity(T t10, float f10);

    void setPointerEvents(T t10, String str);

    void setPropList(T t10, ReadableArray readableArray);

    void setResponsible(T t10, boolean z10);

    void setRotate(T t10, Dynamic dynamic);

    void setSide(T t10, String str);

    void setSpacing(T t10, String str);

    void setStartOffset(T t10, Dynamic dynamic);

    void setStroke(T t10, Dynamic dynamic);

    void setStrokeDasharray(T t10, Dynamic dynamic);

    void setStrokeDashoffset(T t10, float f10);

    void setStrokeLinecap(T t10, int i10);

    void setStrokeLinejoin(T t10, int i10);

    void setStrokeMiterlimit(T t10, float f10);

    void setStrokeOpacity(T t10, float f10);

    void setStrokeWidth(T t10, Dynamic dynamic);

    void setTextLength(T t10, Dynamic dynamic);

    void setVectorEffect(T t10, int i10);

    void setVerticalAlign(T t10, Dynamic dynamic);

    void setX(T t10, Dynamic dynamic);

    void setY(T t10, Dynamic dynamic);
}
