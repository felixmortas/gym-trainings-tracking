package com.swmansion.rnscreens;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.LayoutShadowNode;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends LayoutShadowNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReactContext f26831a;

    public N(ReactContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        this.f26831a = context;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setLocalData(Object obj) {
        super.setLocalData(obj);
    }
}
