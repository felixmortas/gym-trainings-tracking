package com.onesignal.core.internal.application.impl;

import L7.f;
import android.app.Application;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityLifecycleInitializer implements M1.a {
    @Override // M1.a
    public List a() {
        return AbstractC2399p.k();
    }

    @Override // M1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f b(Context context) {
        q.g(context, "context");
        com.onesignal.common.threading.b.f23724a.f();
        c cVarA = c.f23807m.a();
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            cVarA.q(application);
        }
        return cVarA;
    }
}
