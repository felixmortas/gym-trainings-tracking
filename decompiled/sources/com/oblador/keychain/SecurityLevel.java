package com.oblador.keychain;

import Cb.a;
import java.util.Arrays;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public enum SecurityLevel {
    ANY,
    SECURE_SOFTWARE,
    SECURE_HARDWARE;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String jsName() {
        N n10 = N.f30998a;
        String str = String.format("SECURITY_LEVEL_%s", Arrays.copyOf(new Object[]{name()}, 1));
        q.f(str, "format(...)");
        return str;
    }

    public final boolean satisfiesSafetyThreshold(SecurityLevel threshold) {
        q.g(threshold, "threshold");
        return compareTo(threshold) >= 0;
    }
}
