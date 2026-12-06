package com.onesignal.notifications.internal.permissions.impl;

import Tb.J;
import Tb.a1;
import Tb.g1;
import android.app.Activity;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.notifications.o;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.core.internal.permissions.f.a, K8.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0458b f25474l = new C0458b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.permissions.f f25476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L7.f f25477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final W7.a f25478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.common.threading.e f25480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.onesignal.common.threading.d f25481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f25482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.onesignal.common.events.b f25483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f25484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f25485k;

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25486a;

        a(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return b.this.new a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25486a;
            if (i10 == 0) {
                s.b(obj);
                b bVar = b.this;
                this.f25486a = 1;
                if (bVar.Q(this) == objE) {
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

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.permissions.impl.b$b, reason: collision with other inner class name */
    public static final class C0458b {
        public /* synthetic */ C0458b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0458b() {
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25488a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z10) {
            super(1);
            this.f25488a = z10;
        }

        public final void a(K8.a it) {
            q.g(it, "it");
            it.i(this.f25488a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((K8.a) obj);
            return H.f36859a;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25490b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25492d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25490b = obj;
            this.f25492d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.Q(this);
        }
    }

    static final class e extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25493a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z10) {
            super(1);
            this.f25493a = z10;
        }

        public final void a(K8.a it) {
            q.g(it, "it");
            it.i(this.f25493a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((K8.a) obj);
            return H.f36859a;
        }
    }

    static final class f extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25494a;

        f(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new f(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((f) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25494a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            com.onesignal.common.threading.d dVar = b.this.f25481g;
            this.f25494a = 1;
            Object objA = dVar.a(this);
            return objA == objE ? objE : objA;
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f25497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25498c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25500e;

        g(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25498c = obj;
            this.f25500e |= androidx.customview.widget.a.INVALID_ID;
            return b.this.x(false, this);
        }
    }

    public static final class h extends L7.c {

        static final class a extends r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f25502a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar) {
                super(0);
                this.f25502a = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                m45invoke();
                return H.f36859a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m45invoke() throws Exception {
                b bVar = this.f25502a;
                bVar.f25482h = ((com.onesignal.core.internal.config.a) bVar.f25479e.a()).getForegroundFetchNotificationPermissionInterval();
                this.f25502a.f25481g.b();
            }
        }

        /* JADX INFO: renamed from: com.onesignal.notifications.internal.permissions.impl.b$h$b, reason: collision with other inner class name */
        static final class C0459b extends r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f25503a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0459b(b bVar) {
                super(0);
                this.f25503a = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m46invoke();
                return H.f36859a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m46invoke() {
                b bVar = this.f25503a;
                bVar.f25482h = ((com.onesignal.core.internal.config.a) bVar.f25479e.a()).getBackgroundFetchNotificationPermissionInterval();
            }
        }

        h() {
        }

        @Override // L7.c, L7.e
        public void j() {
            super.j();
            com.onesignal.common.threading.c.b(new C0459b(b.this));
        }

        @Override // L7.c, L7.e
        public void v(boolean z10) {
            super.v(z10);
            com.onesignal.common.threading.c.b(new a(b.this));
        }
    }

    public static final class i implements L7.d {
        i() {
        }

        @Override // L7.d
        public void a(Activity activity) {
            q.g(activity, "activity");
            if (activity instanceof PermissionsActivity) {
                return;
            }
            b.this.f25475a.i(this);
            b.T(b.this, activity);
        }

        @Override // L7.d
        public void onActivityStopped(Activity activity) {
            q.g(activity, "activity");
        }
    }

    public static final class j implements com.onesignal.core.internal.permissions.e.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f25506b;

        public static final class a extends L7.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f25507a;

            a(b bVar) {
                this.f25507a = bVar;
            }

            @Override // L7.c, L7.e
            public void v(boolean z10) {
                if (z10) {
                    return;
                }
                super.v(false);
                this.f25507a.f25477c.e(this);
                this.f25507a.P(AndroidUtils.f23642a.o("android.permission.POST_NOTIFICATIONS", true, this.f25507a.f25477c));
            }
        }

        j(Activity activity) {
            this.f25506b = activity;
        }

        @Override // com.onesignal.core.internal.permissions.e.a
        public void a() {
            b.this.f25477c.j(new a(b.this));
            com.onesignal.notifications.internal.permissions.impl.a.f25473a.a(this.f25506b);
        }

        @Override // com.onesignal.core.internal.permissions.e.a
        public void b() {
            b.this.P(false);
        }
    }

    public b(L7.f _application, com.onesignal.core.internal.permissions.f _requestPermission, L7.f _applicationService, W7.a _preferenceService, com.onesignal.core.internal.config.b _configModelStore) {
        q.g(_application, "_application");
        q.g(_requestPermission, "_requestPermission");
        q.g(_applicationService, "_applicationService");
        q.g(_preferenceService, "_preferenceService");
        q.g(_configModelStore, "_configModelStore");
        this.f25475a = _application;
        this.f25476b = _requestPermission;
        this.f25477c = _applicationService;
        this.f25478d = _preferenceService;
        this.f25479e = _configModelStore;
        this.f25480f = new com.onesignal.common.threading.e();
        this.f25481g = new com.onesignal.common.threading.d();
        this.f25483i = new com.onesignal.common.events.b();
        this.f25484j = O();
        _requestPermission.b("NOTIFICATION", this);
        this.f25482h = ((com.onesignal.core.internal.config.a) _configModelStore.a()).getBackgroundFetchNotificationPermissionInterval();
        R();
        com.onesignal.common.threading.c.a(new a(null));
        this.f25485k = Build.VERSION.SDK_INT > 32 && AndroidUtils.f23642a.l(_application.g()) > 32;
    }

    private final boolean O() {
        return D8.e.b(D8.e.f1614a, this.f25475a.g(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(boolean z10) {
        this.f25484j = z10;
        this.f25480f.b(Boolean.valueOf(z10));
        this.f25483i.d(new c(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(Ab.d dVar) {
        d dVar2;
        b bVar;
        long j10;
        f fVar;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f25492d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f25492d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f25490b;
        Object objE = Bb.b.e();
        int i11 = dVar2.f25492d;
        if (i11 == 0) {
            s.b(obj);
            bVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) dVar2.f25489a;
            s.b(obj);
        }
        do {
            boolean zO = bVar.O();
            if (bVar.f25484j != zO) {
                bVar.f25484j = zO;
                bVar.f25483i.d(new e(zO));
            }
            j10 = bVar.f25482h;
            fVar = bVar.new f(null);
            dVar2.f25489a = bVar;
            dVar2.f25492d = 1;
        } while (a1.d(j10, fVar, dVar2) != objE);
        return objE;
    }

    private final void R() {
        this.f25477c.j(new h());
    }

    private final boolean S() {
        Activity activityB = this.f25475a.b();
        if (activityB == null || (activityB instanceof PermissionsActivity)) {
            this.f25475a.k(new i());
            return true;
        }
        T(this, activityB);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(b bVar, Activity activity) {
        com.onesignal.core.internal.permissions.e eVar = com.onesignal.core.internal.permissions.e.f24091a;
        String string = activity.getString(o.f25647a);
        q.f(string, "getString(...)");
        String string2 = activity.getString(o.f25648b);
        q.f(string2, "getString(...)");
        eVar.e(activity, string, string2, bVar.new j(activity));
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void B(K8.a handler) {
        q.g(handler, "handler");
        this.f25483i.B(handler);
    }

    @Override // com.onesignal.core.internal.permissions.f.a
    public void a() {
        P(true);
    }

    @Override // K8.b
    public boolean b() {
        Boolean boolB = this.f25478d.b("OneSignal", "USER_RESOLVED_PERMISSION_android.permission.POST_NOTIFICATIONS", Boolean.FALSE);
        q.d(boolB);
        return !boolB.booleanValue();
    }

    @Override // com.onesignal.core.internal.permissions.f.a
    public void d(boolean z10) {
        if (z10 ? S() : false) {
            return;
        }
        P(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K8.b
    public Object x(boolean z10, Ab.d dVar) {
        g gVar;
        b bVar;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i10 = gVar.f25500e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                gVar.f25500e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                gVar = new g(dVar);
            }
        } else {
            gVar = new g(dVar);
        }
        Object obj = gVar.f25498c;
        Object objE = Bb.b.e();
        int i11 = gVar.f25500e;
        if (i11 == 0) {
            s.b(obj);
            gVar.f25496a = this;
            gVar.f25497b = z10;
            gVar.f25500e = 1;
            if (g1.a(gVar) != objE) {
                bVar = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return obj;
        }
        z10 = gVar.f25497b;
        bVar = (b) gVar.f25496a;
        s.b(obj);
        if (bVar.O()) {
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
        if (bVar.f25485k) {
            bVar.f25476b.a(z10, "NOTIFICATION", "android.permission.POST_NOTIFICATIONS", b.class);
        } else {
            if (!z10) {
                return kotlin.coroutines.jvm.internal.b.a(false);
            }
            bVar.S();
        }
        com.onesignal.common.threading.e eVar = bVar.f25480f;
        gVar.f25496a = null;
        gVar.f25500e = 2;
        Object objA = eVar.a(gVar);
        return objA == objE ? objE : objA;
    }
}
