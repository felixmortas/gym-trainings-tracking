package com.onesignal.user.internal.migrations;

import U7.e;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p010a9.f;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.onesignal.core.internal.startup.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f26017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f26019c;

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26020a;

        a(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return d.this.new a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f26020a;
            if (i10 == 0) {
                s.b(obj);
                e eVar = d.this.f26017a;
                this.f26020a = 1;
                if (eVar.d(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            if (d.this.N()) {
                com.onesignal.debug.internal.logging.a.x("User with externalId:" + ((com.onesignal.user.internal.identity.a) d.this.f26018b.a()).getExternalId() + " was in a bad state, causing it to not update on OneSignal's backend! We are recovering and replaying all unsent operations now.", null, 2, null);
                d.this.e();
            }
            return H.f36859a;
        }
    }

    public d(e _operationRepo, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.core.internal.config.b _configModelStore) {
        q.g(_operationRepo, "_operationRepo");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_configModelStore, "_configModelStore");
        this.f26017a = _operationRepo;
        this.f26018b = _identityModelStore;
        this.f26019c = _configModelStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N() {
        return (((com.onesignal.user.internal.identity.a) this.f26018b.a()).getExternalId() == null || !com.onesignal.common.c.f23648a.b(((com.onesignal.user.internal.identity.a) this.f26018b.a()).getOnesignalId()) || this.f26017a.c(K.b(f.class))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        e.a.a(this.f26017a, new f(((com.onesignal.core.internal.config.a) this.f26019c.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f26018b.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f26018b.a()).getExternalId(), null), false, 2, null);
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        com.onesignal.common.threading.c.d(new a(null));
    }
}
