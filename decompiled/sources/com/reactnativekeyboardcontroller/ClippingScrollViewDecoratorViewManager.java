package com.reactnativekeyboardcontroller;

import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.ClippingScrollViewDecoratorViewManagerDelegate;
import com.facebook.react.viewmanagers.ClippingScrollViewDecoratorViewManagerInterface;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ClippingScrollViewDecoratorViewManager extends ViewGroupManager<p291v9.a> implements ClippingScrollViewDecoratorViewManagerInterface<p291v9.a> {
    private final p226q9.a manager = new p226q9.a();
    private final ClippingScrollViewDecoratorViewManagerDelegate<p291v9.a, ClippingScrollViewDecoratorViewManager> mDelegate = new ClippingScrollViewDecoratorViewManagerDelegate<>(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<p291v9.a> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ClippingScrollViewDecoratorView";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public p291v9.a createViewInstance(ThemedReactContext context) {
        q.g(context, "context");
        return this.manager.a(context);
    }

    @Override // com.facebook.react.viewmanagers.ClippingScrollViewDecoratorViewManagerInterface
    public void setApplyWorkaroundForContentInsetHitTestBug(p291v9.a aVar, boolean z10) {
        if (aVar != null) {
            aVar.setApplyWorkaroundForContentInsetHitTestBug(z10);
        }
    }

    @Override // com.facebook.react.viewmanagers.ClippingScrollViewDecoratorViewManagerInterface
    public void setContentInsetBottom(p291v9.a aVar, double d10) {
        if (aVar != null) {
            aVar.setContentInsetBottom(d10);
        }
    }

    @Override // com.facebook.react.viewmanagers.ClippingScrollViewDecoratorViewManagerInterface
    public void setContentInsetTop(p291v9.a aVar, double d10) {
        if (aVar != null) {
            aVar.setContentInsetTop(d10);
        }
    }
}
