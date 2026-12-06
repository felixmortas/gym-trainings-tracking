package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.AndroidProgressBarManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidProgressBarManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & AndroidProgressBarManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public AndroidProgressBarManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "progress":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setProgress(t10, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case "testID":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setTestID(t10, obj == null ? "" : (String) obj);
                break;
            case "typeAttr":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setTypeAttr(t10, obj != null ? (String) obj : null);
                break;
            case "color":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "indeterminate":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setIndeterminate(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animating":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setAnimating(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "styleAttr":
                ((AndroidProgressBarManagerInterface) this.mViewManager).setStyleAttr(t10, obj != null ? (String) obj : null);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
