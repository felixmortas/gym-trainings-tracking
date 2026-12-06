package com.reactnativegooglesignin;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26301b;

    public a(Exception e10, String str) {
        String strA;
        q.g(e10, "e");
        String localizedMessage = e10.getLocalizedMessage();
        localizedMessage = localizedMessage == null ? e10.getMessage() : localizedMessage;
        if (!(e10 instanceof Q5.b)) {
            if (!(e10 instanceof Q5.l)) {
                this.f26300a = str;
                this.f26301b = localizedMessage;
                return;
            }
            this.f26300a = str;
            this.f26301b = localizedMessage + " Make sure you have the latest version of Google Play Services installed.";
            return;
        }
        Q5.b bVar = (Q5.b) e10;
        int iB = bVar.b();
        if (localizedMessage == null || localizedMessage.length() <= 10 || localizedMessage == null) {
            strA = K5.c.a(iB);
            q.f(strA, "getStatusCodeString(...)");
        } else {
            strA = new Rb.j(iB + ": ").g(localizedMessage, "");
        }
        this.f26300a = String.valueOf((iB == 12501 || bVar.a().w()) ? 12501 : iB);
        this.f26301b = strA;
    }

    public final String a() {
        return this.f26300a;
    }

    public final String b() {
        return this.f26301b;
    }
}
