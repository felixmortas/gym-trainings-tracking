package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public final class NoSuchKeyException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @DoNotStrip
    public NoSuchKeyException(String msg) {
        super(msg);
        kotlin.jvm.internal.q.g(msg, "msg");
    }
}
