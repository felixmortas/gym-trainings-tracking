package com.onesignal.user.internal.customEvents.impl;

import U7.e;
import java.util.Map;
import kotlin.jvm.internal.q;
import p010a9.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Z8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f25943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X7.a f25945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f25946d;

    public b(com.onesignal.user.internal.identity.b identityModelStore, com.onesignal.core.internal.config.b configModelStore, X7.a time, e opRepo) {
        q.g(identityModelStore, "identityModelStore");
        q.g(configModelStore, "configModelStore");
        q.g(time, "time");
        q.g(opRepo, "opRepo");
        this.f25943a = identityModelStore;
        this.f25944b = configModelStore;
        this.f25945c = time;
        this.f25946d = opRepo;
    }

    @Override // Z8.b
    public void a(String name, Map map) {
        q.g(name, "name");
        e.a.a(this.f25946d, new l(((com.onesignal.core.internal.config.a) this.f25944b.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f25943a.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f25943a.a()).getExternalId(), this.f25945c.getCurrentTimeMillis(), name, map != null ? com.onesignal.common.e.f23667a.e(map).toString() : null), false, 2, null);
    }
}
