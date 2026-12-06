package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes.dex */
public final class SoftAssertions {
    public static final SoftAssertions INSTANCE = new SoftAssertions();

    private SoftAssertions() {
    }

    public static final void assertCondition(boolean z10, String message) {
        kotlin.jvm.internal.q.g(message, "message");
        if (z10) {
            return;
        }
        ReactSoftExceptionLogger.logSoftException("SoftAssertions", new AssertionException(message));
    }

    public static final <T> T assertNotNull(T t10) {
        if (t10 == null) {
            ReactSoftExceptionLogger.logSoftException("SoftAssertions", new AssertionException("Expected object to not be null!"));
        }
        return t10;
    }

    public static final void assertUnreachable(String message) {
        kotlin.jvm.internal.q.g(message, "message");
        ReactSoftExceptionLogger.logSoftException("SoftAssertions", new AssertionException(message));
    }
}
