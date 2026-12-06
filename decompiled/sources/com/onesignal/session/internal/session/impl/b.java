package com.onesignal.session.internal.session.impl;

import L7.f;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.session.internal.session.b, com.onesignal.core.internal.startup.a, com.onesignal.core.internal.startup.b, N7.b, L7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.session.internal.session.d f25885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X7.a f25886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.common.events.b f25887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.onesignal.session.internal.session.c f25888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.onesignal.core.internal.config.a f25889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25891i;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f25892a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10) {
            super(1);
            this.f25892a = j10;
        }

        public final void a(com.onesignal.session.internal.session.a it) {
            q.g(it, "it");
            it.h(this.f25892a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.session.internal.session.a) obj);
            return H.f36859a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.session.internal.session.impl.b$b, reason: collision with other inner class name */
    static final class C0470b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0470b f25893a = new C0470b();

        C0470b() {
            super(1);
        }

        public final void a(com.onesignal.session.internal.session.a it) {
            q.g(it, "it");
            it.y();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.session.internal.session.a) obj);
            return H.f36859a;
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f25894a = new c();

        c() {
            super(1);
        }

        public final void a(com.onesignal.session.internal.session.a it) {
            q.g(it, "it");
            it.i();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.session.internal.session.a) obj);
            return H.f36859a;
        }
    }

    static final class d extends r implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f25897c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z10, long j10) {
            super(0);
            this.f25896b = z10;
            this.f25897c = j10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m47invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m47invoke() {
            b.this.P(this.f25896b, this.f25897c);
        }
    }

    static final class e extends r implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f25899b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10) {
            super(0);
            this.f25899b = j10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m48invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m48invoke() {
            b.this.Q(this.f25899b);
        }
    }

    public b(f _applicationService, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.session.internal.session.d _sessionModelStore, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_configModelStore, "_configModelStore");
        q.g(_sessionModelStore, "_sessionModelStore");
        q.g(_time, "_time");
        this.f25883a = _applicationService;
        this.f25884b = _configModelStore;
        this.f25885c = _sessionModelStore;
        this.f25886d = _time;
        this.f25887e = new com.onesignal.common.events.b();
    }

    private final void O() {
        com.onesignal.session.internal.session.c cVar = this.f25888f;
        if (cVar != null && cVar.isValid()) {
            long activeDuration = cVar.getActiveDuration();
            com.onesignal.debug.internal.logging.a.d("SessionService.backgroundRun: Session ended. activeDuration: " + activeDuration, null, 2, null);
            cVar.b1(false);
            this.f25887e.d(new a(activeDuration));
            cVar.X0(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(boolean z10, long j10) {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "SessionService.onFocus() - fired from start: " + z10);
        com.onesignal.session.internal.session.c cVar = this.f25888f;
        if (cVar == null) {
            com.onesignal.debug.internal.logging.a.x("SessionService.onFocus called before bootstrap; ignoring.", null, 2, null);
            return;
        }
        if (!this.f25891i) {
            this.f25891i = true;
            O();
        }
        if (cVar.isValid()) {
            cVar.Y0(j10);
            this.f25887e.d(c.f25894a);
            return;
        }
        this.f25890h = z10;
        String string = UUID.randomUUID().toString();
        q.f(string, "toString(...)");
        cVar.Z0(string);
        cVar.a1(j10);
        cVar.Y0(cVar.getStartTime());
        cVar.b1(true);
        com.onesignal.debug.internal.logging.a.d("SessionService: New session started at " + cVar.getStartTime(), null, 2, null);
        this.f25887e.d(C0470b.f25893a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(long j10) {
        com.onesignal.session.internal.session.c cVar = this.f25888f;
        if (cVar == null) {
            com.onesignal.debug.internal.logging.a.x("SessionService.onUnfocused called before bootstrap; ignoring.", null, 2, null);
            return;
        }
        long focusTime = j10 - cVar.getFocusTime();
        cVar.X0(cVar.getActiveDuration() + focusTime);
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "SessionService.onUnfocused adding time " + focusTime + " for total: " + cVar.getActiveDuration());
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void B(com.onesignal.session.internal.session.a handler) {
        q.g(handler, "handler");
        this.f25887e.B(handler);
        if (this.f25890h) {
            handler.y();
        }
    }

    @Override // N7.b
    public Long a() {
        com.onesignal.core.internal.config.a aVar;
        com.onesignal.session.internal.session.c cVar = this.f25888f;
        if (cVar == null || (aVar = this.f25889g) == null || !cVar.isValid()) {
            return null;
        }
        return Long.valueOf(aVar.getSessionFocusTimeout());
    }

    @Override // N7.b
    public Object d(Ab.d dVar) {
        O();
        return H.f36859a;
    }

    @Override // com.onesignal.session.internal.session.b
    public long getStartTime() {
        com.onesignal.session.internal.session.c cVar = this.f25888f;
        return cVar != null ? cVar.getStartTime() : this.f25886d.getCurrentTimeMillis();
    }

    @Override // com.onesignal.core.internal.startup.a
    public void i() {
        this.f25888f = (com.onesignal.session.internal.session.c) this.f25885c.a();
        this.f25889g = (com.onesignal.core.internal.config.a) this.f25884b.a();
    }

    @Override // L7.e
    public void j() {
        com.onesignal.common.threading.c.b(new e(this.f25886d.getCurrentTimeMillis()));
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f25883a.j(this);
    }

    @Override // L7.e
    public void v(boolean z10) {
        com.onesignal.common.threading.c.b(new d(z10, this.f25886d.getCurrentTimeMillis()));
    }
}
