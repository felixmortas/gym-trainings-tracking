package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.LottieAnimationViewManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class LottieAnimationViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & LottieAnimationViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public LottieAnimationViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void receiveCommand(T t10, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "resume":
                ((LottieAnimationViewManagerInterface) this.mViewManager).resume(t10);
                break;
            case "play":
                ((LottieAnimationViewManagerInterface) this.mViewManager).play(t10, readableArray.getInt(0), readableArray.getInt(1));
                break;
            case "pause":
                ((LottieAnimationViewManagerInterface) this.mViewManager).pause(t10);
                break;
            case "reset":
                ((LottieAnimationViewManagerInterface) this.mViewManager).reset(t10);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "imageAssetsFolder":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setImageAssetsFolder(t10, obj != null ? (String) obj : null);
                break;
            case "sourceURL":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setSourceURL(t10, obj != null ? (String) obj : null);
                break;
            case "textFiltersIOS":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setTextFiltersIOS(t10, (ReadableArray) obj);
                break;
            case "sourceJson":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setSourceJson(t10, obj != null ? (String) obj : null);
                break;
            case "sourceName":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setSourceName(t10, obj != null ? (String) obj : null);
                break;
            case "cacheComposition":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setCacheComposition(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "progress":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setProgress(t10, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            case "textFiltersAndroid":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setTextFiltersAndroid(t10, (ReadableArray) obj);
                break;
            case "sourceDotLottieURI":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setSourceDotLottieURI(t10, obj != null ? (String) obj : null);
                break;
            case "loop":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setLoop(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "dummy":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setDummy(t10, (ReadableMap) obj);
                break;
            case "speed":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setSpeed(t10, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case "hardwareAccelerationAndroid":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setHardwareAccelerationAndroid(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "enableSafeModeAndroid":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setEnableSafeModeAndroid(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "renderMode":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setRenderMode(t10, obj != null ? (String) obj : null);
                break;
            case "colorFilters":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setColorFilters(t10, (ReadableArray) obj);
                break;
            case "autoPlay":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setAutoPlay(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "resizeMode":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setResizeMode(t10, obj != null ? (String) obj : null);
                break;
            case "enableMergePathsAndroidForKitKatAndAbove":
                ((LottieAnimationViewManagerInterface) this.mViewManager).setEnableMergePathsAndroidForKitKatAndAbove(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
