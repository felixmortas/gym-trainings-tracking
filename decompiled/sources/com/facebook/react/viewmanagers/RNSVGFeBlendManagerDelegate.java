package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGFeBlendManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGFeBlendManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGFeBlendManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGFeBlendManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "height":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "x":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "in2":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setIn2(t10, obj != null ? (String) obj : null);
                break;
            case "mode":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setMode(t10, (String) obj);
                break;
            case "width":
                ((RNSVGFeBlendManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
