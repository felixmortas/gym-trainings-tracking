package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes.dex */
public final class JSApplicationIllegalArgumentException extends JSApplicationCausedNativeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSApplicationIllegalArgumentException(String detailMessage) {
        super(detailMessage);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSApplicationIllegalArgumentException(String detailMessage, Throwable t10) {
        super(detailMessage, t10);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
        kotlin.jvm.internal.q.g(t10, "t");
    }
}
