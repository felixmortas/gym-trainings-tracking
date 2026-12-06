package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGFeOffsetManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGFeOffsetManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGFeOffsetManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGFeOffsetManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "height":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "x":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "dx":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setDx(t10, new DynamicFromObject(obj));
                break;
            case "dy":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setDy(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "width":
                ((RNSVGFeOffsetManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
