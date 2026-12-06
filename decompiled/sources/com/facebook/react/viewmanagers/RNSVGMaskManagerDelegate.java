package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGMaskManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGMaskManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGMaskManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGMaskManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "filter":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "height":
                ((RNSVGMaskManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "matrix":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((RNSVGMaskManagerInterface) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fontWeight":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFontWeight(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((RNSVGMaskManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "maskUnits":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMaskUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "fillOpacity":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "x":
                ((RNSVGMaskManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGMaskManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "fill":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "font":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFont(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((RNSVGMaskManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "color":
                ((RNSVGMaskManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((RNSVGMaskManagerInterface) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "width":
                ((RNSVGMaskManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "markerStart":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "maskType":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMaskType(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "fontSize":
                ((RNSVGMaskManagerInterface) this.mViewManager).setFontSize(t10, new DynamicFromObject(obj));
                break;
            case "strokeDasharray":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((RNSVGMaskManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGMaskManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((RNSVGMaskManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((RNSVGMaskManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeWidth":
                ((RNSVGMaskManagerInterface) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            case "maskContentUnits":
                ((RNSVGMaskManagerInterface) this.mViewManager).setMaskContentUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
