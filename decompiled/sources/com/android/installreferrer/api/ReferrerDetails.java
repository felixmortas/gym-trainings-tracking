package com.android.installreferrer.api;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class ReferrerDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f18763a;

    public ReferrerDetails(Bundle bundle) {
        this.f18763a = bundle;
    }

    public String a() {
        return this.f18763a.getString("install_referrer");
    }
}
