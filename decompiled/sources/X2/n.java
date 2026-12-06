package X2;

import io.sentry.protocol.App;

/* JADX INFO: loaded from: classes.dex */
public enum n {
    EVENT("event"),
    ACTION_SOURCE("action_source"),
    APP(App.TYPE),
    MOBILE_APP_INSTALL("MobileAppInstall"),
    INSTALL_EVENT_TIME("install_timestamp");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9476a;

    n(String str) {
        this.f9476a = str;
    }

    public final String b() {
        return this.f9476a;
    }
}
