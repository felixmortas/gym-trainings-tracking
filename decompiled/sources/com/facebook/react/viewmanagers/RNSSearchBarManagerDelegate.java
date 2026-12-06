package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSSearchBarManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNSSearchBarManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSSearchBarManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSSearchBarManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void receiveCommand(T t10, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "cancelSearch":
                ((RNSSearchBarManagerInterface) this.mViewManager).cancelSearch(t10);
                break;
            case "clearText":
                ((RNSSearchBarManagerInterface) this.mViewManager).clearText(t10);
                break;
            case "toggleCancelButton":
                ((RNSSearchBarManagerInterface) this.mViewManager).toggleCancelButton(t10, readableArray.getBoolean(0));
                break;
            case "blur":
                ((RNSSearchBarManagerInterface) this.mViewManager).blur(t10);
                break;
            case "focus":
                ((RNSSearchBarManagerInterface) this.mViewManager).focus(t10);
                break;
            case "setText":
                ((RNSSearchBarManagerInterface) this.mViewManager).setText(t10, readableArray.getString(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "hideNavigationBar":
                ((RNSSearchBarManagerInterface) this.mViewManager).setHideNavigationBar(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "headerIconColor":
                ((RNSSearchBarManagerInterface) this.mViewManager).setHeaderIconColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "autoCapitalize":
                ((RNSSearchBarManagerInterface) this.mViewManager).setAutoCapitalize(t10, (String) obj);
                break;
            case "textColor":
                ((RNSSearchBarManagerInterface) this.mViewManager).setTextColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "barTintColor":
                ((RNSSearchBarManagerInterface) this.mViewManager).setBarTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "hintTextColor":
                ((RNSSearchBarManagerInterface) this.mViewManager).setHintTextColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "hideWhenScrolling":
                ((RNSSearchBarManagerInterface) this.mViewManager).setHideWhenScrolling(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "cancelButtonText":
                ((RNSSearchBarManagerInterface) this.mViewManager).setCancelButtonText(t10, obj != null ? (String) obj : null);
                break;
            case "disableBackButtonOverride":
                ((RNSSearchBarManagerInterface) this.mViewManager).setDisableBackButtonOverride(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "shouldShowHintSearchIcon":
                ((RNSSearchBarManagerInterface) this.mViewManager).setShouldShowHintSearchIcon(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "placeholder":
                ((RNSSearchBarManagerInterface) this.mViewManager).setPlaceholder(t10, obj != null ? (String) obj : null);
                break;
            case "tintColor":
                ((RNSSearchBarManagerInterface) this.mViewManager).setTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "obscureBackground":
                ((RNSSearchBarManagerInterface) this.mViewManager).setObscureBackground(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "inputType":
                ((RNSSearchBarManagerInterface) this.mViewManager).setInputType(t10, obj != null ? (String) obj : null);
                break;
            case "placement":
                ((RNSSearchBarManagerInterface) this.mViewManager).setPlacement(t10, (String) obj);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
