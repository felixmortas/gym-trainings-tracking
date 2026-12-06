package com.onesignal.user.internal.operations.impl.executors;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements U7.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f26051e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W8.c f26052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f26054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26055d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26056a;

        static {
            int[] iArr = new int[com.onesignal.common.f.a.values().length];
            try {
                iArr[com.onesignal.common.f.a.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.common.f.a.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26056a = iArr;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f26059c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26061e;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26059c = obj;
            this.f26061e |= androidx.customview.widget.a.INVALID_ID;
            return e.this.d(null, this);
        }
    }

    public e(W8.c _subscriptionBackend, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        q.g(_subscriptionBackend, "_subscriptionBackend");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        this.f26052a = _subscriptionBackend;
        this.f26053b = _identityModelStore;
        this.f26054c = _propertiesModelStore;
        this.f26055d = _identityVerificationService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(p010a9.e eVar, Ab.d dVar) {
        c cVar;
        e eVar2;
        p010a9.e eVar3;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f26061e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f26061e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object objB = cVar.f26059c;
        Object objE = Bb.b.e();
        int i11 = cVar.f26061e;
        try {
            if (i11 == 0) {
                s.b(objB);
                W8.c cVar2 = this.f26052a;
                String appId = eVar.getAppId();
                String subscriptionId = eVar.getSubscriptionId();
                cVar.f26057a = this;
                cVar.f26058b = eVar;
                cVar.f26061e = 1;
                objB = cVar2.b(appId, subscriptionId, cVar);
                if (objB == objE) {
                    return objE;
                }
                eVar2 = this;
                eVar3 = eVar;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar3 = (p010a9.e) cVar.f26058b;
                eVar2 = (e) cVar.f26057a;
                s.b(objB);
            }
            String str = (String) ((Map) objB).get("onesignal_id");
            String str2 = str == null ? null : str;
            if (str2 == null) {
                com.onesignal.debug.internal.logging.a.x("Subscription " + eVar3.getSubscriptionId() + " has no onesignal_id!", null, 2, null);
                return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(eVar3.getOnesignalId(), str2);
            com.onesignal.user.internal.identity.a aVar = (com.onesignal.user.internal.identity.a) eVar2.f26053b.a();
            com.onesignal.user.internal.properties.a aVar2 = (com.onesignal.user.internal.properties.a) eVar2.f26054c.a();
            if (q.b(aVar.getOnesignalId(), eVar3.getOnesignalId())) {
                com.onesignal.common.modeling.g.T0(aVar, "onesignal_id", str2, "HYDRATE", false, 8, null);
            }
            if (q.b(aVar2.getOnesignalId(), eVar3.getOnesignalId())) {
                com.onesignal.common.modeling.g.T0(aVar2, "onesignalId", str2, "HYDRATE", false, 8, null);
            }
            return new U7.a(U7.b.SUCCESS, linkedHashMap, AbstractC2399p.e(new p010a9.h(eVar3.getAppId(), str2, eVar3.getExternalId())), null, 8, null);
        } catch (I7.a e10) {
            int i12 = b.f26056a[com.onesignal.common.f.f23677a.b(e10.c()).ordinal()];
            if (i12 != 1) {
                return i12 != 2 ? new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null) : new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, null, 14, null);
            }
            return new U7.a(U7.b.FAIL_RETRY, null, null, null, 14, null);
        }
    }

    @Override // U7.d
    public Object a(List list, Ab.d dVar) throws Exception {
        com.onesignal.debug.internal.logging.a.d("LoginUserFromSubscriptionOperationExecutor(operation: " + list + ')', null, 2, null);
        if (this.f26055d.b() && com.onesignal.user.internal.operations.impl.executors.b.e(this.f26055d.a())) {
            com.onesignal.debug.internal.logging.a.x("LoginUserFromSubscriptionOperation is not supported when identity verification is enabled. Dropping.", null, 2, null);
            return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
        }
        if (list.size() > 1) {
            throw new Exception("Only supports one operation! Attempted operations:\n" + list);
        }
        U7.f fVar = (U7.f) AbstractC2399p.c0(list);
        if (fVar instanceof p010a9.e) {
            return d((p010a9.e) fVar, dVar);
        }
        throw new Exception("Unrecognized operation: " + fVar);
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.e("login-user-from-subscription");
    }
}
