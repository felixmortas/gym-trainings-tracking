package com.onesignal.core.internal.config.impl;

import com.onesignal.common.modeling.e;
import com.onesignal.common.modeling.h;
import com.onesignal.core.internal.features.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.onesignal.core.internal.startup.b, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f23959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f23960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f23961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Function1 f23962d;

    public c(d featureManager, com.onesignal.core.internal.config.b configModelStore) {
        q.g(featureManager, "featureManager");
        q.g(configModelStore, "configModelStore");
        this.f23959a = featureManager;
        this.f23960b = configModelStore;
        this.f23961c = new Object();
    }

    public final boolean a() {
        return ((com.onesignal.core.internal.config.a) this.f23960b.a()).getUseIdentityVerification$com_onesignal_core() == com.onesignal.user.internal.jwt.b.REQUIRED;
    }

    public final boolean b() {
        return this.f23959a.b(com.onesignal.core.internal.features.b.SDK_IDENTITY_VERIFICATION) || a();
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        Function1 function1;
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "HYDRATE")) {
            synchronized (this.f23961c) {
                function1 = this.f23962d;
            }
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(model.getUseIdentityVerification$com_onesignal_core() == com.onesignal.user.internal.jwt.b.REQUIRED));
            }
        }
    }

    @Override // com.onesignal.common.modeling.e
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
    }

    public final void e(Function1 function1) {
        synchronized (this.f23961c) {
            this.f23962d = function1;
            H h10 = H.f36859a;
        }
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f23960b.B(this);
    }
}
