package com.onesignal.core;

import L7.f;
import U7.e;
import com.onesignal.core.internal.application.impl.c;
import com.onesignal.core.internal.http.impl.d;
import com.onesignal.debug.internal.crash.h;
import com.onesignal.inAppMessages.internal.l;
import com.onesignal.notifications.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p023b8.j;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule implements J7.a {

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23777a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke(K7.a it) {
            q.g(it, "it");
            c cVarB = c.f23807m.b();
            return cVarB == null ? new c() : cVarB;
        }
    }

    @Override // J7.a
    public void a(K7.b builder) {
        q.g(builder, "builder");
        builder.b(com.onesignal.core.internal.preferences.impl.a.class).b(W7.a.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.core.internal.http.impl.c.class).b(d.class);
        builder.b(com.onesignal.core.internal.http.impl.a.class).b(R7.b.class);
        builder.c(a.f23777a).b(f.class);
        builder.b(com.onesignal.core.internal.device.impl.a.class).b(Q7.a.class);
        builder.b(Y7.a.class).b(X7.a.class);
        builder.b(P7.b.class).b(O7.c.class);
        builder.b(com.onesignal.core.internal.device.impl.b.class).b(Q7.b.class);
        builder.b(com.onesignal.core.internal.config.b.class).b(com.onesignal.core.internal.config.b.class);
        builder.b(com.onesignal.core.internal.features.c.class).b(com.onesignal.core.internal.features.d.class);
        builder.b(com.onesignal.core.internal.backend.impl.c.class).b(M7.c.class);
        builder.b(com.onesignal.core.internal.backend.impl.a.class).b(M7.b.class);
        builder.b(com.onesignal.core.internal.config.impl.a.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.core.internal.config.impl.b.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.user.internal.jwt.c.class).b(com.onesignal.user.internal.jwt.c.class);
        builder.b(com.onesignal.core.internal.config.impl.c.class).b(com.onesignal.core.internal.config.impl.c.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.core.internal.operations.impl.a.class).b(com.onesignal.core.internal.operations.impl.a.class);
        builder.b(com.onesignal.core.internal.operations.impl.b.class).b(e.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.core.internal.permissions.impl.a.class).b(com.onesignal.core.internal.permissions.impl.a.class).b(com.onesignal.core.internal.permissions.f.class);
        builder.b(T7.a.class).b(S7.a.class);
        builder.b(com.onesignal.core.internal.background.impl.a.class).b(N7.a.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.core.internal.purchases.impl.b.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(h.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.notifications.internal.b.class).b(k.class);
        builder.b(l.class).b(j.class);
        builder.b(com.onesignal.location.internal.b.class).b(com.onesignal.location.a.class);
    }
}
