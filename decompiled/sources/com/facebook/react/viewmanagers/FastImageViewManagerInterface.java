package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes2.dex */
public interface FastImageViewManagerInterface<T extends View> {
    void setBlurRadius(T t10, int i10);

    void setDefaultSource(T t10, String str);

    void setResizeMode(T t10, String str);

    void setSource(T t10, ReadableMap readableMap);

    void setTintColor(T t10, Integer num);

    void setTransition(T t10, String str);
}
