package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1332e;
import com.revenuecat.purchases.common.LogIntent;
import com.revenuecat.purchases.strings.BillingStrings;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingWrapper$onPurchasesUpdated$$inlined$log$1 extends r implements Function0 {
    final /* synthetic */ C1332e $billingResult$inlined;
    final /* synthetic */ LogIntent $intent;
    final /* synthetic */ List $notNullPurchasesList$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingWrapper$onPurchasesUpdated$$inlined$log$1(LogIntent logIntent, C1332e c1332e, List list) {
        super(0);
        this.$intent = logIntent;
        this.$billingResult$inlined = c1332e;
        this.$notNullPurchasesList$inlined = list;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0073  */
    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null));
        sb2.append(' ');
        StringBuilder sb3 = new StringBuilder();
        String str2 = String.format(BillingStrings.BILLING_WRAPPER_PURCHASES_ERROR, Arrays.copyOf(new Object[]{BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(this.$billingResult$inlined)}, 1));
        q.f(str2, "format(...)");
        sb3.append(str2);
        List list = this.$notNullPurchasesList$inlined;
        if (list.isEmpty()) {
            list = null;
        }
        List list2 = list;
        if (list2 != null) {
            str = " Purchases:" + AbstractC2399p.k0(list2, ", ", null, null, 0, null, BillingWrapper$onPurchasesUpdated$2$2$1.INSTANCE, 30, null);
            if (str == null) {
                str = " No purchases received";
            }
        } else {
            str = " No purchases received";
        }
        sb3.append(str);
        sb2.append(sb3.toString());
        return sb2.toString();
    }
}
