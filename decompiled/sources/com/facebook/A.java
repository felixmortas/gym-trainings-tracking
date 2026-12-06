package com.facebook;

/* JADX INFO: loaded from: classes.dex */
public final class A extends C1512z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W f19199c;

    public A(W w10, String str) {
        super(str);
        this.f19199c = w10;
    }

    @Override // com.facebook.C1512z, java.lang.Throwable
    public String toString() {
        W w10 = this.f19199c;
        C cB = w10 != null ? w10.b() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb2.append(message);
            sb2.append(" ");
        }
        if (cB != null) {
            sb2.append("httpResponseCode: ");
            sb2.append(cB.C());
            sb2.append(", facebookErrorCode: ");
            sb2.append(cB.o());
            sb2.append(", facebookErrorType: ");
            sb2.append(cB.w());
            sb2.append(", message: ");
            sb2.append(cB.v());
            sb2.append("}");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "errorStringBuilder.toString()");
        return string;
    }
}
