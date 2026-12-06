package com.facebook.react.devsupport.interfaces;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public interface BundleLoadCallback {
    default void onError(Exception cause) {
        q.g(cause, "cause");
    }

    void onSuccess();
}
