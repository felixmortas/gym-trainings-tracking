package com.onesignal.notifications.internal.registration.impl;

import Tb.a1;
import com.amazon.device.messaging.ADM;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements M8.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.onesignal.common.threading.e f25544b;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25546b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25548d;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25546b = obj;
            this.f25548d |= androidx.customview.widget.a.INVALID_ID;
            return e.this.b(this);
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ J f25551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f25552d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(J j10, e eVar, Ab.d dVar) {
            super(2, dVar);
            this.f25551c = j10;
            this.f25552d = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new b(this.f25551c, this.f25552d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            J j10;
            String str;
            J j11;
            Object objE = Bb.b.e();
            int i10 = this.f25550b;
            if (i10 == 0) {
                s.b(obj);
                j10 = this.f25551c;
                com.onesignal.common.threading.e eVar = this.f25552d.f25544b;
                if (eVar != null) {
                    this.f25549a = j10;
                    this.f25550b = 1;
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
            j11 = (J) this.f25549a;
            s.b(obj);
            J j12 = j11;
            str = (String) obj;
            j10 = j12;
            j10.f30994a = str;
            return H.f36859a;
        }
    }

    public e(L7.f _applicationService) {
        q.g(_applicationService, "_applicationService");
        this.f25543a = _applicationService;
    }

    @Override // com.onesignal.notifications.internal.registration.impl.d
    public Object a(String str, Ab.d dVar) {
        com.onesignal.common.threading.e eVar = this.f25544b;
        if (eVar != null) {
            eVar.b(str);
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // M8.a
    public Object b(Ab.d dVar) {
        a aVar;
        J j10;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f25548d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25548d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f25546b;
        Object objE = Bb.b.e();
        int i11 = aVar.f25548d;
        if (i11 == 0) {
            s.b(obj);
            this.f25544b = new com.onesignal.common.threading.e();
            ADM adm = new ADM(this.f25543a.g());
            J j11 = new J();
            String registrationId = adm.getRegistrationId();
            j11.f30994a = registrationId;
            if (registrationId != null) {
                com.onesignal.debug.internal.logging.a.d("ADM Already registered with ID:" + ((String) j11.f30994a), null, 2, null);
                return new M8.a.C0101a((String) j11.f30994a, com.onesignal.user.internal.subscriptions.f.SUBSCRIBED);
            }
            adm.startRegister();
            b bVar = new b(j11, this, null);
            aVar.f25545a = j11;
            aVar.f25548d = 1;
            if (a1.c(30000L, bVar, aVar) == objE) {
                return objE;
            }
            j10 = j11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = (J) aVar.f25545a;
            s.b(obj);
        }
        if (j10.f30994a == null) {
            com.onesignal.debug.internal.logging.a.k("com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions.", null, 2, null);
            return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.ERROR);
        }
        com.onesignal.debug.internal.logging.a.d("ADM registered with ID:" + ((String) j10.f30994a), null, 2, null);
        return new M8.a.C0101a((String) j10.f30994a, com.onesignal.user.internal.subscriptions.f.SUBSCRIBED);
    }
}
