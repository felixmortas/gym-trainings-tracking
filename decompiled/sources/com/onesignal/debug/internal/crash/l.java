package com.onesignal.debug.internal.crash;

import com.facebook.react.modules.appstate.AppStateModule;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.otel.g f24209a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.onesignal.otel.g gVar) {
            super(0);
            this.f24209a = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!q.b(this.f24209a.w(), AppStateModule.APP_STATE_BACKGROUND));
        }
    }

    public static final com.onesignal.otel.crash.a a(com.onesignal.otel.g platformProvider, com.onesignal.otel.c logger, long j10, long j11, long j12) {
        q.g(platformProvider, "platformProvider");
        q.g(logger, "logger");
        return new k(com.onesignal.otel.l.f25742a.b(platformProvider), logger, j10, j11, j12, new a(platformProvider), null, 64, null);
    }
}
