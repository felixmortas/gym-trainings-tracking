package com.revenuecat.purchases.storage;

import java.security.MessageDigest;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class DefaultFileCache$md$2 extends r implements Function0 {
    public static final DefaultFileCache$md$2 INSTANCE = new DefaultFileCache$md$2();

    DefaultFileCache$md$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final MessageDigest invoke() {
        return MessageDigest.getInstance("MD5");
    }
}
