package com.revenuecat.purchases.common;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class LogWrapperKt$log$fullMessageBuilder$1 extends r implements Function0 {
    final /* synthetic */ LogIntent $intent;
    final /* synthetic */ Function0 $messageBuilder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogWrapperKt$log$fullMessageBuilder$1(LogIntent logIntent, Function0 function0) {
        super(0);
        this.$intent = logIntent;
        this.$messageBuilder = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null) + ' ' + ((String) this.$messageBuilder.invoke());
    }
}
