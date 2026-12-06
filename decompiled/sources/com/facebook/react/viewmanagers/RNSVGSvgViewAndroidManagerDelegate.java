package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGSvgViewAndroidManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGSvgViewAndroidManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGSvgViewAndroidManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "bbHeight":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBbHeight(t10, new DynamicFromObject(obj));
                break;
            case "borderRightColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderRightColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "backfaceVisibility":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBackfaceVisibility(t10, obj != null ? (String) obj : null);
                break;
            case "vbHeight":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setVbHeight(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "borderTopColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderTopColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderBottomColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBottomColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderTopLeftRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderTopLeftRadius(t10, new DynamicFromObject(obj));
                break;
            case "accessible":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setAccessible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "borderTopStartRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderTopStartRadius(t10, new DynamicFromObject(obj));
                break;
            case "borderBottomStartRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBottomStartRadius(t10, new DynamicFromObject(obj));
                break;
            case "hasTVPreferredFocus":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setHasTVPreferredFocus(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "nextFocusDown":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNextFocusDown(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "nextFocusLeft":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNextFocusLeft(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "borderTopEndRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderTopEndRadius(t10, new DynamicFromObject(obj));
                break;
            case "bbWidth":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBbWidth(t10, new DynamicFromObject(obj));
                break;
            case "pointerEvents":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "removeClippedSubviews":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setRemoveClippedSubviews(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "borderLeftColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderLeftColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderStartEndRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderStartEndRadius(t10, new DynamicFromObject(obj));
                break;
            case "borderBottomEndRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBottomEndRadius(t10, new DynamicFromObject(obj));
                break;
            case "nativeForegroundAndroid":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNativeForegroundAndroid(t10, (ReadableMap) obj);
                break;
            case "borderStartStartRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderStartStartRadius(t10, new DynamicFromObject(obj));
                break;
            case "minX":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setMinX(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "minY":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setMinY(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "align":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setAlign(t10, obj != null ? (String) obj : null);
                break;
            case "color":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vbWidth":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setVbWidth(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "borderBlockStartColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBlockStartColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderTopRightRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderTopRightRadius(t10, new DynamicFromObject(obj));
                break;
            case "nextFocusForward":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNextFocusForward(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "borderBottomLeftRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBottomLeftRadius(t10, new DynamicFromObject(obj));
                break;
            case "borderBottomRightRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBottomRightRadius(t10, new DynamicFromObject(obj));
                break;
            case "nextFocusUp":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNextFocusUp(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "borderBlockColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBlockColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderStyle":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderStyle(t10, obj != null ? (String) obj : null);
                break;
            case "borderBlockEndColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderBlockEndColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderEndStartRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderEndStartRadius(t10, new DynamicFromObject(obj));
                break;
            case "hitSlop":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setHitSlop(t10, new DynamicFromObject(obj));
                break;
            case "borderEndColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderEndColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderRadius(t10, new DynamicFromObject(obj));
                break;
            case "focusable":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setFocusable(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "needsOffscreenAlphaCompositing":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNeedsOffscreenAlphaCompositing(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "borderEndEndRadius":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderEndEndRadius(t10, new DynamicFromObject(obj));
                break;
            case "nativeBackgroundAndroid":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNativeBackgroundAndroid(t10, (ReadableMap) obj);
                break;
            case "meetOrSlice":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setMeetOrSlice(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "nextFocusRight":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setNextFocusRight(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "borderStartColor":
                ((RNSVGSvgViewAndroidManagerInterface) this.mViewManager).setBorderStartColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
