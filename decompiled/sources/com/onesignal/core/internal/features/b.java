package com.onesignal.core.internal.features;

import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public enum b {
    SDK_IDENTITY_VERIFICATION("sdk_identity_verification", a.IMMEDIATE);

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    private final a activationMode;
    private final String key;

    b(String str, a aVar) {
        this.key = str;
        this.activationMode = aVar;
    }

    public static EnumEntries c() {
        return $ENTRIES;
    }

    public final a b() {
        return this.activationMode;
    }

    public final String e() {
        return this.key;
    }

    public final boolean f(Set enabledKeys) {
        q.g(enabledKeys, "enabledKeys");
        return enabledKeys.contains(this.key);
    }
}
