package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: loaded from: classes2.dex */
public interface ViewManagerDelegate<T extends View> {
    void receiveCommand(T t10, String str, ReadableArray readableArray);

    void setProperty(T t10, String str, Object obj);
}
