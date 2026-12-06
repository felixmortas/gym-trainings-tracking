package com.onesignal.debug.internal.crash;

import Tb.AbstractC0930h;
import Tb.J;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements com.onesignal.otel.crash.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f24187l = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.otel.c f24188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function0 f24191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.debug.internal.crash.e f24192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.otel.b f24193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f24194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.debug.internal.crash.b f24195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Thread f24196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f24197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f24198k;

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24199a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    private static final class b extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String message, StackTraceElement[] stackTrace) {
            super(message);
            q.g(message, "message");
            q.g(stackTrace, "stackTrace");
            setStackTrace(stackTrace);
        }
    }

    private static final class c extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String message, StackTraceElement[] stackTrace) {
            super(message);
            q.g(message, "message");
            q.g(stackTrace, "stackTrace");
            setStackTrace(stackTrace);
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    static final class e extends r implements Function0 {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(k.this.f24192e.now());
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24201a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f24203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f24204d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Thread thread, b bVar, Ab.d dVar) {
            super(2, dVar);
            this.f24203c = thread;
            this.f24204d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return k.this.new f(this.f24203c, this.f24204d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((f) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24201a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.otel.b bVar = k.this.f24193f;
                Thread thread = this.f24203c;
                b bVar2 = this.f24204d;
                this.f24201a = 1;
                if (bVar.b(thread, bVar2, this) == objE) {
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

    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24205a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f24207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f24208d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Thread thread, c cVar, Ab.d dVar) {
            super(2, dVar);
            this.f24207c = thread;
            this.f24208d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return k.this.new g(this.f24207c, this.f24208d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24205a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.otel.b bVar = k.this.f24193f;
                Thread thread = this.f24207c;
                c cVar = this.f24208d;
                this.f24205a = 1;
                if (bVar.a(thread, cVar, this) == objE) {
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

    public k(com.onesignal.otel.e openTelemetryCrash, com.onesignal.otel.c logger, long j10, long j11, long j12, Function0 isAppInForeground, com.onesignal.debug.internal.crash.e platform) {
        q.g(openTelemetryCrash, "openTelemetryCrash");
        q.g(logger, "logger");
        q.g(isAppInForeground, "isAppInForeground");
        q.g(platform, "platform");
        this.f24188a = logger;
        this.f24189b = j10;
        this.f24190c = j11;
        this.f24191d = isAppInForeground;
        this.f24192e = platform;
        this.f24193f = com.onesignal.otel.l.f25742a.c(openTelemetryCrash, logger);
        this.f24194g = new AtomicBoolean(false);
        this.f24195h = new com.onesignal.debug.internal.crash.b(j10, j11, j12, HTTPTimeoutManager.REDUCED_TIMEOUT_MS, 30000L, new e());
    }

    private final void h(long j10) {
        try {
            this.f24188a.b("OtelAnrDetector: Checking if ANR is OneSignal-related (unresponsive for " + j10 + "ms)");
            Thread threadA = this.f24192e.a();
            StackTraceElement[] stackTraceElementArrC = this.f24192e.c();
            if (!com.onesignal.otel.crash.c.b(stackTraceElementArrC)) {
                this.f24188a.debug("OtelAnrDetector: ANR is not OneSignal-related, skipping report");
                return;
            }
            this.f24188a.b("OtelAnrDetector: OneSignal-related ANR detected, reporting...");
            AbstractC0930h.b(null, new f(threadA, new b("Application Not Responding: Main thread blocked for " + j10 + "ms", stackTraceElementArrC), null), 1, null);
            this.f24188a.b("OtelAnrDetector: ✅ ANR report saved successfully");
        } catch (Throwable th) {
            this.f24188a.a("OtelAnrDetector: Failed to report ANR: " + th.getMessage() + " - " + th.getClass().getSimpleName());
        }
    }

    private final void i(long j10) {
        try {
            Thread threadA = this.f24192e.a();
            StackTraceElement[] stackTraceElementArrC = this.f24192e.c();
            if (!com.onesignal.otel.crash.c.b(stackTraceElementArrC)) {
                this.f24188a.debug("OtelAnrDetector: Background block is not OneSignal-related, skipping");
                return;
            }
            AbstractC0930h.b(null, new g(threadA, new c("Background main-thread block for " + j10 + "ms | " + com.onesignal.debug.internal.crash.c.a(stackTraceElementArrC), stackTraceElementArrC), null), 1, null);
            this.f24188a.b("OtelAnrDetector: ✅ Background block warning recorded");
        } catch (Throwable th) {
            this.f24188a.a("OtelAnrDetector: Failed to record background block: " + th.getMessage() + " - " + th.getClass().getSimpleName());
        }
    }

    private final boolean j() {
        try {
            return ((Boolean) this.f24191d.invoke()).booleanValue();
        } catch (Throwable th) {
            this.f24188a.debug("OtelAnrDetector: Could not resolve app state (" + th.getMessage() + "), assuming foreground");
            return true;
        }
    }

    private final void k() {
        this.f24198k = new Runnable() { // from class: com.onesignal.debug.internal.crash.i
            @Override // java.lang.Runnable
            public final void run() {
                k.l(this.f24185a);
            }
        };
        this.f24197j = new Runnable() { // from class: com.onesignal.debug.internal.crash.j
            @Override // java.lang.Runnable
            public final void run() {
                k.m(this.f24186a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(k this$0) {
        q.g(this$0, "this$0");
        this$0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(k this$0) {
        q.g(this$0, "this$0");
        while (this$0.f24194g.get()) {
            try {
                this$0.e();
            } catch (InterruptedException unused) {
                this$0.f24188a.b("OtelAnrDetector: Watchdog thread interrupted, stopping ANR detection");
                return;
            } catch (Throwable th) {
                this$0.f24188a.a("OtelAnrDetector: Error in ANR watchdog: " + th.getMessage() + " - " + th.getClass().getSimpleName());
            }
        }
    }

    private final void n() {
        Thread thread = new Thread(this.f24197j, "OneSignal-ANR-Watchdog");
        this.f24196i = thread;
        thread.setDaemon(true);
        Thread thread2 = this.f24196i;
        if (thread2 != null) {
            thread2.start();
        }
    }

    public final void e() throws InterruptedException {
        Runnable runnable = this.f24198k;
        if (runnable == null) {
            return;
        }
        this.f24192e.d(runnable);
        long jNow = this.f24192e.now();
        Thread.sleep(this.f24190c);
        f(this.f24192e.now() - jNow);
    }

    public final void f(long j10) {
        com.onesignal.debug.internal.crash.d dVarB = this.f24195h.b(j10, j());
        if (dVarB instanceof com.onesignal.debug.internal.crash.d.e) {
            return;
        }
        if (dVarB instanceof com.onesignal.debug.internal.crash.d.C0416d) {
            com.onesignal.otel.c cVar = this.f24188a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("OtelAnrDetector: Skipping check — watchdog overslept ");
            com.onesignal.debug.internal.crash.d.C0416d c0416d = (com.onesignal.debug.internal.crash.d.C0416d) dVarB;
            sb2.append(c0416d.a());
            sb2.append("ms (expected ");
            sb2.append(c0416d.b());
            sb2.append("ms); process was frozen, not blocked");
            cVar.debug(sb2.toString());
            return;
        }
        if (dVarB instanceof com.onesignal.debug.internal.crash.d.b) {
            com.onesignal.otel.c cVar2 = this.f24188a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("OtelAnrDetector: Block still ongoing (");
            com.onesignal.debug.internal.crash.d.b bVar = (com.onesignal.debug.internal.crash.d.b) dVarB;
            sb3.append(bVar.a());
            sb3.append("ms), already reported recently (");
            sb3.append(bVar.b());
            sb3.append("ms ago)");
            cVar2.debug(sb3.toString());
            return;
        }
        if (dVarB instanceof com.onesignal.debug.internal.crash.d.c) {
            com.onesignal.otel.c cVar3 = this.f24188a;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("OtelAnrDetector: ⚠️ ANR detected! Main thread unresponsive for ");
            com.onesignal.debug.internal.crash.d.c cVar4 = (com.onesignal.debug.internal.crash.d.c) dVarB;
            sb4.append(cVar4.a());
            sb4.append("ms (foreground)");
            cVar3.b(sb4.toString());
            h(cVar4.a());
            return;
        }
        if (dVarB instanceof com.onesignal.debug.internal.crash.d.a) {
            com.onesignal.otel.c cVar5 = this.f24188a;
            StringBuilder sb5 = new StringBuilder();
            sb5.append("OtelAnrDetector: Main thread blocked for ");
            com.onesignal.debug.internal.crash.d.a aVar = (com.onesignal.debug.internal.crash.d.a) dVarB;
            sb5.append(aVar.a());
            sb5.append("ms while backgrounded — recording warning, not ANR");
            cVar5.b(sb5.toString());
            i(aVar.a());
        }
    }

    public final void g() {
        this.f24195h.c();
    }

    @Override // com.onesignal.otel.crash.a
    public void start() {
        if (this.f24194g.getAndSet(true)) {
            this.f24188a.c("OtelAnrDetector: Already monitoring for ANRs, skipping start");
            return;
        }
        this.f24188a.b("OtelAnrDetector: Starting ANR detection (threshold: " + this.f24189b + "ms, check interval: " + this.f24190c + "ms)");
        this.f24195h.e();
        k();
        n();
        this.f24188a.b("OtelAnrDetector: ✅ ANR detection started successfully");
    }

    @Override // com.onesignal.otel.crash.a
    public void stop() {
        if (!this.f24194g.getAndSet(false)) {
            this.f24188a.c("OtelAnrDetector: Not monitoring, skipping stop");
            return;
        }
        this.f24188a.b("OtelAnrDetector: Stopping ANR detection...");
        Thread thread = this.f24196i;
        if (thread != null) {
            thread.interrupt();
        }
        this.f24196i = null;
        this.f24197j = null;
        Runnable runnable = this.f24198k;
        if (runnable != null) {
            this.f24192e.b(runnable);
        }
        this.f24198k = null;
        this.f24188a.b("OtelAnrDetector: ✅ ANR detection stopped");
    }

    public /* synthetic */ k(com.onesignal.otel.e eVar, com.onesignal.otel.c cVar, long j10, long j11, long j12, Function0 function0, com.onesignal.debug.internal.crash.e eVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, cVar, (i10 & 4) != 0 ? 5000L : j10, (i10 & 8) != 0 ? 2000L : j11, (i10 & 16) != 0 ? 10000L : j12, (i10 & 32) != 0 ? a.f24199a : function0, (i10 & 64) != 0 ? new com.onesignal.debug.internal.crash.a() : eVar2);
    }
}
