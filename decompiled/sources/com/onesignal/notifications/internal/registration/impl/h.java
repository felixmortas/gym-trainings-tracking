package com.onesignal.notifications.internal.registration.impl;

import Tb.a1;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements M8.a, com.onesignal.notifications.internal.registration.impl.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f25579d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q7.a f25580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L7.f f25581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.onesignal.common.threading.e f25582c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25584b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25586d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25584b = obj;
            this.f25586d |= androidx.customview.widget.a.INVALID_ID;
            return h.this.e(null, this);
        }
    }

    static final class c extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ J f25589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f25590d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(J j10, h hVar, Ab.d dVar) {
            super(2, dVar);
            this.f25589c = j10;
            this.f25590d = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new c(this.f25589c, this.f25590d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            J j10;
            String str;
            J j11;
            Object objE = Bb.b.e();
            int i10 = this.f25588b;
            if (i10 == 0) {
                s.b(obj);
                j10 = this.f25589c;
                com.onesignal.common.threading.e eVar = this.f25590d.f25582c;
                if (eVar != null) {
                    this.f25587a = j10;
                    this.f25588b = 1;
                    Object objA = eVar.a(this);
                    if (objA == objE) {
                        return objE;
                    }
                    j11 = j10;
                    obj = objA;
                } else {
                    str = null;
                }
                j10.f30994a = str;
                return H.f36859a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = (J) this.f25587a;
            s.b(obj);
            J j12 = j11;
            str = (String) obj;
            j10 = j12;
            j10.f30994a = str;
            return H.f36859a;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25591a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25593c;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25591a = obj;
            this.f25593c |= androidx.customview.widget.a.INVALID_ID;
            return h.this.b(this);
        }
    }

    public h(Q7.a _deviceService, L7.f _applicationService) {
        q.g(_deviceService, "_deviceService");
        q.g(_applicationService, "_applicationService");
        this.f25580a = _deviceService;
        this.f25581b = _applicationService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, Ab.d dVar) {
        b bVar;
        J j10;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25586d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25586d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f25584b;
        Object objE = Bb.b.e();
        int i11 = bVar.f25586d;
        if (i11 == 0) {
            s.b(obj);
            if (!this.f25580a.a()) {
                return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.MISSING_HMS_PUSHKIT_LIBRARY);
            }
            this.f25582c = new com.onesignal.common.threading.e();
            String string = AGConnectServicesConfig.fromContext(context).getString("client/app_id");
            HmsInstanceId hmsInstanceId = HmsInstanceId.getInstance(context);
            J j11 = new J();
            String token = hmsInstanceId.getToken(string, "HCM");
            j11.f30994a = token;
            if (!TextUtils.isEmpty(token)) {
                com.onesignal.debug.internal.logging.a.k("Device registered for HMS, push token = " + ((String) j11.f30994a), null, 2, null);
                return new M8.a.C0101a((String) j11.f30994a, com.onesignal.user.internal.subscriptions.f.SUBSCRIBED);
            }
            c cVar = new c(j11, this, null);
            bVar.f25583a = j11;
            bVar.f25586d = 1;
            if (a1.c(30000L, cVar, bVar) == objE) {
                return objE;
            }
            j10 = j11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = (J) bVar.f25583a;
            s.b(obj);
        }
        if (j10.f30994a == null) {
            com.onesignal.debug.internal.logging.a.x("HmsMessageServiceOneSignal.onNewToken timed out.", null, 2, null);
            return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.HMS_TOKEN_TIMEOUT);
        }
        com.onesignal.debug.internal.logging.a.d("HMS registered with ID:" + ((String) j10.f30994a), null, 2, null);
        return new M8.a.C0101a((String) j10.f30994a, com.onesignal.user.internal.subscriptions.f.SUBSCRIBED);
    }

    @Override // com.onesignal.notifications.internal.registration.impl.d
    public Object a(String str, Ab.d dVar) {
        com.onesignal.common.threading.e eVar = this.f25582c;
        if (eVar != null) {
            eVar.b(str);
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // M8.a
    public Object b(Ab.d dVar) {
        d dVar2;
        M8.a.C0101a c0101a;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f25593c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f25593c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object objE = dVar2.f25591a;
        Object objE2 = Bb.b.e();
        int i11 = dVar2.f25593c;
        try {
            if (i11 == 0) {
                s.b(objE);
                Context contextG = this.f25581b.g();
                dVar2.f25593c = 1;
                objE = e(contextG, dVar2);
                if (objE == objE2) {
                    return objE2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(objE);
            }
            c0101a = (M8.a.C0101a) objE;
        } catch (ApiException e10) {
            com.onesignal.debug.internal.logging.a.e("HMS ApiException getting Huawei push token!", e10);
            c0101a = new M8.a.C0101a(null, e10.getStatusCode() == 907135000 ? com.onesignal.user.internal.subscriptions.f.HMS_ARGUMENTS_INVALID : com.onesignal.user.internal.subscriptions.f.HMS_API_EXCEPTION_OTHER);
        }
        q.d(c0101a);
        return c0101a;
    }
}
