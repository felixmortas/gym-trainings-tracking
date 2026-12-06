package com.onesignal.notifications.internal;

import Tb.AbstractC0928g;
import Tb.J;
import Tb.Y;
import com.onesignal.notifications.k;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements k, K8.a, L7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K8.b f25322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N8.b f25323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H8.b f25324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E8.b f25325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O8.a f25326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.common.events.b f25328h;

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25329a;

        a(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25329a;
            if (i10 == 0) {
                s.b(obj);
                E8.b bVar = h.this.f25325e;
                this.f25329a = 1;
                if (bVar.n(this) == objE) {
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

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25331a;

        b(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25331a;
            if (i10 == 0) {
                s.b(obj);
                E8.b bVar = h.this.f25325e;
                this.f25331a = 1;
                if (bVar.b(this) == objE) {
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

    static final class c extends r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m44invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m44invoke() {
            h.this.s();
        }
    }

    static final class d extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25334a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25336c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Ab.d dVar) {
            super(1, dVar);
            this.f25336c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new d(this.f25336c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((d) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25334a;
            if (i10 == 0) {
                s.b(obj);
                E8.b bVar = h.this.f25325e;
                String str = this.f25336c;
                this.f25334a = 1;
                if (bVar.m(str, this) == objE) {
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

    static final class e extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25337a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f25339c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i10, Ab.d dVar) {
            super(1, dVar);
            this.f25339c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new e(this.f25339c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((e) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r5.c(r1, r4) == r0) goto L17;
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
                int r1 = r4.f25337a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r5)
                goto L4b
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                p293vb.s.b(r5)
                goto L32
            L1e:
                p293vb.s.b(r5)
                com.onesignal.notifications.internal.h r5 = com.onesignal.notifications.internal.h.this
                E8.b r5 = com.onesignal.notifications.internal.h.o(r5)
                int r1 = r4.f25339c
                r4.f25337a = r3
                java.lang.Object r5 = r5.k(r1, r4)
                if (r5 != r0) goto L32
                goto L4a
            L32:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L4b
                com.onesignal.notifications.internal.h r5 = com.onesignal.notifications.internal.h.this
                O8.a r5 = com.onesignal.notifications.internal.h.q(r5)
                int r1 = r4.f25339c
                r4.f25337a = r2
                java.lang.Object r5 = r5.c(r1, r4)
                if (r5 != r0) goto L4b
            L4a:
                return r0
            L4b:
                vb.H r5 = p293vb.H.f36859a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.h.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class f extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25340a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25342c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z10, Ab.d dVar) {
            super(2, dVar);
            this.f25342c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return h.this.new f(this.f25342c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((f) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25340a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            K8.b bVar = h.this.f25322b;
            boolean z10 = this.f25342c;
            this.f25340a = 1;
            Object objX = bVar.x(z10, this);
            return objX == objE ? objE : objX;
        }
    }

    static final class g extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25343a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(boolean z10) {
            super(1);
            this.f25343a = z10;
        }

        public final void a(com.onesignal.notifications.l it) {
            q.g(it, "it");
            it.onNotificationPermissionChange(this.f25343a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.notifications.l) obj);
            return H.f36859a;
        }
    }

    public h(L7.f _applicationService, K8.b _notificationPermissionController, N8.b _notificationRestoreWorkManager, H8.b _notificationLifecycleService, E8.b _notificationDataController, O8.a _summaryManager) {
        q.g(_applicationService, "_applicationService");
        q.g(_notificationPermissionController, "_notificationPermissionController");
        q.g(_notificationRestoreWorkManager, "_notificationRestoreWorkManager");
        q.g(_notificationLifecycleService, "_notificationLifecycleService");
        q.g(_notificationDataController, "_notificationDataController");
        q.g(_summaryManager, "_summaryManager");
        this.f25321a = _applicationService;
        this.f25322b = _notificationPermissionController;
        this.f25323c = _notificationRestoreWorkManager;
        this.f25324d = _notificationLifecycleService;
        this.f25325e = _notificationDataController;
        this.f25326f = _summaryManager;
        this.f25327g = D8.e.b(D8.e.f1614a, _applicationService.g(), null, 2, null);
        this.f25328h = new com.onesignal.common.events.b();
        _applicationService.j(this);
        _notificationPermissionController.B(this);
        com.onesignal.common.threading.c.d(new a(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        this.f25323c.a(this.f25321a.g(), false);
        u(D8.e.b(D8.e.f1614a, this.f25321a.g(), null, 2, null));
    }

    private final void u(boolean z10) {
        boolean zK = k();
        t(z10);
        if (zK != z10) {
            this.f25328h.h(new g(z10));
        }
    }

    @Override // com.onesignal.notifications.k
    public void a(com.onesignal.notifications.l observer) {
        q.g(observer, "observer");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.addPermissionObserver(observer: " + observer + ')', null, 2, null);
        this.f25328h.B(observer);
    }

    @Override // com.onesignal.notifications.k
    public boolean b() {
        return this.f25322b.b();
    }

    @Override // com.onesignal.notifications.k
    public void c(com.onesignal.notifications.e listener) {
        q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.removeClickListener(listener: " + listener + ')', null, 2, null);
        this.f25324d.e(listener);
    }

    @Override // com.onesignal.notifications.k
    public void d() {
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.clearAllNotifications()", null, 2, null);
        com.onesignal.common.threading.c.d(new b(null));
    }

    @Override // com.onesignal.notifications.k
    public void e(com.onesignal.notifications.e listener) {
        q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.addClickListener(handler: " + listener + ')', null, 2, null);
        this.f25324d.h(listener);
    }

    @Override // com.onesignal.notifications.k
    public Object f(boolean z10, Ab.d dVar) {
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.requestPermission()", null, 2, null);
        return AbstractC0928g.g(Y.c(), new f(z10, null), dVar);
    }

    @Override // com.onesignal.notifications.k
    public void g(com.onesignal.notifications.l observer) {
        q.g(observer, "observer");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.removePermissionObserver(observer: " + observer + ')', null, 2, null);
        this.f25328h.k(observer);
    }

    @Override // com.onesignal.notifications.k
    public void h(com.onesignal.notifications.g listener) {
        q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.removeForegroundLifecycleListener(listener: " + listener + ')', null, 2, null);
        this.f25324d.f(listener);
    }

    @Override // K8.a
    public void i(boolean z10) {
        u(z10);
    }

    @Override // L7.e
    public void j() {
    }

    @Override // com.onesignal.notifications.k
    public boolean k() {
        return this.f25327g;
    }

    @Override // com.onesignal.notifications.k
    public void l(String group) {
        q.g(group, "group");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.removeGroupedNotifications(group: " + group + ')', null, 2, null);
        com.onesignal.common.threading.c.d(new d(group, null));
    }

    @Override // com.onesignal.notifications.k
    public void m(int i10) {
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.removeNotification(id: " + i10 + ')', null, 2, null);
        com.onesignal.common.threading.c.d(new e(i10, null));
    }

    @Override // com.onesignal.notifications.k
    public void n(com.onesignal.notifications.g listener) {
        q.g(listener, "listener");
        com.onesignal.debug.internal.logging.a.d("NotificationsManager.addForegroundLifecycleListener(listener: " + listener + ')', null, 2, null);
        this.f25324d.l(listener);
    }

    public void t(boolean z10) {
        this.f25327g = z10;
    }

    @Override // L7.e
    public void v(boolean z10) {
        com.onesignal.common.threading.c.b(new c());
    }
}
