package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1332e;
import com.revenuecat.purchases.common.LogIntent;
import com.revenuecat.purchases.strings.BillingStrings;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1 extends r implements Function0 {
    final /* synthetic */ C1332e $billingResult$inlined;
    final /* synthetic */ LogIntent $intent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1(LogIntent logIntent, C1332e c1332e) {
        super(0);
        this.$intent = logIntent;
        this.$billingResult$inlined = c1332e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null));
        sb2.append(' ');
        C1332e billingResult = this.$billingResult$inlined;
        q.f(billingResult, "billingResult");
        String str = String.format(BillingStrings.BILLING_INTENT_FAILED, Arrays.copyOf(new Object[]{BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(this.$billingResult$inlined)}, 1));
        q.f(str, "format(...)");
        sb2.append(str);
        return sb2.toString();
    }
}
