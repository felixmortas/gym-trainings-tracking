package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes.dex */
public class JSApplicationCausedNativeException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSApplicationCausedNativeException(String detailMessage) {
        super(detailMessage);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSApplicationCausedNativeException(String detailMessage, Throwable th) {
        super(detailMessage, th);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
    }
}
