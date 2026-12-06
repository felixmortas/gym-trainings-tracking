package com.onesignal.user.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f25954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f25955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U7.e f25956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.a f25957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f25958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f25959f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f25961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f25962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f25963d;

        public a(String appId, String newIdentityOneSignalId, String externalId, String str) {
            q.g(appId, "appId");
            q.g(newIdentityOneSignalId, "newIdentityOneSignalId");
            q.g(externalId, "externalId");
            this.f25960a = appId;
            this.f25961b = newIdentityOneSignalId;
            this.f25962c = externalId;
            this.f25963d = str;
        }

        public final String a() {
            return this.f25960a;
        }

        public final String b() {
            return this.f25963d;
        }

        public final String c() {
            return this.f25962c;
        }

        public final String d() {
            return this.f25961b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return q.b(this.f25960a, aVar.f25960a) && q.b(this.f25961b, aVar.f25961b) && q.b(this.f25962c, aVar.f25962c) && q.b(this.f25963d, aVar.f25963d);
        }

        public int hashCode() {
            int iHashCode = ((((this.f25960a.hashCode() * 31) + this.f25961b.hashCode()) * 31) + this.f25962c.hashCode()) * 31;
            String str = this.f25963d;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "LoginEnqueueContext(appId=" + this.f25960a + ", newIdentityOneSignalId=" + this.f25961b + ", externalId=" + this.f25962c + ", existingOneSignalId=" + this.f25963d + ')';
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25964a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25966c;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25964a = obj;
            this.f25966c |= androidx.customview.widget.a.INVALID_ID;
            return d.this.a(null, this);
        }
    }

    static final class c extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25967a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(2);
            this.f25967a = str;
        }

        public final void a(com.onesignal.user.internal.identity.a identityModel, com.onesignal.user.internal.properties.a aVar) {
            q.g(identityModel, "identityModel");
            q.g(aVar, "<anonymous parameter 1>");
            identityModel.c1(this.f25967a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((com.onesignal.user.internal.identity.a) obj, (com.onesignal.user.internal.properties.a) obj2);
            return H.f36859a;
        }
    }

    public d(com.onesignal.user.internal.identity.b identityModelStore, l userSwitcher, U7.e operationRepo, com.onesignal.core.internal.config.a configModel, com.onesignal.user.internal.jwt.c jwtTokenStore, Object lock) {
        q.g(identityModelStore, "identityModelStore");
        q.g(userSwitcher, "userSwitcher");
        q.g(operationRepo, "operationRepo");
        q.g(configModel, "configModel");
        q.g(jwtTokenStore, "jwtTokenStore");
        q.g(lock, "lock");
        this.f25954a = identityModelStore;
        this.f25955b = userSwitcher;
        this.f25956c = operationRepo;
        this.f25957d = configModel;
        this.f25958e = jwtTokenStore;
        this.f25959f = lock;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(a aVar, Ab.d dVar) {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25966c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25966c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        b bVar2 = bVar;
        Object objB = bVar2.f25964a;
        Object objE = Bb.b.e();
        int i11 = bVar2.f25966c;
        if (i11 == 0) {
            s.b(objB);
            U7.e eVar = this.f25956c;
            p010a9.f fVar = new p010a9.f(aVar.a(), aVar.d(), aVar.c(), aVar.b());
            bVar2.f25966c = 1;
            objB = U7.e.a.b(eVar, fVar, false, bVar2, 2, null);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objB);
        }
        if (!((Boolean) objB).booleanValue()) {
            com.onesignal.debug.internal.logging.a.x("Could not login user", null, 2, null);
        }
        return H.f36859a;
    }

    public final a b(String externalId, String str) {
        q.g(externalId, "externalId");
        synchronized (this.f25959f) {
            String externalId2 = ((com.onesignal.user.internal.identity.a) this.f25954a.a()).getExternalId();
            String onesignalId = ((com.onesignal.user.internal.identity.a) this.f25954a.a()).getOnesignalId();
            if (q.b(externalId2, externalId)) {
                if (str != null) {
                    this.f25958e.g(externalId, str);
                    this.f25956c.a();
                }
                return null;
            }
            this.f25958e.g(externalId, str);
            l.b(this.f25955b, false, new c(externalId), 1, null);
            String onesignalId2 = ((com.onesignal.user.internal.identity.a) this.f25954a.a()).getOnesignalId();
            if (this.f25957d.getUseIdentityVerification$com_onesignal_core() == com.onesignal.user.internal.jwt.b.REQUIRED || externalId2 != null) {
                onesignalId = null;
            }
            return new a(this.f25957d.getAppId(), onesignalId2, externalId, onesignalId);
        }
    }
}
