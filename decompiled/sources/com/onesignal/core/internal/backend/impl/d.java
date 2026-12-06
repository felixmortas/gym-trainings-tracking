package com.onesignal.core.internal.backend.impl;

import Rb.j;
import Rb.m;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f23874a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f23875b = new j("^\\d{6}(-[^/\\s]+)?$");

    private d() {
    }

    private final boolean b(int i10) {
        if (65 <= i10 && i10 < 91) {
            return true;
        }
        if (97 > i10 || i10 >= 123) {
            return (48 <= i10 && i10 < 58) || i10 == 45 || i10 == 46 || i10 == 95 || i10 == 126;
        }
        return true;
    }

    public final String a(String appId, String platform, String sdkVersion) {
        q.g(appId, "appId");
        q.g(platform, "platform");
        q.g(sdkVersion, "sdkVersion");
        return "apps/" + appId + "/sdk/features/" + d(platform) + '/' + d(sdkVersion);
    }

    public final boolean c(String label) {
        q.g(label, "label");
        return f23875b.d(label);
    }

    public final String d(String segment) {
        q.g(segment, "segment");
        byte[] bArrU = m.u(segment);
        StringBuilder sb2 = new StringBuilder(bArrU.length * 3);
        for (byte b10 : bArrU) {
            int i10 = b10 & 255;
            if (f23874a.b(i10)) {
                sb2.append((char) i10);
            } else {
                sb2.append('%');
                sb2.append("0123456789ABCDEF".charAt(i10 >> 4));
                sb2.append("0123456789ABCDEF".charAt(b10 & 15));
            }
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }
}
