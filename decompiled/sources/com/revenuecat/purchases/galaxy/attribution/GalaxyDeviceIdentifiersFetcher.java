package com.revenuecat.purchases.galaxy.attribution;

import android.app.Application;
import com.revenuecat.purchases.common.subscriberattributes.DeviceIdentifiersFetcher;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class GalaxyDeviceIdentifiersFetcher implements DeviceIdentifiersFetcher {
    @Override // com.revenuecat.purchases.common.subscriberattributes.DeviceIdentifiersFetcher
    public void getDeviceIdentifiers(Application applicationContext, Function1 completion) {
        q.g(applicationContext, "applicationContext");
        q.g(completion, "completion");
        completion.invoke(L.h());
    }
}
