package com.learnium.RNDeviceInfo;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    HANDSET("Handset"),
    TABLET("Tablet"),
    TV("Tv"),
    UNKNOWN("unknown");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23611a;

    a(String str) {
        this.f23611a = str;
    }

    public String b() {
        return this.f23611a;
    }
}
