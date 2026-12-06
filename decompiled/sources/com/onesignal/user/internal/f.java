package com.onesignal.user.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final boolean a(l userSwitcher, com.onesignal.user.internal.subscriptions.e subscriptionModelStore, com.onesignal.core.internal.config.a configModel, boolean z10) {
        com.onesignal.user.internal.subscriptions.d dVar;
        q.g(userSwitcher, "userSwitcher");
        q.g(subscriptionModelStore, "subscriptionModelStore");
        q.g(configModel, "configModel");
        if (!z10) {
            return false;
        }
        String pushSubscriptionId = configModel.getPushSubscriptionId();
        if (pushSubscriptionId != null && (dVar = (com.onesignal.user.internal.subscriptions.d) subscriptionModelStore.i(pushSubscriptionId)) != null) {
            dVar.b1(true);
        }
        l.b(userSwitcher, true, null, 2, null);
        return true;
    }
}
