package com.swmansion.rnscreens;

import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenContentWrapperManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenContentWrapperManagerInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = ScreenContentWrapperManager.REACT_CLASS)
public final class ScreenContentWrapperManager extends ViewGroupManager<C1973u> implements RNSScreenContentWrapperManagerInterface<C1973u> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreenContentWrapper";
    private final ViewManagerDelegate<C1973u> delegate = new RNSScreenContentWrapperManagerDelegate(this);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<C1973u> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C1973u createViewInstance(ThemedReactContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        return new C1973u(reactContext);
    }
}
