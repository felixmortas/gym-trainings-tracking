package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public final class ObjectAlreadyConsumedException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @DoNotStrip
    public ObjectAlreadyConsumedException(String detailMessage) {
        super(detailMessage);
        kotlin.jvm.internal.q.g(detailMessage, "detailMessage");
    }
}
