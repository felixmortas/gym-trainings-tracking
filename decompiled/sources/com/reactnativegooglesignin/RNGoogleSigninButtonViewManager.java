package com.reactnativegooglesignin;

import P5.p;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNGoogleSigninButtonManagerInterface;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RNGoogleSigninButtonViewManager extends SimpleViewManager<p> implements RNGoogleSigninButtonManagerInterface {
    public static final String MODULE_NAME = "RNGoogleSigninButton";
    private static final View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.reactnativegooglesignin.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RNGoogleSigninButtonViewManager.a(view);
        }
    };
    private final ViewManagerDelegate<p> mDelegate = new d(this);

    public static /* synthetic */ void a(View view) {
        ReactContext reactContext = (ReactContext) view.getContext();
        int id = view.getId();
        UIManagerHelper.getEventDispatcherForReactTag(reactContext, id).dispatchEvent(new n(UIManagerHelper.getSurfaceId(reactContext), id));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<p> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new HashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.put("topPress", MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPress")));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(ThemedReactContext themedReactContext, p pVar) {
        pVar.setOnClickListener(mOnClickListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public p createViewInstance(ThemedReactContext themedReactContext) {
        return new p(themedReactContext);
    }

    @Override // com.facebook.react.viewmanagers.RNGoogleSigninButtonManagerInterface
    @ReactProp(name = ViewProps.COLOR)
    public void setColor(p pVar, String str) {
        if (str == null) {
            pVar.setColorScheme(2);
        } else {
            pVar.setColorScheme(!"dark".equals(str) ? 1 : 0);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNGoogleSigninButtonManagerInterface
    @ReactProp(name = "disabled")
    public void setDisabled(p pVar, boolean z10) {
        pVar.setEnabled(!z10);
    }

    @Override // com.facebook.react.viewmanagers.RNGoogleSigninButtonManagerInterface
    @ReactProp(name = RRWebVideoEvent.JsonKeys.SIZE)
    public void setSize(p pVar, int i10) {
        pVar.setSize(i10);
    }
}
