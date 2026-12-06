package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.FastImageViewManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class FastImageViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & FastImageViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public FastImageViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "transition":
                ((FastImageViewManagerInterface) this.mViewManager).setTransition(t10, (String) obj);
                break;
            case "blurRadius":
                ((FastImageViewManagerInterface) this.mViewManager).setBlurRadius(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "source":
                ((FastImageViewManagerInterface) this.mViewManager).setSource(t10, (ReadableMap) obj);
                break;
            case "defaultSource":
                ((FastImageViewManagerInterface) this.mViewManager).setDefaultSource(t10, obj == null ? null : (String) obj);
                break;
            case "tintColor":
                ((FastImageViewManagerInterface) this.mViewManager).setTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "resizeMode":
                ((FastImageViewManagerInterface) this.mViewManager).setResizeMode(t10, (String) obj);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
