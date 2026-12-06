package com.reactnativekeyboardcontroller;

import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.OverKeyboardViewManagerDelegate;
import com.facebook.react.viewmanagers.OverKeyboardViewManagerInterface;
import kotlin.jvm.internal.q;
import p226q9.f;
import p317x9.e;

/* JADX INFO: loaded from: classes2.dex */
public final class OverKeyboardViewManager extends ViewGroupManager<e> implements OverKeyboardViewManagerInterface<e> {
    private final f manager = new f();
    private final OverKeyboardViewManagerDelegate<e, OverKeyboardViewManager> mDelegate = new OverKeyboardViewManagerDelegate<>(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<e> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OverKeyboardView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return p317x9.d.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public LayoutShadowNode createShadowNodeInstance() {
        return new p317x9.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public e createViewInstance(ThemedReactContext context) {
        q.g(context, "context");
        return this.manager.a(context);
    }

    @Override // com.facebook.react.viewmanagers.OverKeyboardViewManagerInterface
    @ReactProp(name = ViewProps.VISIBLE)
    public void setVisible(e view, boolean z10) {
        q.g(view, "view");
        this.manager.b(view, z10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(e view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        q.g(view, "view");
        q.g(props, "props");
        q.g(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
