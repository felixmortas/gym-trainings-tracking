package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;

/* JADX INFO: loaded from: classes2.dex */
public class FBShareButtonManager extends SimpleViewManager<com.facebook.share.widget.c> {
    public static final String REACT_CLASS = "RCTFBShareButton";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactProp(name = "shareContent")
    public void setShareContent(com.facebook.share.widget.c cVar, ReadableMap readableMap) {
        S4.e eVarE = f.e(readableMap);
        if (eVarE != null) {
            cVar.setShareContent(eVarE);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.share.widget.c createViewInstance(ThemedReactContext themedReactContext) {
        return new com.facebook.share.widget.c(themedReactContext);
    }
}
