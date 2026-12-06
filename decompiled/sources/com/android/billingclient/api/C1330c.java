package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1330c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18605a;

    C1330c(String str) {
        this.f18605a = new JSONObject(str).optString("countryCode");
    }

    public String a() {
        return this.f18605a;
    }
}
