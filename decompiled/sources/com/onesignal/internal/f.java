package com.onesignal.internal;

import Jb.n;
import Jb.o;
import android.content.Context;
import com.onesignal.debug.internal.crash.l;
import com.onesignal.debug.internal.crash.m;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.onesignal.common.modeling.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f24871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f24872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f24873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f24874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function2 f24875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function0 f24876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f24877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f24878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Lazy f24879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.onesignal.otel.a f24880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.onesignal.otel.crash.a f24881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.onesignal.otel.f f24882m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.onesignal.internal.c f24883n;

    static final class a extends r implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24884a = new a();

        a() {
            super(3);
        }

        @Override // Jb.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.otel.a invoke(Context ctx, com.onesignal.otel.c log, Function0 fm) {
            q.g(ctx, "ctx");
            q.g(log, "log");
            q.g(fm, "fm");
            return com.onesignal.debug.internal.crash.g.f24177a.a(ctx, log, fm);
        }
    }

    static final class b extends r implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f24885a = new b();

        b() {
            super(4);
        }

        public final com.onesignal.otel.crash.a a(com.onesignal.otel.g pp, com.onesignal.otel.c log, long j10, long j11) {
            q.g(pp, "pp");
            q.g(log, "log");
            return l.a(pp, log, (16 & 4) != 0 ? HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS : j10, (16 & 8) != 0 ? HTTPTimeoutManager.REDUCED_TIMEOUT_MS : j11, (16 & 16) != 0 ? 10000L : 0L);
        }

        @Override // Jb.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return a((com.onesignal.otel.g) obj, (com.onesignal.otel.c) obj2, ((Number) obj3).longValue(), ((Number) obj4).longValue());
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f24886a = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.otel.f invoke(com.onesignal.otel.g pp) {
            q.g(pp, "pp");
            return com.onesignal.otel.l.f25742a.e(pp);
        }
    }

    static final class d extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f24887a = new d();

        d() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.debug.internal.logging.otel.android.c invoke(Context ctx, Function0 fm) {
            q.g(ctx, "ctx");
            q.g(fm, "fm");
            return com.onesignal.debug.internal.logging.otel.android.e.a(ctx, fm);
        }
    }

    static final class e extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f24888a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.debug.internal.logging.otel.android.a invoke() {
            return new com.onesignal.debug.internal.logging.otel.android.a();
        }
    }

    /* JADX INFO: renamed from: com.onesignal.internal.f$f, reason: collision with other inner class name */
    static final class C0440f extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0440f f24889a = new C0440f();

        C0440f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Z7.b it) {
            q.g(it, "it");
            return Boolean.FALSE;
        }
    }

    static final class g extends r implements Function0 {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.otel.c invoke() {
            return (com.onesignal.otel.c) f.this.f24876g.invoke();
        }
    }

    static final class h extends r implements Function0 {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.debug.internal.logging.otel.android.c invoke() {
            return (com.onesignal.debug.internal.logging.otel.android.c) f.this.f24875f.invoke(f.this.f24870a, f.this.f24871b);
        }
    }

    static final class i extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Z7.b f24892a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Z7.b bVar) {
            super(1);
            this.f24892a = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Z7.b level) {
            q.g(level, "level");
            Z7.b bVar = this.f24892a;
            return Boolean.valueOf(bVar != Z7.b.NONE && level.compareTo(bVar) <= 0);
        }
    }

    public f(Context context, Function0 featureManagerProvider, n crashHandlerFactory, o anrDetectorFactory, Function1 remoteTelemetryFactory, Function2 platformProviderFactory, Function0 loggerFactory) {
        q.g(context, "context");
        q.g(featureManagerProvider, "featureManagerProvider");
        q.g(crashHandlerFactory, "crashHandlerFactory");
        q.g(anrDetectorFactory, "anrDetectorFactory");
        q.g(remoteTelemetryFactory, "remoteTelemetryFactory");
        q.g(platformProviderFactory, "platformProviderFactory");
        q.g(loggerFactory, "loggerFactory");
        this.f24870a = context;
        this.f24871b = featureManagerProvider;
        this.f24872c = crashHandlerFactory;
        this.f24873d = anrDetectorFactory;
        this.f24874e = remoteTelemetryFactory;
        this.f24875f = platformProviderFactory;
        this.f24876g = loggerFactory;
        this.f24877h = new Object();
        this.f24878i = k.a(new h());
        this.f24879j = k.a(new g());
    }

    private final void f(com.onesignal.internal.d dVar, com.onesignal.internal.c cVar) {
        if (dVar instanceof com.onesignal.internal.d.b) {
            Z7.b bVarA = cVar.a();
            if (bVarA == null) {
                bVarA = Z7.b.ERROR;
            }
            h(bVarA);
        } else if (dVar instanceof com.onesignal.internal.d.a) {
            g();
        } else if (dVar instanceof com.onesignal.internal.d.C0439d) {
            r(((com.onesignal.internal.d.C0439d) dVar).a());
        } else if (dVar instanceof com.onesignal.internal.d.c) {
            com.onesignal.debug.internal.logging.a.d("OneSignal: Otel config unchanged, no action needed", null, 2, null);
        }
        this.f24883n = cVar;
    }

    private final void g() {
        com.onesignal.debug.internal.logging.a.k("OneSignal: Disabling Otel features", null, 2, null);
        try {
            com.onesignal.otel.crash.a aVar = this.f24881l;
            if (aVar != null) {
                aVar.stop();
            }
            this.f24881l = null;
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Error stopping ANR detector: " + th.getMessage(), th);
        }
        try {
            com.onesignal.otel.a aVar2 = this.f24880k;
            if (aVar2 != null) {
                aVar2.a();
            }
            this.f24880k = null;
        } catch (Throwable th2) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Error unregistering crash handler: " + th2.getMessage(), th2);
        }
        try {
            com.onesignal.debug.internal.logging.a.f24212a.r(null, C0440f.f24889a);
            com.onesignal.otel.f fVar = this.f24882m;
            if (fVar != null) {
                fVar.shutdown();
            }
            this.f24882m = null;
        } catch (Throwable th3) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Error disabling Otel logging: " + th3.getMessage(), th3);
        }
    }

    private final void h(Z7.b bVar) {
        com.onesignal.debug.internal.logging.a.k("OneSignal: Enabling Otel features at level " + bVar, null, 2, null);
        try {
            o();
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Failed to start crash handler: " + th.getMessage(), th);
        }
        try {
            n();
        } catch (Throwable th2) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Failed to start ANR detector: " + th2.getMessage(), th2);
        }
        try {
            p(bVar);
        } catch (Throwable th3) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Failed to start Otel logging: " + th3.getMessage(), th3);
        }
    }

    private final com.onesignal.otel.c i() {
        return (com.onesignal.otel.c) this.f24879j.getValue();
    }

    private final com.onesignal.debug.internal.logging.otel.android.c j() {
        return (com.onesignal.debug.internal.logging.otel.android.c) this.f24878i.getValue();
    }

    private final com.onesignal.internal.c m() {
        return new com.onesignal.internal.c(j().z(), Z7.b.Companion.b(j().d()));
    }

    private final void n() {
        if (this.f24881l != null) {
            return;
        }
        com.onesignal.otel.crash.a aVar = (com.onesignal.otel.crash.a) this.f24873d.invoke(j(), i(), Long.valueOf(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS), Long.valueOf(HTTPTimeoutManager.REDUCED_TIMEOUT_MS));
        aVar.start();
        this.f24881l = aVar;
        com.onesignal.debug.internal.logging.a.k("OneSignal: ANR detector started", null, 2, null);
    }

    private final void o() {
        if (this.f24880k != null) {
            return;
        }
        com.onesignal.otel.a aVar = (com.onesignal.otel.a) this.f24872c.invoke(this.f24870a, i(), this.f24871b);
        aVar.initialize();
        this.f24880k = aVar;
        com.onesignal.debug.internal.logging.a.k("OneSignal: Crash handler initialized — logs at: " + j().f(), null, 2, null);
    }

    private final void p(Z7.b bVar) {
        com.onesignal.otel.f fVar = this.f24882m;
        if (fVar != null) {
            fVar.shutdown();
        }
        com.onesignal.otel.f fVar2 = (com.onesignal.otel.f) this.f24874e.invoke(j());
        this.f24882m = fVar2;
        com.onesignal.debug.internal.logging.a.f24212a.r(fVar2, new i(bVar));
        com.onesignal.debug.internal.logging.a.k("OneSignal: Otel logging active at level " + bVar, null, 2, null);
    }

    private final void r(Z7.b bVar) {
        com.onesignal.debug.internal.logging.a.k("OneSignal: Updating Otel log level to " + bVar, null, 2, null);
        try {
            p(bVar);
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Failed to update Otel log level: " + th.getMessage(), th);
        }
    }

    @Override // com.onesignal.common.modeling.e
    public void d(com.onesignal.common.modeling.h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
    }

    public final void k() {
        if (!m.f24210a.a()) {
            com.onesignal.debug.internal.logging.a.k("OneSignal: Device SDK < 26, Otel not supported — skipping all Otel features", null, 2, null);
            return;
        }
        try {
            com.onesignal.internal.c cVarM = m();
            synchronized (this.f24877h) {
                f(com.onesignal.internal.e.f24869a.a(this.f24883n, cVarM), cVarM);
                H h10 = H.f36859a;
            }
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("OneSignal: Failed to initialize Otel from cached config: " + th.getMessage(), th);
        }
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "HYDRATE") && m.f24210a.a()) {
            try {
                com.onesignal.internal.c cVar = new com.onesignal.internal.c(model.getRemoteLoggingParams().isEnabled(), model.getRemoteLoggingParams().getLogLevel());
                synchronized (this.f24877h) {
                    f(com.onesignal.internal.e.f24869a.a(this.f24883n, cVar), cVar);
                    H h10 = H.f36859a;
                }
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.w("OneSignal: Failed to refresh Otel from remote config: " + th.getMessage(), th);
            }
        }
    }

    public final void q(com.onesignal.core.internal.config.b configModelStore) {
        q.g(configModelStore, "configModelStore");
        configModelStore.B(this);
    }

    public /* synthetic */ f(Context context, Function0 function0, n nVar, o oVar, Function1 function1, Function2 function2, Function0 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, (i10 & 4) != 0 ? a.f24884a : nVar, (i10 & 8) != 0 ? b.f24885a : oVar, (i10 & 16) != 0 ? c.f24886a : function1, (i10 & 32) != 0 ? d.f24887a : function2, (i10 & 64) != 0 ? e.f24888a : function3);
    }
}
