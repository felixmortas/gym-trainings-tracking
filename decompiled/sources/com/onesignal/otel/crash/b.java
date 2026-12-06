package com.onesignal.otel.crash;

import Rb.m;
import Tb.AbstractC0930h;
import Tb.J;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Thread.UncaughtExceptionHandler, com.onesignal.otel.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.otel.b f25692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.otel.c f25693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f25694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f25695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f25696e;

    static final class a extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25697a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f25699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Throwable f25700d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Thread thread, Throwable th, Ab.d dVar) {
            super(2, dVar);
            this.f25699c = thread;
            this.f25700d = th;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new a(this.f25699c, this.f25700d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25697a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.otel.b bVar = b.this.f25692a;
                Thread thread = this.f25699c;
                Throwable th = this.f25700d;
                this.f25697a = 1;
                if (bVar.b(thread, th, this) == objE) {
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

    public b(com.onesignal.otel.b crashReporter, com.onesignal.otel.c logger) {
        q.g(crashReporter, "crashReporter");
        q.g(logger, "logger");
        this.f25692a = crashReporter;
        this.f25693b = logger;
        this.f25695d = new ArrayList();
    }

    @Override // com.onesignal.otel.a
    public void a() {
        if (!this.f25696e) {
            this.f25693b.debug("OtelCrashHandler: Not initialized, nothing to unregister");
            return;
        }
        this.f25693b.b("OtelCrashHandler: Unregistering — restoring previous exception handler");
        Thread.setDefaultUncaughtExceptionHandler(this.f25694c);
        this.f25694c = null;
        this.f25696e = false;
    }

    @Override // com.onesignal.otel.a
    public void initialize() {
        if (this.f25696e) {
            this.f25693b.c("OtelCrashHandler already initialized, skipping");
            return;
        }
        this.f25693b.b("OtelCrashHandler: Setting up uncaught exception handler...");
        this.f25694c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f25696e = true;
        this.f25693b.b("OtelCrashHandler: ✅ Successfully initialized and registered as default uncaught exception handler");
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable throwable) {
        String message;
        q.g(thread, "thread");
        q.g(throwable, "throwable");
        synchronized (this.f25695d) {
            if (this.f25695d.contains(throwable)) {
                this.f25693b.c("OtelCrashHandler: Ignoring duplicate throwable instance");
                return;
            }
            this.f25695d.add(throwable);
            this.f25693b.b("OtelCrashHandler: Uncaught exception detected - " + throwable.getClass().getSimpleName() + ": " + throwable.getMessage());
            String simpleName = throwable.getClass().getSimpleName();
            q.f(simpleName, "getSimpleName(...)");
            boolean z10 = m.L(simpleName, "ApplicationNotResponding", true) || ((message = throwable.getMessage()) != null && m.L(message, "Application Not Responding", true));
            if (!z10 && !c.a(throwable)) {
                this.f25693b.debug("OtelCrashHandler: Crash is not OneSignal-related, delegating to existing handler");
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f25694c;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, throwable);
                    return;
                }
                return;
            }
            if (z10) {
                this.f25693b.b("OtelCrashHandler: ANR exception caught (unusual - ANRs are usually detected by standalone detector)");
            }
            this.f25693b.b("OtelCrashHandler: OneSignal-related crash detected, saving crash report...");
            try {
                AbstractC0930h.b(null, new a(thread, throwable, null), 1, null);
                this.f25693b.b("OtelCrashHandler: Crash report saved successfully");
            } catch (Throwable th) {
                this.f25693b.a("OtelCrashHandler: Failed to save crash report: " + th.getMessage() + " - " + th.getClass().getSimpleName());
            }
            this.f25693b.b("OtelCrashHandler: Delegating to existing crash handler");
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f25694c;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, throwable);
            }
        }
    }
}
