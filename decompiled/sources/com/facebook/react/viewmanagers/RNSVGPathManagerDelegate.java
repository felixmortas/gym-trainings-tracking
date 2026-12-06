package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGPathManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGPathManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGPathManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGPathManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "filter":
                ((RNSVGPathManagerInterface) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "matrix":
                ((RNSVGPathManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((RNSVGPathManagerInterface) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGPathManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGPathManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((RNSVGPathManagerInterface) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((RNSVGPathManagerInterface) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((RNSVGPathManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "fillOpacity":
                ((RNSVGPathManagerInterface) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "d":
                ((RNSVGPathManagerInterface) this.mViewManager).setD(t10, obj != null ? (String) obj : null);
                break;
            case "fill":
                ((RNSVGPathManagerInterface) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((RNSVGPathManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((RNSVGPathManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "color":
                ((RNSVGPathManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((RNSVGPathManagerInterface) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "markerStart":
                ((RNSVGPathManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "strokeDasharray":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((RNSVGPathManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGPathManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((RNSVGPathManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((RNSVGPathManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeWidth":
                ((RNSVGPathManagerInterface) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
