package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.ClippingScrollViewDecoratorViewManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class ClippingScrollViewDecoratorViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & ClippingScrollViewDecoratorViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public ClippingScrollViewDecoratorViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "contentInsetTop":
                ((ClippingScrollViewDecoratorViewManagerInterface) this.mViewManager).setContentInsetTop(t10, obj != null ? ((Double) obj).doubleValue() : Double.NaN);
                break;
            case "applyWorkaroundForContentInsetHitTestBug":
                ((ClippingScrollViewDecoratorViewManagerInterface) this.mViewManager).setApplyWorkaroundForContentInsetHitTestBug(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "contentInsetBottom":
                ((ClippingScrollViewDecoratorViewManagerInterface) this.mViewManager).setContentInsetBottom(t10, obj != null ? ((Double) obj).doubleValue() : Double.NaN);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
