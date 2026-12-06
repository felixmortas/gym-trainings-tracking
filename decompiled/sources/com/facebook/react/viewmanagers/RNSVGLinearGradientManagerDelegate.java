package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGLinearGradientManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGLinearGradientManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGLinearGradientManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGLinearGradientManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "gradientUnits":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setGradientUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case "matrix":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "pointerEvents":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "x1":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setX1(t10, new DynamicFromObject(obj));
                break;
            case "x2":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setX2(t10, new DynamicFromObject(obj));
                break;
            case "y1":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setY1(t10, new DynamicFromObject(obj));
                break;
            case "y2":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setY2(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "gradient":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setGradient(t10, (ReadableArray) obj);
                break;
            case "markerStart":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "clipPath":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "gradientTransform":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setGradientTransform(t10, (ReadableArray) obj);
                break;
            case "responsible":
                ((RNSVGLinearGradientManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
