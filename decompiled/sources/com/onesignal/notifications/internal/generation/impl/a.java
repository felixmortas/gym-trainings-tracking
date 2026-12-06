package com.onesignal.notifications.internal.generation.impl;

import Tb.InterfaceC0956u0;
import Tb.J;
import com.onesignal.common.AndroidUtils;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements G8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F8.b f25260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E8.b f25262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final O8.a f25263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H8.b f25264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X7.a f25265g;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.a$a, reason: collision with other inner class name */
    static final class C0451a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25268c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25270e;

        C0451a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25268c = obj;
            this.f25270e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.l(null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f25273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25274d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25276f;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25274d = obj;
            this.f25276f |= androidx.customview.widget.a.INVALID_ID;
            return a.this.m(null, false, false, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25278b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25280d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25278b = obj;
            this.f25280d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.n(null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25283c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25285e;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25283c = obj;
            this.f25285e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.o(null, false, false, this);
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25289d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25290e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f25291f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f25292g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f25293h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25295j;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25293h = obj;
            this.f25295j |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, 0, null, false, 0L, this);
        }
    }

    static final class f extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25296a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.internal.f f25298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ G f25299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.internal.c f25300e;

        /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.a$f$a, reason: collision with other inner class name */
        static final class C0452a extends l implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25301a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f25302b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f25303c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ com.onesignal.notifications.internal.f f25304d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ G f25305e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ com.onesignal.notifications.internal.c f25306f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0452a(a aVar, com.onesignal.notifications.internal.f fVar, G g10, com.onesignal.notifications.internal.c cVar, Ab.d dVar) {
                super(1, dVar);
                this.f25303c = aVar;
                this.f25304d = fVar;
                this.f25305e = g10;
                this.f25306f = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Ab.d dVar) {
                return new C0452a(this.f25303c, this.f25304d, this.f25305e, this.f25306f, dVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Ab.d dVar) {
                return ((C0452a) create(dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                G g10;
                Object objE = Bb.b.e();
                int i10 = this.f25302b;
                if (i10 == 0) {
                    s.b(obj);
                    this.f25303c.f25264f.c(this.f25304d);
                    if (this.f25304d.a()) {
                        this.f25305e.f30991a = false;
                    } else if (this.f25304d.b()) {
                        G g11 = this.f25305e;
                        g11.f30991a = false;
                        com.onesignal.common.threading.e eVarY = this.f25306f.y();
                        this.f25301a = g11;
                        this.f25302b = 1;
                        Object objA = eVarY.a(this);
                        if (objA == objE) {
                            return objE;
                        }
                        g10 = g11;
                        obj = objA;
                    }
                    return H.f36859a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f25301a;
                s.b(obj);
                g10.f30991a = ((Boolean) obj).booleanValue();
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(com.onesignal.notifications.internal.f fVar, G g10, com.onesignal.notifications.internal.c cVar, Ab.d dVar) {
            super(2, dVar);
            this.f25298c = fVar;
            this.f25299d = g10;
            this.f25300e = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new f(this.f25298c, this.f25299d, this.f25300e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((f) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25296a;
            if (i10 == 0) {
                s.b(obj);
                InterfaceC0956u0 interfaceC0956u0A = com.onesignal.common.threading.c.a(new C0452a(a.this, this.f25298c, this.f25299d, this.f25300e, null));
                this.f25296a = 1;
                if (interfaceC0956u0A.d0(this) == objE) {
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

    static final class g extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25307a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.internal.g f25309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ G f25310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.internal.c f25311e;

        /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.a$g$a, reason: collision with other inner class name */
        static final class C0453a extends l implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25312a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f25313b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f25314c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ com.onesignal.notifications.internal.g f25315d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ G f25316e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ com.onesignal.notifications.internal.c f25317f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0453a(a aVar, com.onesignal.notifications.internal.g gVar, G g10, com.onesignal.notifications.internal.c cVar, Ab.d dVar) {
                super(1, dVar);
                this.f25314c = aVar;
                this.f25315d = gVar;
                this.f25316e = g10;
                this.f25317f = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Ab.d dVar) {
                return new C0453a(this.f25314c, this.f25315d, this.f25316e, this.f25317f, dVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Ab.d dVar) {
                return ((C0453a) create(dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                G g10;
                Object objE = Bb.b.e();
                int i10 = this.f25313b;
                if (i10 == 0) {
                    s.b(obj);
                    this.f25314c.f25264f.d(this.f25315d);
                    if (this.f25315d.c()) {
                        this.f25316e.f30991a = false;
                    } else if (this.f25315d.e()) {
                        G g11 = this.f25316e;
                        g11.f30991a = false;
                        com.onesignal.common.threading.e eVarY = this.f25317f.y();
                        this.f25312a = g11;
                        this.f25313b = 1;
                        Object objA = eVarY.a(this);
                        if (objA == objE) {
                            return objE;
                        }
                        g10 = g11;
                        obj = objA;
                    }
                    return H.f36859a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f25312a;
                s.b(obj);
                g10.f30991a = ((Boolean) obj).booleanValue();
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(com.onesignal.notifications.internal.g gVar, G g10, com.onesignal.notifications.internal.c cVar, Ab.d dVar) {
            super(2, dVar);
            this.f25309c = gVar;
            this.f25310d = g10;
            this.f25311e = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new g(this.f25309c, this.f25310d, this.f25311e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25307a;
            if (i10 == 0) {
                s.b(obj);
                InterfaceC0956u0 interfaceC0956u0A = com.onesignal.common.threading.c.a(new C0453a(a.this, this.f25309c, this.f25310d, this.f25311e, null));
                this.f25307a = 1;
                if (interfaceC0956u0A.d0(this) == objE) {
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

    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25318a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25320c;

        h(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25318a = obj;
            this.f25320c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.p(null, false, this);
        }
    }

    public a(L7.f _applicationService, F8.b _notificationDisplayer, com.onesignal.core.internal.config.b _configModelStore, E8.b _dataController, O8.a _notificationSummaryManager, H8.b _lifecycleService, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_notificationDisplayer, "_notificationDisplayer");
        q.g(_configModelStore, "_configModelStore");
        q.g(_dataController, "_dataController");
        q.g(_notificationSummaryManager, "_notificationSummaryManager");
        q.g(_lifecycleService, "_lifecycleService");
        q.g(_time, "_time");
        this.f25259a = _applicationService;
        this.f25260b = _notificationDisplayer;
        this.f25261c = _configModelStore;
        this.f25262d = _dataController;
        this.f25263e = _notificationSummaryManager;
        this.f25264f = _lifecycleService;
        this.f25265g = _time;
    }

    private final long i() {
        return 30000L;
    }

    private final Object j(com.onesignal.notifications.internal.c cVar, Ab.d dVar) {
        return this.f25262d.j(cVar.m(), dVar);
    }

    private final boolean k(com.onesignal.notifications.internal.c cVar) {
        if (((com.onesignal.core.internal.config.a) this.f25261c.a()).getRestoreTTLFilter()) {
            return cVar.A() + ((long) cVar.B()) > this.f25265g.getCurrentTimeMillis() / ((long) 1000);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r8.c(r7, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(D8.d r7, Ab.d r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.onesignal.notifications.internal.generation.impl.a.C0451a
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.notifications.internal.generation.impl.a$a r0 = (com.onesignal.notifications.internal.generation.impl.a.C0451a) r0
            int r1 = r0.f25270e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25270e = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.generation.impl.a$a r0 = new com.onesignal.notifications.internal.generation.impl.a$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f25268c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f25270e
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r3) goto L35
            if (r2 != r4) goto L2d
            p293vb.s.b(r8)
            goto L90
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.f25267b
            D8.d r7 = (D8.d) r7
            java.lang.Object r2 = r0.f25266a
            com.onesignal.notifications.internal.generation.impl.a r2 = (com.onesignal.notifications.internal.generation.impl.a) r2
            p293vb.s.b(r8)
            goto L75
        L41:
            p293vb.s.b(r8)
            boolean r8 = r7.k()
            if (r8 != 0) goto L4d
            vb.H r7 = p293vb.H.f36859a
            return r7
        L4d:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r2 = "Marking restored or disabled notifications as dismissed: "
            r8.append(r2)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            com.onesignal.debug.internal.logging.a.d(r8, r5, r4, r5)
            E8.b r8 = r6.f25262d
            int r2 = r7.a()
            r0.f25266a = r6
            r0.f25267b = r7
            r0.f25270e = r3
            java.lang.Object r8 = r8.k(r2, r0)
            if (r8 != r1) goto L74
            goto L8f
        L74:
            r2 = r6
        L75:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L93
            O8.a r8 = r2.f25263e
            int r7 = r7.a()
            r0.f25266a = r5
            r0.f25267b = r5
            r0.f25270e = r4
            java.lang.Object r7 = r8.c(r7, r0)
            if (r7 != r1) goto L90
        L8f:
            return r1
        L90:
            vb.H r7 = p293vb.H.f36859a
            return r7
        L93:
            vb.H r7 = p293vb.H.f36859a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.generation.impl.a.l(D8.d, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[PHI: r7 r8
      0x0073: PHI (r7v2 D8.d) = (r7v1 D8.d), (r7v1 D8.d), (r7v8 D8.d) binds: [B:22:0x0064, B:24:0x0070, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r8v4 com.onesignal.notifications.internal.generation.impl.a) = 
      (r8v3 com.onesignal.notifications.internal.generation.impl.a)
      (r8v3 com.onesignal.notifications.internal.generation.impl.a)
      (r8v9 com.onesignal.notifications.internal.generation.impl.a)
     binds: [B:22:0x0064, B:24:0x0070, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        if (r8.i(r7, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(D8.d r7, boolean r8, boolean r9, Ab.d r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.onesignal.notifications.internal.generation.impl.a.b
            if (r0 == 0) goto L13
            r0 = r10
            com.onesignal.notifications.internal.generation.impl.a$b r0 = (com.onesignal.notifications.internal.generation.impl.a.b) r0
            int r1 = r0.f25276f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25276f = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.generation.impl.a$b r0 = new com.onesignal.notifications.internal.generation.impl.a$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f25274d
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f25276f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L51
            if (r2 == r5) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            p293vb.s.b(r10)
            goto L83
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            java.lang.Object r7 = r0.f25272b
            D8.d r7 = (D8.d) r7
            java.lang.Object r8 = r0.f25271a
            com.onesignal.notifications.internal.generation.impl.a r8 = (com.onesignal.notifications.internal.generation.impl.a) r8
            p293vb.s.b(r10)
            goto L73
        L43:
            boolean r9 = r0.f25273c
            java.lang.Object r7 = r0.f25272b
            D8.d r7 = (D8.d) r7
            java.lang.Object r8 = r0.f25271a
            com.onesignal.notifications.internal.generation.impl.a r8 = (com.onesignal.notifications.internal.generation.impl.a) r8
            p293vb.s.b(r10)
            goto L64
        L51:
            p293vb.s.b(r10)
            r0.f25271a = r6
            r0.f25272b = r7
            r0.f25273c = r9
            r0.f25276f = r5
            java.lang.Object r8 = r6.p(r7, r8, r0)
            if (r8 != r1) goto L63
            goto L82
        L63:
            r8 = r6
        L64:
            if (r9 != 0) goto L73
            r0.f25271a = r8
            r0.f25272b = r7
            r0.f25276f = r4
            java.lang.Object r9 = r8.l(r7, r0)
            if (r9 != r1) goto L73
            goto L82
        L73:
            H8.b r8 = r8.f25264f
            r9 = 0
            r0.f25271a = r9
            r0.f25272b = r9
            r0.f25276f = r3
            java.lang.Object r7 = r8.i(r7, r0)
            if (r7 != r1) goto L83
        L82:
            return r1
        L83:
            vb.H r7 = p293vb.H.f36859a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.generation.impl.a.m(D8.d, boolean, boolean, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(D8.d dVar, Ab.d dVar2) {
        c cVar;
        if (dVar2 instanceof c) {
            cVar = (c) dVar2;
            int i10 = cVar.f25280d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f25280d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar2);
            }
        } else {
            cVar = new c(dVar2);
        }
        Object objC = cVar.f25278b;
        Object objE = Bb.b.e();
        int i11 = cVar.f25280d;
        if (i11 == 0) {
            s.b(objC);
            if (dVar.l()) {
                return H.f36859a;
            }
            if (!dVar.d().has("collapse_key") || q.b("do_not_collapse", dVar.d().optString("collapse_key"))) {
                return H.f36859a;
            }
            String strOptString = dVar.d().optString("collapse_key");
            E8.b bVar = this.f25262d;
            q.d(strOptString);
            cVar.f25277a = dVar;
            cVar.f25280d = 1;
            objC = bVar.c(strOptString, cVar);
            if (objC == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (D8.d) cVar.f25277a;
            s.b(objC);
        }
        Integer num = (Integer) objC;
        if (num != null) {
            dVar.e().H(num.intValue());
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(D8.d dVar, boolean z10, boolean z11, Ab.d dVar2) {
        d dVar3;
        a aVar;
        if (dVar2 instanceof d) {
            dVar3 = (d) dVar2;
            int i10 = dVar3.f25285e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar3.f25285e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar3 = new d(dVar2);
            }
        } else {
            dVar3 = new d(dVar2);
        }
        Object obj = dVar3.f25283c;
        Object objE = Bb.b.e();
        int i11 = dVar3.f25285e;
        if (i11 == 0) {
            s.b(obj);
            if (z10) {
                boolean zS = AndroidUtils.f23642a.s(dVar.e().v());
                boolean zK = k(dVar.e());
                if (zS && zK) {
                    dVar3.f25281a = this;
                    dVar3.f25282b = dVar;
                    dVar3.f25285e = 1;
                    if (n(dVar, dVar3) != objE) {
                        aVar = this;
                    }
                } else if (z11) {
                    dVar3.f25285e = 2;
                    if (l(dVar, dVar3) == objE) {
                        return null;
                    }
                } else {
                    dVar.n(false);
                    dVar3.f25285e = 3;
                    if (m(dVar, true, false, dVar3) == objE) {
                        return null;
                    }
                }
            } else if (z11) {
                dVar3.f25285e = 2;
                if (l(dVar, dVar3) == objE) {
                    return null;
                }
            } else {
                dVar.n(false);
                dVar3.f25285e = 3;
                if (m(dVar, true, false, dVar3) == objE) {
                    return null;
                }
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
        dVar = (D8.d) dVar3.f25282b;
        aVar = (a) dVar3.f25281a;
        s.b(obj);
        if (!aVar.q(dVar)) {
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        dVar.n(true);
        return kotlin.coroutines.jvm.internal.b.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object p(D8.d dVar, boolean z10, Ab.d dVar2) {
        h hVar;
        if (dVar2 instanceof h) {
            hVar = (h) dVar2;
            int i10 = hVar.f25320c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f25320c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(dVar2);
            }
        } else {
            hVar = new h(dVar2);
        }
        Object obj = hVar.f25318a;
        Object objE = Bb.b.e();
        int i11 = hVar.f25320c;
        try {
            if (i11 == 0) {
                s.b(obj);
                com.onesignal.debug.internal.logging.a.d("Saving Notification job: " + dVar, null, 2, null);
                JSONObject jSONObjectD = dVar.d();
                JSONObject jSONObjectH = h(jSONObjectD);
                String strOptString = (!jSONObjectD.has("collapse_key") || q.b("do_not_collapse", jSONObjectD.optString("collapse_key"))) ? null : jSONObjectD.optString("collapse_key");
                long jOptLong = (jSONObjectD.optLong("google.sent_time", this.f25265g.getCurrentTimeMillis()) / 1000) + ((long) jSONObjectD.optInt("google.ttl", 259200));
                E8.b bVar = this.f25262d;
                String strOptString2 = jSONObjectH.optString("i");
                q.f(strOptString2, "optString(...)");
                String strM = com.onesignal.common.d.m(jSONObjectD, "grp");
                boolean zK = dVar.k();
                int iA = dVar.a();
                String strValueOf = dVar.i() != null ? String.valueOf(dVar.i()) : null;
                String strValueOf2 = dVar.c() != null ? String.valueOf(dVar.c()) : null;
                String string = jSONObjectD.toString();
                q.f(string, "toString(...)");
                hVar.f25320c = 1;
                if (bVar.l(strOptString2, strM, strOptString, zK, z10, iA, strValueOf, strValueOf2, jOptLong, string, hVar) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return H.f36859a;
    }

    private final boolean q(D8.d dVar) {
        return dVar.j() || AndroidUtils.f23642a.s(dVar.d().optString("alert"));
    }

    private final boolean r(D8.d dVar) {
        if (!this.f25259a.a()) {
            com.onesignal.debug.internal.logging.a.k("App is in background, show notification", null, 2, null);
            return false;
        }
        if (!dVar.l()) {
            return true;
        }
        com.onesignal.debug.internal.logging.a.k("Not firing notificationWillShowInForegroundHandler for restored notifications", null, 2, null);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:127:0x0308  */
    /* JADX WARN: Code duplicated, block: B:128:0x030a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0314  */
    /* JADX WARN: Code duplicated, block: B:134:0x0317  */
    /* JADX WARN: Code duplicated, block: B:138:0x032f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0332  */
    /* JADX WARN: Code duplicated, block: B:145:0x034a  */
    /* JADX WARN: Code duplicated, block: B:147:0x034d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0129  */
    /* JADX WARN: Code duplicated, block: B:42:0x012c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0135  */
    /* JADX WARN: Code duplicated, block: B:47:0x014b  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0161  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0223  */
    /* JADX WARN: Code duplicated, block: B:84:0x022b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0231  */
    /* JADX WARN: Code duplicated, block: B:88:0x0237  */
    /* JADX WARN: Code duplicated, block: B:96:0x027a A[PHI: r5 r7 r11 r12 r13
      0x027a: PHI (r5v33 int) = (r5v47 int), (r5v48 int), (r5v49 int), (r5v50 int) binds: [B:94:0x0276, B:109:0x0293, B:110:0x0299, B:18:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x027a: PHI (r7v11 boolean) = (r7v7 boolean), (r7v9 boolean), (r7v10 boolean), (r7v15 boolean) binds: [B:94:0x0276, B:109:0x0293, B:110:0x0299, B:18:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x027a: PHI (r11v22 kotlin.jvm.internal.G) = 
      (r11v15 kotlin.jvm.internal.G)
      (r11v20 kotlin.jvm.internal.G)
      (r11v21 kotlin.jvm.internal.G)
      (r11v24 kotlin.jvm.internal.G)
     binds: [B:94:0x0276, B:109:0x0293, B:110:0x0299, B:18:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x027a: PHI (r12v18 D8.d) = (r12v13 D8.d), (r12v16 D8.d), (r12v17 D8.d), (r12v20 D8.d) binds: [B:94:0x0276, B:109:0x0293, B:110:0x0299, B:18:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x027a: PHI (r13v31 com.onesignal.notifications.internal.generation.impl.a) = 
      (r13v26 com.onesignal.notifications.internal.generation.impl.a)
      (r13v29 com.onesignal.notifications.internal.generation.impl.a)
      (r13v30 com.onesignal.notifications.internal.generation.impl.a)
      (r13v33 com.onesignal.notifications.internal.generation.impl.a)
     binds: [B:94:0x0276, B:109:0x0293, B:110:0x0299, B:18:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02cb, code lost:
    
        if (r2 == r4) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0344, code lost:
    
        if (Tb.U.a(100, r3) == r4) goto L142;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v46 */
    @Override // G8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(android.content.Context r19, int r20, org.json.JSONObject r21, boolean r22, long r23, Ab.d r25) {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.generation.impl.a.a(android.content.Context, int, org.json.JSONObject, boolean, long, Ab.d):java.lang.Object");
    }

    public final JSONObject h(JSONObject jsonObject) {
        q.g(jsonObject, "jsonObject");
        return new JSONObject(jsonObject.optString("custom"));
    }
}
