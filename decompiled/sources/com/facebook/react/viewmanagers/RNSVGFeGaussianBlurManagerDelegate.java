package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGFeGaussianBlurManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGFeGaussianBlurManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGFeGaussianBlurManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGFeGaussianBlurManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "height":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "x":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "width":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "edgeMode":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setEdgeMode(t10, (String) obj);
                break;
            case "stdDeviationX":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setStdDeviationX(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "stdDeviationY":
                ((RNSVGFeGaussianBlurManagerInterface) this.mViewManager).setStdDeviationY(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
