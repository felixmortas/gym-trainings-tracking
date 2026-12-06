package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSModalScreenManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSModalScreenManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSModalScreenManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSModalScreenManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "homeIndicatorHidden":
                ((RNSModalScreenManagerInterface) this.mViewManager).setHomeIndicatorHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "gestureEnabled":
                ((RNSModalScreenManagerInterface) this.mViewManager).setGestureEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "hideKeyboardOnSwipe":
                ((RNSModalScreenManagerInterface) this.mViewManager).setHideKeyboardOnSwipe(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sheetCornerRadius":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetCornerRadius(t10, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case "navigationBarHidden":
                ((RNSModalScreenManagerInterface) this.mViewManager).setNavigationBarHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarTranslucent":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "stackPresentation":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStackPresentation(t10, (String) obj);
                break;
            case "activityState":
                ((RNSModalScreenManagerInterface) this.mViewManager).setActivityState(t10, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case "statusBarColor":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "statusBarStyle":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarStyle(t10, obj != null ? (String) obj : null);
                break;
            case "fullScreenSwipeShadowEnabled":
                ((RNSModalScreenManagerInterface) this.mViewManager).setFullScreenSwipeShadowEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "stackAnimation":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStackAnimation(t10, (String) obj);
                break;
            case "navigationBarColor":
                ((RNSModalScreenManagerInterface) this.mViewManager).setNavigationBarColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "sheetInitialDetent":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetInitialDetent(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "sheetAllowedDetents":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetAllowedDetents(t10, (ReadableArray) obj);
                break;
            case "replaceAnimation":
                ((RNSModalScreenManagerInterface) this.mViewManager).setReplaceAnimation(t10, (String) obj);
                break;
            case "preventNativeDismiss":
                ((RNSModalScreenManagerInterface) this.mViewManager).setPreventNativeDismiss(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarHidden":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "fullScreenSwipeEnabled":
                ((RNSModalScreenManagerInterface) this.mViewManager).setFullScreenSwipeEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "gestureResponseDistance":
                ((RNSModalScreenManagerInterface) this.mViewManager).setGestureResponseDistance(t10, (ReadableMap) obj);
                break;
            case "screenOrientation":
                ((RNSModalScreenManagerInterface) this.mViewManager).setScreenOrientation(t10, obj != null ? (String) obj : null);
                break;
            case "sheetLargestUndimmedDetent":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetLargestUndimmedDetent(t10, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case "transitionDuration":
                ((RNSModalScreenManagerInterface) this.mViewManager).setTransitionDuration(t10, obj == null ? 500 : ((Double) obj).intValue());
                break;
            case "swipeDirection":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSwipeDirection(t10, (String) obj);
                break;
            case "customAnimationOnSwipe":
                ((RNSModalScreenManagerInterface) this.mViewManager).setCustomAnimationOnSwipe(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "navigationBarTranslucent":
                ((RNSModalScreenManagerInterface) this.mViewManager).setNavigationBarTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sheetElevation":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetElevation(t10, obj != null ? ((Double) obj).intValue() : 24);
                break;
            case "sheetGrabberVisible":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetGrabberVisible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarAnimation":
                ((RNSModalScreenManagerInterface) this.mViewManager).setStatusBarAnimation(t10, obj != null ? (String) obj : null);
                break;
            case "nativeBackButtonDismissalEnabled":
                ((RNSModalScreenManagerInterface) this.mViewManager).setNativeBackButtonDismissalEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sheetExpandsWhenScrolledToEdge":
                ((RNSModalScreenManagerInterface) this.mViewManager).setSheetExpandsWhenScrolledToEdge(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
