package com.facebook;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class O extends C1512z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19277d = new a(null);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f19278c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(C requestError, String str) {
        super(str);
        kotlin.jvm.internal.q.g(requestError, "requestError");
        this.f19278c = requestError;
    }

    public final C c() {
        return this.f19278c;
    }

    @Override // com.facebook.C1512z, java.lang.Throwable
    public String toString() {
        String str = "{FacebookServiceException: httpResponseCode: " + this.f19278c.C() + ", facebookErrorCode: " + this.f19278c.o() + ", facebookErrorType: " + this.f19278c.w() + ", message: " + this.f19278c.v() + "}";
        kotlin.jvm.internal.q.f(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
