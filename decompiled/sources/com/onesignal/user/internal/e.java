package com.onesignal.user.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f25968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f25969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U7.e f25970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.a f25971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.e f25972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f25973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f25974g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f25976b;

        public a(String appId, String newOnesignalId) {
            q.g(appId, "appId");
            q.g(newOnesignalId, "newOnesignalId");
            this.f25975a = appId;
            this.f25976b = newOnesignalId;
        }

        public final String a() {
            return this.f25975a;
        }

        public final String b() {
            return this.f25976b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return q.b(this.f25975a, aVar.f25975a) && q.b(this.f25976b, aVar.f25976b);
        }

        public int hashCode() {
            return (this.f25975a.hashCode() * 31) + this.f25976b.hashCode();
        }

        public String toString() {
            return "LogoutEnqueueContext(appId=" + this.f25975a + ", newOnesignalId=" + this.f25976b + ')';
        }
    }

    public e(com.onesignal.user.internal.identity.b identityModelStore, l userSwitcher, U7.e operationRepo, com.onesignal.core.internal.config.a configModel, com.onesignal.user.internal.subscriptions.e subscriptionModelStore, com.onesignal.core.internal.config.impl.c identityVerificationService, Object lock) {
        q.g(identityModelStore, "identityModelStore");
        q.g(userSwitcher, "userSwitcher");
        q.g(operationRepo, "operationRepo");
        q.g(configModel, "configModel");
        q.g(subscriptionModelStore, "subscriptionModelStore");
        q.g(identityVerificationService, "identityVerificationService");
        q.g(lock, "lock");
        this.f25968a = identityModelStore;
        this.f25969b = userSwitcher;
        this.f25970c = operationRepo;
        this.f25971d = configModel;
        this.f25972e = subscriptionModelStore;
        this.f25973f = identityVerificationService;
        this.f25974g = lock;
    }

    public final void a(a context) {
        q.g(context, "context");
        U7.e.a.a(this.f25970c, new p010a9.f(context.a(), context.b(), null, null, 8, null), false, 2, null);
    }

    public final a b() {
        synchronized (this.f25974g) {
            if (((com.onesignal.user.internal.identity.a) this.f25968a.a()).getExternalId() == null) {
                return null;
            }
            if (this.f25973f.b() && f.a(this.f25969b, this.f25972e, this.f25971d, this.f25973f.a())) {
                return null;
            }
            l.b(this.f25969b, false, null, 3, null);
            return new a(this.f25971d.getAppId(), ((com.onesignal.user.internal.identity.a) this.f25968a.a()).getOnesignalId());
        }
    }
}
