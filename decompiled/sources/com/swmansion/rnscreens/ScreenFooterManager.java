package com.swmansion.rnscreens;

import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenFooterManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenFooterManagerInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = ScreenFooterManager.REACT_CLASS)
public final class ScreenFooterManager extends ViewGroupManager<C1975w> implements RNSScreenFooterManagerInterface<C1975w> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreenFooter";
    private final ViewManagerDelegate<C1975w> delegate = new RNSScreenFooterManagerDelegate(this);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<C1975w> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C1975w createViewInstance(ThemedReactContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        return new C1975w(context);
    }
}
