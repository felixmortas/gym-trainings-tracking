package com.android.installreferrer.api;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class InstallReferrerClient {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f18762a;

        private b(Context context) {
            this.f18762a = context;
        }

        public InstallReferrerClient a() {
            Context context = this.f18762a;
            if (context != null) {
                return new com.android.installreferrer.api.a(context);
            }
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
    }

    public static b c(Context context) {
        return new b(context);
    }

    public abstract void a();

    public abstract ReferrerDetails b();

    public abstract void d(InstallReferrerStateListener installReferrerStateListener);
}
