package com.revenuecat.purchases.amazon.handler;

import com.revenuecat.purchases.amazon.AmazonStrings;
import com.revenuecat.purchases.common.LogIntent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class UserDataHandler$getUserData$lambda$4$$inlined$log$1 extends r implements Function0 {
    final /* synthetic */ LogIntent $intent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataHandler$getUserData$lambda$4$$inlined$log$1(LogIntent logIntent) {
        super(0);
        this.$intent = logIntent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null) + ' ' + AmazonStrings.USER_DATA_REQUEST_FROM_CACHE;
    }
}
