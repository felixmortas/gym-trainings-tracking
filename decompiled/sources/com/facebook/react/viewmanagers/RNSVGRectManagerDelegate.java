package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGRectManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGRectManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGRectManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGRectManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "filter":
                ((RNSVGRectManagerInterface) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "height":
                ((RNSVGRectManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "matrix":
                ((RNSVGRectManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((RNSVGRectManagerInterface) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGRectManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGRectManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((RNSVGRectManagerInterface) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((RNSVGRectManagerInterface) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((RNSVGRectManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "fillOpacity":
                ((RNSVGRectManagerInterface) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "x":
                ((RNSVGRectManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGRectManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "rx":
                ((RNSVGRectManagerInterface) this.mViewManager).setRx(t10, new DynamicFromObject(obj));
                break;
            case "ry":
                ((RNSVGRectManagerInterface) this.mViewManager).setRy(t10, new DynamicFromObject(obj));
                break;
            case "fill":
                ((RNSVGRectManagerInterface) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((RNSVGRectManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((RNSVGRectManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "color":
                ((RNSVGRectManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((RNSVGRectManagerInterface) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "width":
                ((RNSVGRectManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "markerStart":
                ((RNSVGRectManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "strokeDasharray":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((RNSVGRectManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGRectManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((RNSVGRectManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((RNSVGRectManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeWidth":
                ((RNSVGRectManagerInterface) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
