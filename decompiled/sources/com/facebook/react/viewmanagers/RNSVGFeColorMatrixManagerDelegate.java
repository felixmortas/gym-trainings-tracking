package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSVGFeColorMatrixManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSVGFeColorMatrixManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGFeColorMatrixManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGFeColorMatrixManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "height":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "values":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setValues(t10, (ReadableArray) obj);
                break;
            case "x":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "type":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setType(t10, (String) obj);
                break;
            case "width":
                ((RNSVGFeColorMatrixManagerInterface) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
