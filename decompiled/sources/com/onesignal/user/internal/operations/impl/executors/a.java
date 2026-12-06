package com.onesignal.user.internal.operations.impl.executors;

import android.os.Build;
import com.onesignal.common.AndroidUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p010a9.l;
import p293vb.k;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements U7.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0476a f26022g = new C0476a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z8.a f26023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L7.f f26024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q7.a f26025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f26026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f26028f;

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.a$a, reason: collision with other inner class name */
    public static final class C0476a {
        public /* synthetic */ C0476a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0476a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26029a;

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
            f26029a = iArr;
        }
    }

    static final class c extends r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.customEvents.impl.c invoke() {
            return new com.onesignal.user.internal.customEvents.impl.c(a.this.f26025c.c().name(), com.onesignal.common.g.f23679a.b(), AndroidUtils.f23642a.d(a.this.f26024b.g()), "AndroidPush", Build.MODEL, Build.VERSION.RELEASE);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f26031a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26033c;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26031a = obj;
            this.f26033c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, this);
        }
    }

    public a(Z8.a customEventBackendService, L7.f applicationService, Q7.a deviceService, com.onesignal.user.internal.jwt.c jwtTokenStore, com.onesignal.core.internal.config.impl.c identityVerificationService) {
        q.g(customEventBackendService, "customEventBackendService");
        q.g(applicationService, "applicationService");
        q.g(deviceService, "deviceService");
        q.g(jwtTokenStore, "jwtTokenStore");
        q.g(identityVerificationService, "identityVerificationService");
        this.f26023a = customEventBackendService;
        this.f26024b = applicationService;
        this.f26025c = deviceService;
        this.f26026d = jwtTokenStore;
        this.f26027e = identityVerificationService;
        this.f26028f = k.a(new c());
    }

    private final com.onesignal.user.internal.customEvents.impl.c e() {
        return (com.onesignal.user.internal.customEvents.impl.c) this.f26028f.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // U7.d
    public Object a(List list, Ab.d dVar) {
        d dVar2;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f26033c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f26033c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        d dVar3 = dVar2;
        Object obj = dVar3.f26031a;
        Object objE = Bb.b.e();
        int i11 = dVar3.f26033c;
        try {
            if (i11 == 0) {
                s.b(obj);
                U7.f fVar = (U7.f) AbstractC2399p.c0(list);
                if (fVar instanceof l) {
                    String strD = com.onesignal.user.internal.operations.impl.executors.b.d(fVar, this.f26026d, this.f26027e);
                    Z8.a aVar = this.f26023a;
                    String appId = ((l) fVar).getAppId();
                    String onesignalId = ((l) fVar).getOnesignalId();
                    String externalId = fVar.getExternalId();
                    long timeStamp = ((l) fVar).getTimeStamp();
                    String eventName = ((l) fVar).getEventName();
                    String eventProperties = ((l) fVar).getEventProperties();
                    com.onesignal.user.internal.customEvents.impl.c cVarE = e();
                    dVar3.f26033c = 1;
                    if (aVar.a(appId, onesignalId, externalId, timeStamp, eventName, eventProperties, cVarE, strD, dVar3) == objE) {
                        return objE;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
        } catch (I7.a e10) {
            int i12 = b.f26029a[com.onesignal.common.f.f23677a.b(e10.c()).ordinal()];
            if (i12 != 1) {
                return i12 != 2 ? new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null) : new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e10.b(), 6, null);
            }
            return new U7.a(U7.b.FAIL_RETRY, null, null, e10.b(), 6, null);
        }
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.e("custom-event");
    }
}
