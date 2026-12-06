package com.facebook;

/* JADX INFO: renamed from: com.facebook.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1420l {
    NONE(false),
    FACEBOOK_APPLICATION_WEB(true),
    FACEBOOK_APPLICATION_NATIVE(true),
    FACEBOOK_APPLICATION_SERVICE(true),
    WEB_VIEW(true),
    CHROME_CUSTOM_TAB(true),
    TEST_USER(true),
    CLIENT_TOKEN(true),
    DEVICE_AUTH(true),
    INSTAGRAM_APPLICATION_WEB(true),
    INSTAGRAM_CUSTOM_CHROME_TAB(true),
    INSTAGRAM_WEB_VIEW(true);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20062a;

    EnumC1420l(boolean z10) {
        this.f20062a = z10;
    }

    public final boolean b() {
        return this.f20062a;
    }
}
