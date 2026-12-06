package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGRadialGradientManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGRadialGradientManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGRadialGradientManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGRadialGradientManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "gradientUnits":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setGradientUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case "matrix":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "pointerEvents":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "cx":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setCx(t10, new DynamicFromObject(obj));
                break;
            case "cy":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setCy(t10, new DynamicFromObject(obj));
                break;
            case "fx":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setFx(t10, new DynamicFromObject(obj));
                break;
            case "fy":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setFy(t10, new DynamicFromObject(obj));
                break;
            case "rx":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setRx(t10, new DynamicFromObject(obj));
                break;
            case "ry":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setRy(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "gradient":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setGradient(t10, (ReadableArray) obj);
                break;
            case "markerStart":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "clipPath":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "gradientTransform":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setGradientTransform(t10, (ReadableArray) obj);
                break;
            case "responsible":
                ((RNSVGRadialGradientManagerInterface) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
