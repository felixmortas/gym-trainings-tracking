package com.facebook.react.viewmanagers;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface ActivityIndicatorViewManagerInterface<T extends View> {
    void setAnimating(T t10, boolean z10);

    void setColor(T t10, Integer num);

    void setHidesWhenStopped(T t10, boolean z10);

    void setSize(T t10, String str);
}
