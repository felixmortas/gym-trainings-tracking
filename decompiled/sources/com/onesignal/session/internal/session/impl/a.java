package com.onesignal.session.internal.session.impl;

import Ab.d;
import U7.e;
import com.onesignal.common.m;
import com.onesignal.common.threading.c;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p010a9.n;
import p010a9.o;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.core.internal.startup.b, com.onesignal.session.internal.session.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0469a f25873g = new C0469a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f25874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f25875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f25877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f25878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final T8.a f25879f;

    /* JADX INFO: renamed from: com.onesignal.session.internal.session.impl.a$a, reason: collision with other inner class name */
    public static final class C0469a {
        public /* synthetic */ C0469a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0469a() {
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25880a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f25882c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, d dVar) {
            super(1, dVar);
            this.f25882c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return a.this.new b(this.f25882c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25880a;
            if (i10 == 0) {
                s.b(obj);
                T8.a aVar = a.this.f25879f;
                long j10 = this.f25882c;
                this.f25880a = 1;
                if (aVar.b(j10, this) == objE) {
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

    public a(e _operationRepo, com.onesignal.session.internal.session.b _sessionService, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, T8.a _outcomeEventsController) {
        q.g(_operationRepo, "_operationRepo");
        q.g(_sessionService, "_sessionService");
        q.g(_configModelStore, "_configModelStore");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_outcomeEventsController, "_outcomeEventsController");
        this.f25874a = _operationRepo;
        this.f25875b = _sessionService;
        this.f25876c = _configModelStore;
        this.f25877d = _identityModelStore;
        this.f25878e = _propertiesModelStore;
        this.f25879f = _outcomeEventsController;
    }

    @Override // com.onesignal.session.internal.session.a
    public void h(long j10) {
        long j11 = j10 / ((long) 1000);
        if (j11 < 1 || j11 > 86400) {
            com.onesignal.debug.internal.logging.a.k("SessionListener.onSessionEnded sending duration of " + j11 + " seconds", null, 2, null);
        }
        e.a.a(this.f25874a, new n(((com.onesignal.core.internal.config.a) this.f25876c.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f25877d.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f25877d.a()).getExternalId(), j11), false, 2, null);
        c.d(new b(j11, null));
    }

    @Override // com.onesignal.session.internal.session.a
    public void i() {
        ((com.onesignal.user.internal.properties.a) this.f25878e.a()).g1(m.f23689a.a());
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f25875b.B(this);
    }

    @Override // com.onesignal.session.internal.session.a
    public void y() {
        ((com.onesignal.user.internal.properties.a) this.f25878e.a()).g1(m.f23689a.a());
        this.f25874a.e(new o(((com.onesignal.core.internal.config.a) this.f25876c.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f25877d.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f25877d.a()).getExternalId()), true);
    }
}
