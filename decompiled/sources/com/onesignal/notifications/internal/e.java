package com.onesignal.notifications.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements com.onesignal.notifications.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25245b;

    public e(String str, String str2) {
        this.f25244a = str;
        this.f25245b = str2;
    }

    @Override // com.onesignal.notifications.f
    public String a() {
        return this.f25244a;
    }

    @Override // com.onesignal.notifications.f
    public String getUrl() {
        return this.f25245b;
    }
}
