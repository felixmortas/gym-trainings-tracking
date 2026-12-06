package com.facebook.react.viewmanagers;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface ClippingScrollViewDecoratorViewManagerInterface<T extends View> {
    void setApplyWorkaroundForContentInsetHitTestBug(T t10, boolean z10);

    void setContentInsetBottom(T t10, double d10);

    void setContentInsetTop(T t10, double d10);
}
