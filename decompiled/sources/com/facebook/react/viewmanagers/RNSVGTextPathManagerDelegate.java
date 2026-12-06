package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGTextPathManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGTextPathManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGTextPathManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "spacing":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setSpacing(t10, obj != null ? (String) obj : null);
                break;
            case "startOffset":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStartOffset(t10, new DynamicFromObject(obj));
                break;
            case "lengthAdjust":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setLengthAdjust(t10, obj != null ? (String) obj : null);
                break;
            case "filter":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "alignmentBaseline":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setAlignmentBaseline(t10, obj != null ? (String) obj : null);
                break;
            case "verticalAlign":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setVerticalAlign(t10, new DynamicFromObject(obj));
                break;
            case "matrix":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "method":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMethod(t10, obj != null ? (String) obj : null);
                break;
            case "propList":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "rotate":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setRotate(t10, new DynamicFromObject(obj));
                break;
            case "stroke":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fontWeight":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFontWeight(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "fillOpacity":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "x":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "dx":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setDx(t10, new DynamicFromObject(obj));
                break;
            case "dy":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setDy(t10, new DynamicFromObject(obj));
                break;
            case "fill":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "font":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFont(t10, new DynamicFromObject(obj));
                break;
            case "href":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setHref(t10, obj != null ? (String) obj : null);
                break;
            case "mask":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "side":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setSide(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "color":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "markerStart":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "baselineShift":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setBaselineShift(t10, new DynamicFromObject(obj));
                break;
            case "fontSize":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setFontSize(t10, new DynamicFromObject(obj));
                break;
            case "strokeDasharray":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "inlineSize":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setInlineSize(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "midLine":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setMidLine(t10, obj != null ? (String) obj : null);
                break;
            case "textLength":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setTextLength(t10, new DynamicFromObject(obj));
                break;
            case "display":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeWidth":
                ((RNSVGTextPathManagerInterface) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
