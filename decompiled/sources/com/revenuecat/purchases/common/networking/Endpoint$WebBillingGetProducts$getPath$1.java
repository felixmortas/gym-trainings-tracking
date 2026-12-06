package com.revenuecat.purchases.common.networking;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class Endpoint$WebBillingGetProducts$getPath$1 extends r implements Function1 {
    public static final Endpoint$WebBillingGetProducts$getPath$1 INSTANCE = new Endpoint$WebBillingGetProducts$getPath$1();

    Endpoint$WebBillingGetProducts$getPath$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(String it) {
        q.g(it, "it");
        String strEncode = Uri.encode(it);
        q.f(strEncode, "encode(it)");
        return strEncode;
    }
}
