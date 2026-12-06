package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGPatternManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGPatternManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGPatternManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGPatternManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "vbHeight":
                ((RNSVGPatternManagerInterface) this.mViewManager).setVbHeight(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "filter":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "height":
                ((RNSVGPatternManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "matrix":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((RNSVGPatternManagerInterface) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fontWeight":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFontWeight(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((RNSVGPatternManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "patternUnits":
                ((RNSVGPatternManagerInterface) this.mViewManager).setPatternUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "patternContentUnits":
                ((RNSVGPatternManagerInterface) this.mViewManager).setPatternContentUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "fillOpacity":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "x":
                ((RNSVGPatternManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGPatternManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "fill":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "font":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFont(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "minX":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMinX(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "minY":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMinY(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "name":
                ((RNSVGPatternManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "align":
                ((RNSVGPatternManagerInterface) this.mViewManager).setAlign(t10, obj != null ? (String) obj : null);
                break;
            case "color":
                ((RNSVGPatternManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((RNSVGPatternManagerInterface) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "width":
                ((RNSVGPatternManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "markerStart":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "vbWidth":
                ((RNSVGPatternManagerInterface) this.mViewManager).setVbWidth(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "fontSize":
                ((RNSVGPatternManagerInterface) this.mViewManager).setFontSize(t10, new DynamicFromObject(obj));
                break;
            case "strokeDasharray":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "patternTransform":
                ((RNSVGPatternManagerInterface) this.mViewManager).setPatternTransform(t10, (ReadableArray) obj);
                break;
            case "clipPath":
                ((RNSVGPatternManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGPatternManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((RNSVGPatternManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((RNSVGPatternManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "meetOrSlice":
                ((RNSVGPatternManagerInterface) this.mViewManager).setMeetOrSlice(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeWidth":
                ((RNSVGPatternManagerInterface) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
