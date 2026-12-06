package com.facebook.react.bridge;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class ReactIgnorableMountingException extends RuntimeException {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isIgnorable(Throwable e10) {
            kotlin.jvm.internal.q.g(e10, "e");
            while (e10 != null) {
                if (e10 instanceof ReactIgnorableMountingException) {
                    return true;
                }
                e10 = e10.getCause();
            }
            return false;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactIgnorableMountingException(String m10) {
        super(m10);
        kotlin.jvm.internal.q.g(m10, "m");
    }

    public static final boolean isIgnorable(Throwable th) {
        return Companion.isIgnorable(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactIgnorableMountingException(Throwable e10) {
        super(e10);
        kotlin.jvm.internal.q.g(e10, "e");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactIgnorableMountingException(String m10, Throwable e10) {
        super(m10, e10);
        kotlin.jvm.internal.q.g(m10, "m");
        kotlin.jvm.internal.q.g(e10, "e");
    }
}
