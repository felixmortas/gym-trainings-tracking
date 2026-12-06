package com.onesignal.user.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final a a(String str, com.onesignal.core.internal.config.a configModel, W7.a preferencesService) {
        q.g(configModel, "configModel");
        q.g(preferencesService, "preferencesService");
        boolean z10 = true;
        if (str != null) {
            if (configModel.l0("appId") && q.b(configModel.getAppId(), str)) {
                z10 = false;
            }
            return new a(str, z10, false);
        }
        if (configModel.l0("appId")) {
            return new a(configModel.getAppId(), false, false);
        }
        String strA = W7.a.C0184a.a(preferencesService, "OneSignal", "GT_APP_ID", null, 4, null);
        return strA != null ? new a(strA, true, false) : new a(null, false, true);
    }
}
