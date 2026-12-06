package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes.dex */
public final class NativeArgumentsParseException extends JSApplicationCausedNativeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeArgumentsParseException(String detailMessage) {
        super(detailMessage);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeArgumentsParseException(String detailMessage, Throwable th) {
        super(detailMessage, th);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
    }
}
