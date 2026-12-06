package com.onesignal.core.internal.http.impl;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f24016a;

    public c(com.onesignal.core.internal.config.b _configModelStore) {
        q.g(_configModelStore, "_configModelStore");
        this.f24016a = _configModelStore;
    }

    @Override // com.onesignal.core.internal.http.impl.d
    public HttpURLConnection a(String url) throws IOException {
        q.g(url, "url");
        URLConnection uRLConnectionOpenConnection = new URL(((com.onesignal.core.internal.config.a) this.f24016a.a()).getApiUrl() + url).openConnection();
        q.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }
}
