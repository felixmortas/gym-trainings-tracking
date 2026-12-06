package com.onesignal.user.internal.operations.impl.executors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p010a9.p;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements U7.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f26109k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W8.c f26110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q7.a f26111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L7.f f26112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.e f26113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f26114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final X8.a f26115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p038c9.a f26116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final H7.c f26117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f26118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26119j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26121b;

        static {
            int[] iArr = new int[com.onesignal.common.f.a.values().length];
            try {
                iArr[com.onesignal.common.f.a.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.common.f.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.onesignal.common.f.a.INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.onesignal.common.f.a.UNAUTHORIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.onesignal.common.f.a.MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f26120a = iArr;
            int[] iArr2 = new int[com.onesignal.user.internal.subscriptions.g.values().length];
            try {
                iArr2[com.onesignal.user.internal.subscriptions.g.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.onesignal.user.internal.subscriptions.g.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f26121b = iArr2;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f26125d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f26127f;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26125d = obj;
            this.f26127f |= androidx.customview.widget.a.INVALID_ID;
            return i.this.h(null, null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f26130c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26132e;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26130c = obj;
            this.f26132e |= androidx.customview.widget.a.INVALID_ID;
            return i.this.i(null, this);
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f26133a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26135c;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26133a = obj;
            this.f26135c |= androidx.customview.widget.a.INVALID_ID;
            return i.this.j(null, this);
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f26139d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f26141f;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26139d = obj;
            this.f26141f |= androidx.customview.widget.a.INVALID_ID;
            return i.this.l(null, null, this);
        }
    }

    public i(W8.c _subscriptionBackend, Q7.a _deviceService, L7.f _applicationService, com.onesignal.user.internal.subscriptions.e _subscriptionModelStore, com.onesignal.core.internal.config.b _configModelStore, X8.a _buildUserService, p038c9.a _newRecordState, H7.c _consistencyManager, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        q.g(_subscriptionBackend, "_subscriptionBackend");
        q.g(_deviceService, "_deviceService");
        q.g(_applicationService, "_applicationService");
        q.g(_subscriptionModelStore, "_subscriptionModelStore");
        q.g(_configModelStore, "_configModelStore");
        q.g(_buildUserService, "_buildUserService");
        q.g(_newRecordState, "_newRecordState");
        q.g(_consistencyManager, "_consistencyManager");
        q.g(_jwtTokenStore, "_jwtTokenStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        this.f26110a = _subscriptionBackend;
        this.f26111b = _deviceService;
        this.f26112c = _applicationService;
        this.f26113d = _subscriptionModelStore;
        this.f26114e = _configModelStore;
        this.f26115f = _buildUserService;
        this.f26116g = _newRecordState;
        this.f26117h = _consistencyManager;
        this.f26118i = _jwtTokenStore;
        this.f26119j = _identityVerificationService;
    }

    private final W8.i g(com.onesignal.user.internal.subscriptions.g gVar) {
        int i10 = b.f26121b[gVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? W8.i.Companion.a(this.f26111b.c()) : W8.i.EMAIL;
        }
        return W8.i.SMS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x016a A[Catch: a -> 0x006d, TryCatch #0 {a -> 0x006d, blocks: (B:23:0x0068, B:64:0x0166, B:66:0x016a, B:68:0x017c, B:70:0x018a, B:75:0x01a5), top: B:116:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x017c A[Catch: a -> 0x006d, TryCatch #0 {a -> 0x006d, blocks: (B:23:0x0068, B:64:0x0166, B:66:0x016a, B:68:0x017c, B:70:0x018a, B:75:0x01a5), top: B:116:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x018a A[Catch: a -> 0x006d, TryCatch #0 {a -> 0x006d, blocks: (B:23:0x0068, B:64:0x0166, B:66:0x016a, B:68:0x017c, B:70:0x018a, B:75:0x01a5), top: B:116:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a5 A[Catch: a -> 0x006d, TRY_LEAVE, TryCatch #0 {a -> 0x006d, blocks: (B:23:0x0068, B:64:0x0166, B:66:0x016a, B:68:0x017c, B:70:0x018a, B:75:0x01a5), top: B:116:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c7 A[Catch: a -> 0x01d3, TryCatch #2 {a -> 0x01d3, blocks: (B:78:0x01b8, B:80:0x01c7, B:83:0x01d6, B:85:0x01ec, B:86:0x01f7), top: B:119:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ec A[Catch: a -> 0x01d3, TryCatch #2 {a -> 0x01d3, blocks: (B:78:0x01b8, B:80:0x01c7, B:83:0x01d6, B:85:0x01ec, B:86:0x01f7), top: B:119:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b5, code lost:
    
        if (r3.b("IamFetchReadyCondition", r11) == r4) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(p010a9.a r29, java.util.List r30, Ab.d r31) {
        /*
            Method dump skipped, instruction units count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.i.h(a9.a, java.util.List, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:43:0x00ca->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(p010a9.c cVar, Ab.d dVar) {
        d dVar2;
        I7.a aVar;
        i iVar;
        int i10;
        List listN;
        Iterator it;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i11 = dVar2.f26132e;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f26132e = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f26130c;
        Object objE = Bb.b.e();
        int i12 = dVar2.f26132e;
        if (i12 == 0) {
            s.b(obj);
            String strD = com.onesignal.user.internal.operations.impl.executors.b.d(cVar, this.f26118i, this.f26119j);
            try {
                W8.c cVar2 = this.f26110a;
                String appId = cVar.getAppId();
                String subscriptionId = cVar.getSubscriptionId();
                dVar2.f26128a = this;
                dVar2.f26129b = cVar;
                dVar2.f26132e = 1;
                if (cVar2.c(appId, subscriptionId, strD, dVar2) == objE) {
                    return objE;
                }
                iVar = this;
            } catch (I7.a e10) {
                aVar = e10;
                iVar = this;
                i10 = b.f26120a[com.onesignal.common.f.f23677a.b(aVar.c()).ordinal()];
                if (i10 != 1) {
                    return new U7.a(U7.b.FAIL_RETRY, null, null, aVar.b(), 6, null);
                }
                if (i10 != 4) {
                    return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, aVar.b(), 6, null);
                }
                if (i10 != 5) {
                    return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                }
                if (aVar.c() == 404 && ((listN = AbstractC2399p.n(cVar.getOnesignalId(), cVar.getSubscriptionId())) == null || !listN.isEmpty())) {
                    it = listN.iterator();
                    while (it.hasNext()) {
                        if (iVar.f26116g.c((String) it.next())) {
                            return new U7.a(U7.b.FAIL_RETRY, null, null, aVar.b(), 6, null);
                        }
                    }
                }
                return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (p010a9.c) dVar2.f26129b;
            iVar = (i) dVar2.f26128a;
            try {
                s.b(obj);
            } catch (I7.a e11) {
                aVar = e11;
                i10 = b.f26120a[com.onesignal.common.f.f23677a.b(aVar.c()).ordinal()];
                if (i10 != 1) {
                    return new U7.a(U7.b.FAIL_RETRY, null, null, aVar.b(), 6, null);
                }
                if (i10 != 4) {
                    return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, aVar.b(), 6, null);
                }
                if (i10 != 5) {
                    return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                }
                if (aVar.c() == 404) {
                    it = listN.iterator();
                    while (it.hasNext()) {
                        if (iVar.f26116g.c((String) it.next())) {
                            return new U7.a(U7.b.FAIL_RETRY, null, null, aVar.b(), 6, null);
                        }
                    }
                }
                return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
            }
        }
        iVar.f26113d.l(cVar.getSubscriptionId(), "HYDRATE");
        return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(p pVar, Ab.d dVar) {
        e eVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f26135c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f26135c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        e eVar2 = eVar;
        Object obj = eVar2.f26133a;
        Object objE = Bb.b.e();
        int i11 = eVar2.f26135c;
        try {
            if (i11 == 0) {
                s.b(obj);
                com.onesignal.user.internal.operations.impl.executors.d dVarA = com.onesignal.user.internal.operations.impl.executors.b.a(pVar, pVar.getOnesignalId(), this.f26118i, this.f26119j);
                W8.c cVar = this.f26110a;
                String appId = pVar.getAppId();
                String subscriptionId = pVar.getSubscriptionId();
                String strA = dVarA.a();
                String strB = dVarA.b();
                String strC = dVarA.c();
                eVar2.f26135c = 1;
                if (cVar.e(appId, subscriptionId, strA, strB, strC, eVar2) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
        } catch (I7.a e10) {
            int i12 = b.f26120a[com.onesignal.common.f.f23677a.b(e10.c()).ordinal()];
            if (i12 != 1) {
                return i12 != 4 ? new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null) : new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e10.b(), 6, null);
            }
            return new U7.a(U7.b.FAIL_RETRY, null, null, e10.b(), 6, null);
        }
    }

    private final Object k(p010a9.a aVar, List list, Ab.d dVar) {
        Object objPrevious;
        String address;
        com.onesignal.user.internal.subscriptions.f status;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((U7.f) it.next()) instanceof p010a9.c) {
                    return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                }
            }
        }
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(((U7.f) objPrevious) instanceof p010a9.q));
        p010a9.q qVar = (p010a9.q) objPrevious;
        String appId = aVar.getAppId();
        String onesignalId = aVar.getOnesignalId();
        String externalId = aVar.getExternalId();
        String subscriptionId = aVar.getSubscriptionId();
        com.onesignal.user.internal.subscriptions.g type = aVar.getType();
        boolean enabled = qVar != null ? qVar.getEnabled() : aVar.getEnabled();
        if (qVar == null || (address = qVar.getAddress()) == null) {
            address = aVar.getAddress();
        }
        String str = address;
        if (qVar == null || (status = qVar.getStatus()) == null) {
            status = aVar.getStatus();
        }
        p010a9.q qVar2 = new p010a9.q(appId, onesignalId, externalId, subscriptionId, type, enabled, str, status);
        return l(qVar2, AbstractC2399p.e(qVar2), dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x0153  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x0193  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0223  */
    /* JADX WARN: Code duplicated, block: B:76:0x0234  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[LOOP:0: B:62:0x018d->B:87:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012b, code lost:
    
        if (r0.b("IamFetchReadyCondition", r8) == r2) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(p010a9.q r27, java.util.List r28, Ab.d r29) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.i.l(a9.q, java.util.List, Ab.d):java.lang.Object");
    }

    @Override // U7.d
    public Object a(List list, Ab.d dVar) throws Exception {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "SubscriptionOperationExecutor(operations: " + list + ')');
        U7.f fVar = (U7.f) AbstractC2399p.c0(list);
        if (fVar instanceof p010a9.a) {
            p010a9.a aVar = (p010a9.a) fVar;
            return !com.onesignal.common.c.f23648a.b(aVar.getSubscriptionId()) ? k(aVar, list, dVar) : h(aVar, list, dVar);
        }
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((U7.f) it.next()) instanceof p010a9.c) {
                    if (list.size() > 1) {
                        throw new Exception("Only supports one operation! Attempted operations:\n" + list);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof p010a9.c) {
                            arrayList.add(obj);
                        }
                    }
                    return i((p010a9.c) AbstractC2399p.c0(arrayList), dVar);
                }
            }
        }
        if (fVar instanceof p010a9.q) {
            return l((p010a9.q) fVar, list, dVar);
        }
        if (!(fVar instanceof p)) {
            throw new Exception("Unrecognized operation: " + fVar);
        }
        if (list.size() <= 1) {
            return j((p) fVar, dVar);
        }
        throw new Exception("TransferSubscriptionOperation only supports one operation! Attempted operations:\n" + list);
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.n("create-subscription", "update-subscription", "delete-subscription", "transfer-subscription");
    }
}
