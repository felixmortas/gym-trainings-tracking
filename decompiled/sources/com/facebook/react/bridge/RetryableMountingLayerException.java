package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes.dex */
public final class RetryableMountingLayerException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryableMountingLayerException(String msg) {
        super(msg);
        kotlin.jvm.internal.q.g(msg, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryableMountingLayerException(Throwable e10) {
        super(e10);
        kotlin.jvm.internal.q.g(e10, "e");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryableMountingLayerException(String msg, Throwable th) {
        super(msg, th);
        kotlin.jvm.internal.q.g(msg, "msg");
    }
}
