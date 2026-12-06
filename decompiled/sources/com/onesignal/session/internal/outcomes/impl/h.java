package com.onesignal.session.internal.outcomes.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements T8.a, com.onesignal.core.internal.startup.b, com.onesignal.session.internal.session.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f25784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R8.a f25785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.session.internal.outcomes.impl.d f25786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.session.internal.outcomes.impl.c f25787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.session.internal.outcomes.impl.b f25788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f25790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f25791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Q7.a f25792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final X7.a f25793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f25794k;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f25796b;

        static {
            int[] iArr = new int[R8.d.values().length];
            try {
                iArr[R8.d.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[R8.d.INDIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[R8.d.UNATTRIBUTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[R8.d.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f25795a = iArr;
            int[] iArr2 = new int[R8.c.values().length];
            try {
                iArr2[R8.c.IAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[R8.c.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f25796b = iArr2;
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25797a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25799c;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25797a = obj;
            this.f25799c |= androidx.customview.widget.a.INVALID_ID;
            return h.this.m(null, null, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25800a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.onesignal.session.internal.outcomes.impl.f f25802c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.onesignal.session.internal.outcomes.impl.f fVar, Ab.d dVar) {
            super(1, dVar);
            this.f25802c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new c(this.f25802c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((c) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25800a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.session.internal.outcomes.impl.d dVar = h.this.f25786c;
                com.onesignal.session.internal.outcomes.impl.f fVar = this.f25802c;
                this.f25800a = 1;
                if (dVar.d(fVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f25806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f25807e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25809g;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25807e = obj;
            this.f25809g |= androidx.customview.widget.a.INVALID_ID;
            return h.this.t(null, 0.0f, 0L, null, this);
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25812c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25814e;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25812c = obj;
            this.f25814e |= androidx.customview.widget.a.INVALID_ID;
            return h.this.u(null, this);
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25817c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25819e;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25817c = obj;
            this.f25819e |= androidx.customview.widget.a.INVALID_ID;
            return h.this.v(this);
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25823d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25825f;

        g(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25823d = obj;
            this.f25825f |= androidx.customview.widget.a.INVALID_ID;
            return h.this.w(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.session.internal.outcomes.impl.h$h, reason: collision with other inner class name */
    static final class C0467h extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25826a;

        C0467h(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new C0467h(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((C0467h) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r5.f(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r4.f25826a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r5)
                goto L3b
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                p293vb.s.b(r5)
                goto L2c
            L1e:
                p293vb.s.b(r5)
                com.onesignal.session.internal.outcomes.impl.h r5 = com.onesignal.session.internal.outcomes.impl.h.this
                r4.f25826a = r3
                java.lang.Object r5 = com.onesignal.session.internal.outcomes.impl.h.k(r5, r4)
                if (r5 != r0) goto L2c
                goto L3a
            L2c:
                com.onesignal.session.internal.outcomes.impl.h r5 = com.onesignal.session.internal.outcomes.impl.h.this
                com.onesignal.session.internal.outcomes.impl.d r5 = com.onesignal.session.internal.outcomes.impl.h.f(r5)
                r4.f25826a = r2
                java.lang.Object r5 = r5.f(r4)
                if (r5 != r0) goto L3b
            L3a:
                return r0
            L3b:
                vb.H r5 = p293vb.H.f36859a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.session.internal.outcomes.impl.h.C0467h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public h(com.onesignal.session.internal.session.b _session, R8.a _influenceManager, com.onesignal.session.internal.outcomes.impl.d _outcomeEventsCache, com.onesignal.session.internal.outcomes.impl.c _outcomeEventsPreferences, com.onesignal.session.internal.outcomes.impl.b _outcomeEventsBackend, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.subscriptions.b _subscriptionManager, Q7.a _deviceService, X7.a _time) {
        Set setI0;
        q.g(_session, "_session");
        q.g(_influenceManager, "_influenceManager");
        q.g(_outcomeEventsCache, "_outcomeEventsCache");
        q.g(_outcomeEventsPreferences, "_outcomeEventsPreferences");
        q.g(_outcomeEventsBackend, "_outcomeEventsBackend");
        q.g(_configModelStore, "_configModelStore");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_subscriptionManager, "_subscriptionManager");
        q.g(_deviceService, "_deviceService");
        q.g(_time, "_time");
        this.f25784a = _session;
        this.f25785b = _influenceManager;
        this.f25786c = _outcomeEventsCache;
        this.f25787d = _outcomeEventsPreferences;
        this.f25788e = _outcomeEventsBackend;
        this.f25789f = _configModelStore;
        this.f25790g = _identityModelStore;
        this.f25791h = _subscriptionManager;
        this.f25792i = _deviceService;
        this.f25793j = _time;
        this.f25794k = new LinkedHashSet();
        Set setA = _outcomeEventsPreferences.a();
        this.f25794k = (setA == null || (setI0 = AbstractC2399p.I0(setA)) == null) ? new LinkedHashSet() : setI0;
        _session.B(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, List list, Ab.d dVar) {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25799c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25799c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objA = bVar.f25797a;
        Object objE = Bb.b.e();
        int i11 = bVar.f25799c;
        if (i11 == 0) {
            s.b(objA);
            com.onesignal.session.internal.outcomes.impl.d dVar2 = this.f25786c;
            bVar.f25799c = 1;
            objA = dVar2.a(str, list, bVar);
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
        }
        List list2 = (List) objA;
        if (list2.isEmpty()) {
            return null;
        }
        return list2;
    }

    private final List n(List list) {
        List listH0 = AbstractC2399p.H0(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            R8.b bVar = (R8.b) it.next();
            if (bVar.d().e()) {
                com.onesignal.debug.internal.logging.a.d("OutcomeEventsController.removeDisabledInfluences: Outcomes disabled for channel: " + bVar.c(), null, 2, null);
                listH0.remove(bVar);
            }
        }
        return listH0;
    }

    private final Object o(com.onesignal.session.internal.outcomes.impl.f fVar, Ab.d dVar) throws I7.a {
        Boolean boolA;
        String appId = ((com.onesignal.core.internal.config.a) this.f25789f.a()).getAppId();
        String id = this.f25791h.J().c().getId();
        String strB = W8.i.Companion.a(this.f25792i.c()).b();
        if (id.length() == 0 || strB.length() == 0) {
            throw new I7.a(0, null, null, 6, null);
        }
        com.onesignal.session.internal.outcomes.impl.e eVarA = com.onesignal.session.internal.outcomes.impl.e.f25768g.a(fVar);
        int i10 = a.f25795a[eVarA.c().ordinal()];
        if (i10 != 1) {
            boolA = i10 != 2 ? null : kotlin.coroutines.jvm.internal.b.a(false);
        } else {
            boolA = kotlin.coroutines.jvm.internal.b.a(true);
        }
        Object objA = this.f25788e.a(appId, ((com.onesignal.user.internal.identity.a) this.f25790g.a()).getOnesignalId(), id, strB, boolA, eVarA, dVar);
        return objA == Bb.b.e() ? objA : H.f36859a;
    }

    private final void p(com.onesignal.session.internal.outcomes.impl.f fVar) {
        com.onesignal.common.threading.c.d(new c(fVar, null));
    }

    private final void q() {
        this.f25787d.b(this.f25794k);
    }

    private final void r(com.onesignal.session.internal.outcomes.impl.f fVar) {
        if (fVar.f()) {
            q();
        } else {
            p(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x013e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0166, please report this as an issue */
    public final Object t(String str, float f10, long j10, List list, Ab.d dVar) {
        d dVar2;
        String str2;
        long j11;
        com.onesignal.session.internal.outcomes.impl.f fVar;
        h hVar;
        String str3;
        com.onesignal.common.f.a aVarB;
        String str4;
        com.onesignal.session.internal.outcomes.impl.d dVar3;
        com.onesignal.session.internal.outcomes.impl.d dVar4;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f25809g;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f25809g = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f25807e;
        Object objE = Bb.b.e();
        int i11 = dVar2.f25809g;
        if (i11 == 0) {
            s.b(obj);
            long currentTimeMillis = this.f25793j.getCurrentTimeMillis() / ((long) 1000);
            Iterator it = list.iterator();
            boolean z10 = false;
            l lVarX = null;
            l lVarX2 = null;
            while (it.hasNext()) {
                R8.b bVar = (R8.b) it.next();
                int i12 = a.f25795a[bVar.d().ordinal()];
                if (i12 == 1) {
                    if (lVarX == null) {
                        lVarX = new l(null, null, 3, null);
                    }
                    lVarX = x(bVar, lVarX);
                } else if (i12 == 2) {
                    if (lVarX2 == null) {
                        lVarX2 = new l(null, null, 3, null);
                    }
                    lVarX2 = x(bVar, lVarX2);
                } else if (i12 == 3) {
                    z10 = true;
                } else if (i12 == 4) {
                    com.onesignal.debug.internal.logging.a.v("OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for channel: " + bVar.c(), null, 2, null);
                }
            }
            if (lVarX == null && lVarX2 == null && !z10) {
                com.onesignal.debug.internal.logging.a.v("OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for all channels", null, 2, null);
                return null;
            }
            com.onesignal.session.internal.outcomes.impl.f fVar2 = new com.onesignal.session.internal.outcomes.impl.f(str, new k(lVarX, lVarX2), f10, j10, 0L);
            try {
                dVar2.f25803a = this;
                str2 = str;
                try {
                    dVar2.f25804b = str2;
                    dVar2.f25805c = fVar2;
                    dVar2.f25806d = currentTimeMillis;
                    dVar2.f25809g = 1;
                    if (o(fVar2, dVar2) != objE) {
                        j11 = currentTimeMillis;
                        fVar = fVar2;
                        str3 = str2;
                        hVar = this;
                    }
                } catch (I7.a e10) {
                    e = e10;
                    j11 = currentTimeMillis;
                    fVar = fVar2;
                    hVar = this;
                    aVarB = com.onesignal.common.f.f23677a.b(e.c());
                    str4 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + e.c() + " and response: " + e.a();
                    if (aVarB != com.onesignal.common.f.a.RETRYABLE) {
                        com.onesignal.debug.internal.logging.a.k(str4 + " Outcome event was cached and will be reattempted on app cold start", null, 2, null);
                        fVar.g(j11);
                        dVar4 = hVar.f25786c;
                        dVar2.f25803a = null;
                        dVar2.f25804b = null;
                        dVar2.f25805c = null;
                        dVar2.f25809g = 2;
                        if (dVar4.b(fVar, dVar2) != objE) {
                            return null;
                        }
                    } else {
                        com.onesignal.debug.internal.logging.a.x(str4 + " Outcome event will be omitted!", null, 2, null);
                        dVar3 = hVar.f25786c;
                        dVar2.f25803a = null;
                        dVar2.f25804b = null;
                        dVar2.f25805c = null;
                        dVar2.f25809g = 3;
                        if (dVar3.e(fVar, dVar2) != objE) {
                            return null;
                        }
                    }
                }
            } catch (I7.a e11) {
                e = e11;
                str2 = str;
            }
            return objE;
        }
        if (i11 != 1) {
            if (i11 != 2 && i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return null;
        }
        j11 = dVar2.f25806d;
        fVar = (com.onesignal.session.internal.outcomes.impl.f) dVar2.f25805c;
        str3 = (String) dVar2.f25804b;
        hVar = (h) dVar2.f25803a;
        try {
            s.b(obj);
        } catch (I7.a e12) {
            e = e12;
            str2 = str3;
            aVarB = com.onesignal.common.f.f23677a.b(e.c());
            str4 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + e.c() + " and response: " + e.a();
            if (aVarB != com.onesignal.common.f.a.RETRYABLE) {
                com.onesignal.debug.internal.logging.a.x(str4 + " Outcome event will be omitted!", null, 2, null);
                dVar3 = hVar.f25786c;
                dVar2.f25803a = null;
                dVar2.f25804b = null;
                dVar2.f25805c = null;
                dVar2.f25809g = 3;
                if (dVar3.e(fVar, dVar2) != objE) {
                    return objE;
                }
                return null;
            }
            com.onesignal.debug.internal.logging.a.k(str4 + " Outcome event was cached and will be reattempted on app cold start", null, 2, null);
            fVar.g(j11);
            dVar4 = hVar.f25786c;
            dVar2.f25803a = null;
            dVar2.f25804b = null;
            dVar2.f25805c = null;
            dVar2.f25809g = 2;
            if (dVar4.b(fVar, dVar2) != objE) {
                return objE;
            }
            return null;
        }
        hVar.r(fVar);
        return com.onesignal.session.internal.outcomes.impl.e.f25768g.a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r10.e(r9, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e7, code lost:
    
        if (r10.e(r9, r0) == r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(com.onesignal.session.internal.outcomes.impl.f r9, Ab.d r10) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.session.internal.outcomes.impl.h.u(com.onesignal.session.internal.outcomes.impl.f, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[LOOP:0: B:21:0x005d->B:31:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(Ab.d dVar) {
        f fVar;
        h hVar;
        h hVar2;
        Iterator it;
        com.onesignal.session.internal.outcomes.impl.f fVar2;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i10 = fVar.f25819e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f25819e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object objC = fVar.f25817c;
        Object objE = Bb.b.e();
        int i11 = fVar.f25819e;
        if (i11 == 0) {
            s.b(objC);
            com.onesignal.session.internal.outcomes.impl.d dVar2 = this.f25786c;
            fVar.f25815a = this;
            fVar.f25819e = 1;
            objC = dVar2.c(fVar);
            if (objC != objE) {
                hVar = this;
            }
            return objE;
        }
        if (i11 == 1) {
            hVar = (h) fVar.f25815a;
            s.b(objC);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) fVar.f25816b;
            hVar2 = (h) fVar.f25815a;
            s.b(objC);
        }
        while (it.hasNext()) {
            fVar2 = (com.onesignal.session.internal.outcomes.impl.f) it.next();
            fVar.f25815a = hVar2;
            fVar.f25816b = it;
            fVar.f25819e = 2;
            if (hVar2.u(fVar2, fVar) == objE) {
                return objE;
            }
        }
        return H.f36859a;
        hVar2 = hVar;
        it = ((List) objC).iterator();
        while (it.hasNext()) {
            fVar2 = (com.onesignal.session.internal.outcomes.impl.f) it.next();
            fVar.f25815a = hVar2;
            fVar.f25816b = it;
            fVar.f25819e = 2;
            if (hVar2.u(fVar2, fVar) == objE) {
                return objE;
            }
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object w(String str, List list, Ab.d dVar) {
        g gVar;
        List listN;
        h hVar;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i10 = gVar.f25825f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                gVar.f25825f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                gVar = new g(dVar);
            }
        } else {
            gVar = new g(dVar);
        }
        g gVar2 = gVar;
        Object objM = gVar2.f25823d;
        Object objE = Bb.b.e();
        int i11 = gVar2.f25825f;
        if (i11 == 0) {
            s.b(objM);
            listN = n(list);
            if (listN.isEmpty()) {
                com.onesignal.debug.internal.logging.a.d("OutcomeEventsController.sendUniqueOutcomeEvent: Unique Outcome disabled for current session", null, 2, null);
                return null;
            }
            Iterator it = listN.iterator();
            do {
                if (!it.hasNext()) {
                    if (this.f25794k.contains(str)) {
                        com.onesignal.debug.internal.logging.a.d(Rb.m.f("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    Session: " + R8.d.UNATTRIBUTED + "\n                    Outcome name: " + str + "\n                    "), null, 2, null);
                        return null;
                    }
                    this.f25794k.add(str);
                    gVar2.f25825f = 3;
                    Object objT = t(str, 0.0f, 0L, listN, gVar2);
                    if (objT != objE) {
                        return objT;
                    }
                }
            } while (!((R8.b) it.next()).d().b());
            gVar2.f25820a = this;
            gVar2.f25821b = str;
            gVar2.f25822c = listN;
            gVar2.f25825f = 1;
            objM = m(str, listN, gVar2);
            if (objM != objE) {
                hVar = this;
            }
        }
        if (i11 != 1) {
            if (i11 == 2) {
                s.b(objM);
                return objM;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objM);
            return objM;
        }
        List list2 = (List) gVar2.f25822c;
        String str2 = (String) gVar2.f25821b;
        hVar = (h) gVar2.f25820a;
        s.b(objM);
        listN = list2;
        str = str2;
        List list3 = (List) objM;
        if (list3 != null) {
            gVar2.f25820a = null;
            gVar2.f25821b = null;
            gVar2.f25822c = null;
            gVar2.f25825f = 2;
            Object objT2 = hVar.t(str, 0.0f, 0L, list3, gVar2);
            return objT2 == objE ? objE : objT2;
        }
        com.onesignal.debug.internal.logging.a.d(Rb.m.f("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    SessionInfluences: " + listN + "\n                    Outcome name: " + str + "\n                    "), null, 2, null);
        return null;
    }

    private final l x(R8.b bVar, l lVar) {
        int i10 = a.f25796b[bVar.c().ordinal()];
        if (i10 == 1) {
            lVar.c(bVar.b());
            return lVar;
        }
        if (i10 != 2) {
            return lVar;
        }
        lVar.d(bVar.b());
        return lVar;
    }

    @Override // T8.a
    public Object a(String str, Ab.d dVar) {
        return w(str, this.f25785b.c(), dVar);
    }

    @Override // T8.a
    public Object b(long j10, Ab.d dVar) {
        return t("os__session_duration", 0.0f, j10, this.f25785b.c(), dVar);
    }

    @Override // T8.a
    public Object c(String str, Ab.d dVar) {
        return t(str, 0.0f, 0L, this.f25785b.c(), dVar);
    }

    @Override // T8.a
    public Object d(String str, float f10, Ab.d dVar) {
        return t(str, f10, 0L, this.f25785b.c(), dVar);
    }

    @Override // com.onesignal.session.internal.session.a
    public void h(long j10) {
    }

    @Override // com.onesignal.session.internal.session.a
    public void i() {
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        com.onesignal.common.threading.c.d(new C0467h(null));
    }

    @Override // com.onesignal.session.internal.session.a
    public void y() {
        com.onesignal.debug.internal.logging.a.d("OutcomeEventsController.sessionStarted: Cleaning outcomes for new session", null, 2, null);
        this.f25794k = new LinkedHashSet();
        q();
    }
}
