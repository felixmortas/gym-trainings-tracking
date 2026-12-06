package com.facebook.react.uimanager;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactInvalidPropertyException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactInvalidPropertyException(String property, String value, String expectedValues) {
        super("Invalid React property `" + property + "` with value `" + value + "`, expected " + expectedValues);
        kotlin.jvm.internal.q.g(property, "property");
        kotlin.jvm.internal.q.g(value, "value");
        kotlin.jvm.internal.q.g(expectedValues, "expectedValues");
    }
}
