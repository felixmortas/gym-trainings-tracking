package com.onesignal.core.internal.background.impl;

import L7.e;
import L7.f;
import Tb.AbstractC0932i;
import Tb.InterfaceC0956u0;
import Tb.J;
import Tb.K;
import Tb.Y;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.onesignal.core.services.SyncJobService;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements e, N7.a, com.onesignal.core.internal.startup.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0401a f23876i = new C0401a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f23877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f23878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f23881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC0956u0 f23883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f23884h;

    /* JADX INFO: renamed from: com.onesignal.core.internal.background.impl.a$a, reason: collision with other inner class name */
    public static final class C0401a {
        public /* synthetic */ C0401a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0401a() {
        }
    }

    static final class b extends r implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m40invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m40invoke() {
            a.this.m();
        }
    }

    static final class c extends r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m41invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m41invoke() {
            a.this.p();
        }
    }

    static final class d extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f23888b;

        /* JADX INFO: renamed from: com.onesignal.core.internal.background.impl.a$d$a, reason: collision with other inner class name */
        static final class C0402a extends l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f23890a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f23891b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f23892c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0402a(a aVar, Ab.d dVar) {
                super(2, dVar);
                this.f23892c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                return new C0402a(this.f23892c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(J j10, Ab.d dVar) {
                return ((C0402a) create(j10, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Iterator it;
                Object objE = Bb.b.e();
                int i10 = this.f23891b;
                if (i10 == 0) {
                    s.b(obj);
                    Object obj2 = this.f23892c.f23881e;
                    a aVar = this.f23892c;
                    synchronized (obj2) {
                        aVar.f23882f = 0L;
                        H h10 = H.f36859a;
                    }
                    it = this.f23892c.f23879c.iterator();
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.f23890a;
                    s.b(obj);
                }
                while (it.hasNext()) {
                    N7.b bVar = (N7.b) it.next();
                    this.f23890a = it;
                    this.f23891b = 1;
                    if (bVar.d(this) == objE) {
                        return objE;
                    }
                }
                this.f23892c.p();
                return H.f36859a;
            }
        }

        d(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            d dVar2 = a.this.new d(dVar);
            dVar2.f23888b = obj;
            return dVar2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((d) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f23887a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            J j10 = (J) this.f23888b;
            com.onesignal.debug.internal.logging.a.d("OSBackground sync, calling initWithContext", null, 2, null);
            a.this.f23883g = AbstractC0932i.d(j10, Y.d(), null, new C0402a(a.this, null), 2, null);
            return H.f36859a;
        }
    }

    public a(f _applicationService, X7.a _time, List<? extends N7.b> _backgroundServices) {
        q.g(_applicationService, "_applicationService");
        q.g(_time, "_time");
        q.g(_backgroundServices, "_backgroundServices");
        this.f23877a = _applicationService;
        this.f23878b = _time;
        this.f23879c = _backgroundServices;
        this.f23881e = new Object();
        this.f23884h = SyncJobService.class;
    }

    private final void l() {
        com.onesignal.debug.internal.logging.a.d(a.class.getSimpleName() + " cancel background sync", null, 2, null);
        synchronized (this.f23881e) {
            Object systemService = this.f23877a.g().getSystemService("jobscheduler");
            q.e(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).cancel(2071862118);
            H h10 = H.f36859a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        synchronized (this.f23881e) {
            this.f23882f = 0L;
            l();
            H h10 = H.f36859a;
        }
    }

    private final boolean n() {
        return androidx.core.content.c.a(this.f23877a.g(), "android.permission.RECEIVE_BOOT_COMPLETED") == 0;
    }

    private final boolean o() {
        InterfaceC0956u0 interfaceC0956u0;
        Object systemService = this.f23877a.g().getSystemService("jobscheduler");
        q.e(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        Iterator<JobInfo> it = ((JobScheduler) systemService).getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == 2071862118 && (interfaceC0956u0 = this.f23883g) != null) {
                q.d(interfaceC0956u0);
                if (interfaceC0956u0.b()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        Iterator it = this.f23879c.iterator();
        Long l10 = null;
        while (it.hasNext()) {
            Long lA = ((N7.b) it.next()).a();
            if (lA != null && (l10 == null || lA.longValue() < l10.longValue())) {
                l10 = lA;
            }
        }
        if (l10 != null) {
            t(l10.longValue());
        }
    }

    private final void q(long j10) {
        synchronized (this.f23881e) {
            r(j10);
            H h10 = H.f36859a;
        }
    }

    private final void r(long j10) {
        com.onesignal.debug.internal.logging.a.d("OSBackgroundSync scheduleSyncServiceAsJob:atTime: " + j10, null, 2, null);
        if (o()) {
            com.onesignal.debug.internal.logging.a.v("OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!", null, 2, null);
            d(true);
            return;
        }
        Context contextG = this.f23877a.g();
        q.d(contextG);
        Class cls = this.f23884h;
        q.d(cls);
        JobInfo.Builder builder = new JobInfo.Builder(2071862118, new ComponentName(contextG, (Class<?>) cls));
        builder.setMinimumLatency(j10).setRequiredNetworkType(1);
        if (n()) {
            builder.setPersisted(true);
        }
        Context contextG2 = this.f23877a.g();
        q.d(contextG2);
        Object systemService = contextG2.getSystemService("jobscheduler");
        q.e(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        try {
            com.onesignal.debug.internal.logging.a.k("OSBackgroundSync scheduleSyncServiceAsJob:result: " + ((JobScheduler) systemService).schedule(builder.build()), null, 2, null);
        } catch (NullPointerException e10) {
            com.onesignal.debug.internal.logging.a.j("scheduleSyncServiceAsJob called JobScheduler.jobScheduler which triggered an internal null Android error. Skipping job.", e10);
        }
    }

    private final void t(long j10) {
        synchronized (this.f23881e) {
            if (this.f23882f != 0 && this.f23878b.getCurrentTimeMillis() + j10 > this.f23882f) {
                com.onesignal.debug.internal.logging.a.d("OSSyncService scheduleSyncTask already update scheduled nextScheduledSyncTimeMs: " + this.f23882f, null, 2, null);
                return;
            }
            if (j10 < HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS) {
                j10 = 5000;
            }
            q(j10);
            this.f23882f = this.f23878b.getCurrentTimeMillis() + j10;
            H h10 = H.f36859a;
        }
    }

    @Override // N7.a
    public Object a(Ab.d dVar) {
        Object objF = K.f(new d(null), dVar);
        return objF == Bb.b.e() ? objF : H.f36859a;
    }

    @Override // N7.a
    public boolean b() {
        InterfaceC0956u0 interfaceC0956u0 = this.f23883g;
        if (interfaceC0956u0 == null) {
            return false;
        }
        q.d(interfaceC0956u0);
        if (!interfaceC0956u0.b()) {
            return false;
        }
        InterfaceC0956u0 interfaceC0956u1 = this.f23883g;
        q.d(interfaceC0956u1);
        InterfaceC0956u0.a.a(interfaceC0956u1, null, 1, null);
        return true;
    }

    @Override // N7.a
    public boolean c() {
        return this.f23880d;
    }

    @Override // N7.a
    public void d(boolean z10) {
        this.f23880d = z10;
    }

    @Override // L7.e
    public void j() {
        com.onesignal.common.threading.c.b(new c());
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f23877a.j(this);
    }

    @Override // L7.e
    public void v(boolean z10) {
        com.onesignal.common.threading.c.b(new b());
    }
}
